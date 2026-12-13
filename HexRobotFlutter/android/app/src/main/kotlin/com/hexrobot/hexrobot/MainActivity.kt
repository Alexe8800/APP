package com.hexrobot.hexrobot

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.net.wifi.WifiNetworkSpecifier
import android.os.Build
import android.provider.Settings
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    private val channelName = "hexrobot/wifi"
    private var networkCallback: ConnectivityManager.NetworkCallback? = null
    private var pendingResult: MethodChannel.Result? = null
    private lateinit var connectivityManager: ConnectivityManager

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, channelName)
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "connectWifi" -> connectWifi(
                        call.argument<String>("ssid"),
                        call.argument<String>("password"),
                        result,
                    )
                    "releaseWifi" -> {
                        releaseWifi()
                        result.success(null)
                    }
                    else -> result.notImplemented()
                }
            }
    }

    private fun connectWifi(
        ssid: String?,
        password: String?,
        result: MethodChannel.Result,
    ) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
            result.success(false)
            return
        }
        if (ssid.isNullOrBlank() || password.isNullOrBlank()) {
            result.error("INVALID_WIFI", "Имя сети или пароль не заданы", null)
            return
        }

        releaseWifi()
        val specifier = WifiNetworkSpecifier.Builder()
            .setSsid(ssid)
            .setWpa2Passphrase(password)
            .build()
        val request = NetworkRequest.Builder()
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .removeCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .setNetworkSpecifier(specifier)
            .build()

        pendingResult = result
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                connectivityManager.bindProcessToNetwork(network)
                runOnUiThread {
                    pendingResult?.success(true)
                    pendingResult = null
                }
            }

            override fun onUnavailable() {
                runOnUiThread {
                    pendingResult?.error(
                        "WIFI_UNAVAILABLE",
                        "Не удалось подключиться к Wi‑Fi робота",
                        null,
                    )
                    pendingResult = null
                    networkCallback = null
                }
            }

            override fun onLost(network: Network) {
                connectivityManager.bindProcessToNetwork(null)
            }
        }
        networkCallback = callback
        try {
            connectivityManager.requestNetwork(request, callback, 60_000)
        } catch (exception: SecurityException) {
            networkCallback = null
            pendingResult = null
            result.error("WIFI_PERMISSION", exception.localizedMessage, null)
        }
    }

    private fun releaseWifi() {
        pendingResult?.error("WIFI_CANCELLED", "Подключение отменено", null)
        pendingResult = null
        networkCallback?.let {
            connectivityManager.bindProcessToNetwork(null)
            try {
                connectivityManager.unregisterNetworkCallback(it)
            } catch (_: IllegalArgumentException) {
                // The system can remove a timed-out request before we release it.
            }
        }
        networkCallback = null
    }

    override fun onDestroy() {
        releaseWifi()
        super.onDestroy()
    }
}
