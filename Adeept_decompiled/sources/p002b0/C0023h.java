package p002b0;

import F.b;
import Q.a;
import U.n;
import android.os.Build;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import f0.f;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p0.h;
import p023w.k;
import p023w.l;

/* JADX INFO: renamed from: b0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0023h extends C0017b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f629d;

    public C0023h(K k2) {
        h.e(k2, "registrar");
        this.f629d = k2;
    }

    @Override // p002b0.C0017b, U.o
    public final Object f(byte b, ByteBuffer byteBuffer) {
        h.e(byteBuffer, "buffer");
        if (b != -128) {
            return super.f(b, byteBuffer);
        }
        C0019d c0019d = this.f629d.b;
        Object objE = e(byteBuffer);
        h.c(objE, "null cannot be cast to non-null type kotlin.Long");
        return c0019d.e(((Long) objE).longValue());
    }

    @Override // p002b0.C0017b, U.o
    public final void k(n nVar, Object obj) {
        r rVar;
        EnumC0025j enumC0025j;
        int errorCode;
        CharSequence description;
        int i2 = 7;
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof r) || (obj instanceof EnumC0025j) || obj == null) {
            super.k(nVar, obj);
            return;
        }
        boolean z2 = obj instanceof WebResourceRequest;
        K k2 = this.f629d;
        if (z2) {
            k2.getClass();
            WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
            C0019d c0019d = k2.b;
            if (!c0019d.d(webResourceRequest)) {
                long jB = c0019d.b(webResourceRequest);
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(jB), webResourceRequest.getUrl().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame()), Build.VERSION.SDK_INT >= 24 ? Boolean.valueOf(webResourceRequest.isRedirect()) : null, Boolean.valueOf(webResourceRequest.hasGesture()), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders() == null ? Collections.emptyMap() : webResourceRequest.getRequestHeaders()), new C0038x(25));
            }
        } else if (obj instanceof WebResourceResponse) {
            k2.getClass();
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            C0019d c0019d2 = k2.b;
            if (!c0019d2.d(webResourceResponse)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(c0019d2.b(webResourceResponse)), Long.valueOf(webResourceResponse.getStatusCode())), new C0038x(26));
            }
        } else if (Build.VERSION.SDK_INT >= 23 && b.k(obj)) {
            k2.getClass();
            WebResourceError webResourceErrorD = b.d(obj);
            h.e(webResourceErrorD, "pigeon_instanceArg");
            C0019d c0019d3 = k2.b;
            if (!c0019d3.d(webResourceErrorD)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(c0019d3.b(webResourceErrorD)), Long.valueOf(webResourceErrorD.getErrorCode()), webResourceErrorD.getDescription().toString()), new C0038x(23));
            }
        } else if (obj instanceof p023w.h) {
            k2.getClass();
            p023w.h hVar = (p023w.h) obj;
            C0019d c0019d4 = k2.b;
            if (!c0019d4.d(hVar)) {
                long jB2 = c0019d4.b(hVar);
                p023w.b bVar = k.b;
                if (bVar.a()) {
                    if (hVar.f1200a == null) {
                        hVar.f1200a = b.d(((WebkitToCompatConverterBoundaryInterface) l.f1205a.b).convertWebResourceError(Proxy.getInvocationHandler(hVar.b)));
                    }
                    errorCode = hVar.f1200a.getErrorCode();
                } else {
                    if (!bVar.b()) {
                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                    }
                    if (hVar.b == null) {
                        hVar.b = (WebResourceErrorBoundaryInterface) E0.a.d(WebResourceErrorBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) l.f1205a.b).convertWebResourceError(hVar.f1200a));
                    }
                    errorCode = hVar.b.getErrorCode();
                }
                long j2 = errorCode;
                p023w.b bVar2 = k.f1202a;
                if (bVar2.a()) {
                    if (hVar.f1200a == null) {
                        hVar.f1200a = b.d(((WebkitToCompatConverterBoundaryInterface) l.f1205a.b).convertWebResourceError(Proxy.getInvocationHandler(hVar.b)));
                    }
                    description = hVar.f1200a.getDescription();
                } else {
                    if (!bVar2.b()) {
                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                    }
                    if (hVar.b == null) {
                        hVar.b = (WebResourceErrorBoundaryInterface) E0.a.d(WebResourceErrorBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) l.f1205a.b).convertWebResourceError(hVar.f1200a));
                    }
                    description = hVar.b.getDescription();
                }
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(jB2), Long.valueOf(j2), description.toString()), new C0038x(24));
            }
        } else if (obj instanceof c0) {
            k2.getClass();
            c0 c0Var = (c0) obj;
            C0019d c0019d5 = k2.b;
            if (!c0019d5.d(c0Var)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(c0019d5.b(c0Var)), Long.valueOf(c0Var.f609a), Long.valueOf(c0Var.b)), new G(5));
            }
        } else if (obj instanceof ConsoleMessage) {
            k2.getClass();
            ConsoleMessage consoleMessage = (ConsoleMessage) obj;
            C0019d c0019d6 = k2.b;
            if (!c0019d6.d(consoleMessage)) {
                long jB3 = c0019d6.b(consoleMessage);
                long jLineNumber = consoleMessage.lineNumber();
                String strMessage = consoleMessage.message();
                int i3 = AbstractC0026k.f639a[consoleMessage.messageLevel().ordinal()];
                if (i3 == 1) {
                    enumC0025j = EnumC0025j.TIP;
                } else if (i3 == 2) {
                    enumC0025j = EnumC0025j.LOG;
                } else if (i3 == 3) {
                    enumC0025j = EnumC0025j.WARNING;
                } else if (i3 != 4) {
                    enumC0025j = i3 != 5 ? EnumC0025j.UNKNOWN : EnumC0025j.DEBUG;
                } else {
                    enumC0025j = EnumC0025j.ERROR;
                }
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(jB3), Long.valueOf(jLineNumber), strMessage, enumC0025j, consoleMessage.sourceId()), new C0038x(0));
            }
        } else if (obj instanceof CookieManager) {
            k2.getClass();
            CookieManager cookieManager = (CookieManager) obj;
            C0019d c0019d7 = k2.b;
            if (!c0019d7.d(cookieManager)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d7.b(cookieManager))), new C0038x(1));
            }
        } else if (obj instanceof WebView) {
            k2.getClass();
            WebView webView = (WebView) obj;
            C0019d c0019d8 = k2.b;
            if (!c0019d8.d(webView)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d8.b(webView))), new G(0));
            }
        } else if (obj instanceof WebSettings) {
            k2.getClass();
            WebSettings webSettings = (WebSettings) obj;
            C0019d c0019d9 = k2.b;
            if (!c0019d9.d(webSettings)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d9.b(webSettings))), new C0038x(27));
            }
        } else if (obj instanceof C0037w) {
            k2.getClass();
            if (!k2.b.d((C0037w) obj)) {
                throw new IllegalStateException("Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.");
            }
        } else if (obj instanceof WebViewClient) {
            k2.getClass();
            WebViewClient webViewClient = (WebViewClient) obj;
            C0019d c0019d10 = k2.b;
            if (!c0019d10.d(webViewClient)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d10.b(webViewClient))), new G(2));
            }
        } else if (obj instanceof DownloadListener) {
            k2.getClass();
            if (!k2.b.d((DownloadListener) obj)) {
                throw new IllegalStateException("Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.");
            }
        } else if (obj instanceof S) {
            k2.getClass();
            S s2 = (S) obj;
            C0019d c0019d11 = k2.b;
            if (!c0019d11.d(s2)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d11.b(s2))), new C0038x(15));
            }
        } else if (obj instanceof C0033s) {
            k2.getClass();
            C0033s c0033s = (C0033s) obj;
            C0019d c0019d12 = k2.b;
            if (!c0019d12.d(c0033s)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d12.b(c0033s))), new C0038x(6));
            }
        } else if (obj instanceof WebStorage) {
            k2.getClass();
            WebStorage webStorage = (WebStorage) obj;
            C0019d c0019d13 = k2.b;
            if (!c0019d13.d(webStorage)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d13.b(webStorage))), new C0038x(28));
            }
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            k2.getClass();
            WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj;
            C0019d c0019d14 = k2.b;
            if (!c0019d14.d(fileChooserParams)) {
                long jB4 = c0019d14.b(fileChooserParams);
                boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
                List listAsList = Arrays.asList(fileChooserParams.getAcceptTypes());
                int mode = fileChooserParams.getMode();
                if (mode == 0) {
                    rVar = r.OPEN;
                } else if (mode != 1) {
                    rVar = mode != 3 ? r.UNKNOWN : r.SAVE;
                } else {
                    rVar = r.OPEN_MULTIPLE;
                }
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(jB4), Boolean.valueOf(zIsCaptureEnabled), listAsList, rVar, fileChooserParams.getFilenameHint()), new C0038x(5));
            }
        } else if (obj instanceof PermissionRequest) {
            k2.getClass();
            PermissionRequest permissionRequest = (PermissionRequest) obj;
            C0019d c0019d15 = k2.b;
            if (!c0019d15.d(permissionRequest)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", k2.a(), (H.a) null).d(f.C(Long.valueOf(c0019d15.b(permissionRequest)), Arrays.asList(permissionRequest.getResources())), new C0038x(11));
            }
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            k2.getClass();
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
            C0019d c0019d16 = k2.b;
            if (!c0019d16.d(customViewCallback)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d16.b(customViewCallback))), new C0038x(2));
            }
        } else if (obj instanceof View) {
            k2.getClass();
            View view = (View) obj;
            C0019d c0019d17 = k2.b;
            if (!c0019d17.d(view)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d17.b(view))), new C0038x(14));
            }
        } else if (obj instanceof GeolocationPermissions.Callback) {
            k2.getClass();
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
            C0019d c0019d18 = k2.b;
            if (!c0019d18.d(callback)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d18.b(callback))), new C0038x(i2));
            }
        } else if (obj instanceof HttpAuthHandler) {
            k2.getClass();
            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
            C0019d c0019d19 = k2.b;
            if (!c0019d19.d(httpAuthHandler)) {
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", k2.a(), (H.a) null).d(E0.a.p(Long.valueOf(c0019d19.b(httpAuthHandler))), new C0038x(9));
            }
        }
        if (!k2.b.d(obj)) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
        }
        nVar.write(128);
        C0019d c0019d20 = k2.b;
        c0019d20.f();
        Long l2 = (Long) c0019d20.b.get(obj);
        if (l2 != null) {
            c0019d20.f612d.put(l2, obj);
        }
        k(nVar, l2);
    }
}
