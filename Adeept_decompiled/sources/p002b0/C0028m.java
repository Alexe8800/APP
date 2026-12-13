package p002b0;

import Q.a;
import android.hardware.display.DisplayManager;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import f0.f;
import java.util.ArrayList;
import java.util.Iterator;
import o0.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p0.h;

/* JADX INFO: renamed from: b0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f641a;

    public C0028m(K k2, int i2) {
        switch (i2) {
            case 1:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 2:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 4:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 5:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 6:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 7:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 8:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 9:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            case 10:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
            default:
                h.e(k2, "pigeonRegistrar");
                this.f641a = k2;
                break;
        }
    }

    public void a(WebViewClient webViewClient, WebView webView, String str, boolean z2, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", k2.a(), (H.a) null).d(f.C(webViewClient, webView, str, Boolean.valueOf(z2)), new I(6, lVar));
    }

    public void b(WebViewClient webViewClient, WebView webView, String str, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", k2.a(), (H.a) null).d(f.C(webViewClient, webView, str), new I(2, lVar));
    }

    public void c(WebViewClient webViewClient, WebView webView, String str, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", k2.a(), (H.a) null).d(f.C(webViewClient, webView, str), new I(0, lVar));
    }

    public void d(WebViewClient webViewClient, WebView webView, long j2, String str, String str2, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(str, "descriptionArg");
        h.e(str2, "failingUrlArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedError", k2.a(), (H.a) null).d(f.C(webViewClient, webView, Long.valueOf(j2), str, str2), new I(3, lVar));
    }

    public void e(WebViewClient webViewClient, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(httpAuthHandler, "handlerArg");
        h.e(str, "hostArg");
        h.e(str2, "realmArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", k2.a(), (H.a) null).d(f.C(webViewClient, webView, httpAuthHandler, str, str2), new I(4, lVar));
    }

    public void f(WebViewClient webViewClient, WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(webResourceRequest, "requestArg");
        h.e(webResourceResponse, "responseArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", k2.a(), (H.a) null).d(f.C(webViewClient, webView, webResourceRequest, webResourceResponse), new I(7, lVar));
    }

    public e0 g() {
        DisplayManager displayManager = (DisplayManager) this.f641a.f558d.getSystemService("display");
        ArrayList arrayListB = E0.a.B(displayManager);
        e0 e0Var = new e0(this);
        ArrayList arrayListB2 = E0.a.B(displayManager);
        arrayListB2.removeAll(arrayListB);
        if (!arrayListB2.isEmpty()) {
            Iterator it = arrayListB2.iterator();
            while (it.hasNext()) {
                displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
                displayManager.registerDisplayListener(new C0029n(arrayListB2, displayManager, 0), null);
            }
        }
        return e0Var;
    }

    public void h(WebViewClient webViewClient, WebView webView, WebResourceRequest webResourceRequest, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(webResourceRequest, "requestArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", k2.a(), (H.a) null).d(f.C(webViewClient, webView, webResourceRequest), new I(1, lVar));
    }

    public void i(WebViewClient webViewClient, WebView webView, String str, l lVar) {
        h.e(webViewClient, "pigeon_instanceArg");
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        K k2 = this.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.urlLoading", k2.a(), (H.a) null).d(f.C(webViewClient, webView, str), new I(5, lVar));
    }
}
