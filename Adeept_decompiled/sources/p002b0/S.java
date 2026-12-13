package p002b0;

import Q.a;
import android.net.Uri;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import f0.f;
import java.util.List;
import java.util.Objects;
import o0.l;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class S extends O {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f571h = 0;
    public final C0028m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f572c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f573d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f574e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f575f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f576g = false;

    public S(C0028m c0028m) {
        this.b = c0028m;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(consoleMessage, "messageArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", k2.a(), (H.a) null).d(f.C(this, consoleMessage), new C0038x(21, c0031p));
        return this.f573d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", k2.a(), (H.a) null).d(E0.a.p(this), new C0038x(16, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(str, "originArg");
        h.e(callback, "callbackArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", k2.a(), (H.a) null).d(f.C(this, str, callback), new C0038x(22, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", k2.a(), (H.a) null).d(E0.a.p(this), new C0038x(18, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f574e) {
            return false;
        }
        L l2 = new L(0, new P(this, jsResult, 1));
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        h.e(str2, "messageArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", k2.a(), (H.a) null).d(f.C(this, webView, str, str2), new D(l2, 1));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f575f) {
            return false;
        }
        L l2 = new L(0, new P(this, jsResult, 0));
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        h.e(str2, "messageArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", k2.a(), (H.a) null).d(f.C(this, webView, str, str2), new D(l2, 3));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!this.f576g) {
            return false;
        }
        L l2 = new L(0, new P(this, jsPromptResult, 2));
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(webView, "webViewArg");
        h.e(str, "urlArg");
        h.e(str2, "messageArg");
        h.e(str3, "defaultValueArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", k2.a(), (H.a) null).d(f.C(this, webView, str, str2, str3), new D(l2, 0));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(permissionRequest, "requestArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", k2.a(), (H.a) null).d(f.C(this, permissionRequest), new C0038x(19, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i2) {
        long j2 = i2;
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(webView, "webViewArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", k2.a(), (H.a) null).d(f.C(this, webView, Long.valueOf(j2)), new C0038x(17, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C0031p c0031p = new C0031p(1);
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(view, "viewArg");
        h.e(customViewCallback, "callbackArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", k2.a(), (H.a) null).d(f.C(this, view, customViewCallback), new C0038x(20, c0031p));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        final boolean z2 = this.f572c;
        L l2 = new L(0, new l() { // from class: b0.Q
            @Override // o0.l
            public final Object h(Object obj) {
                M m2 = (M) obj;
                S s2 = this.b;
                s2.getClass();
                if (m2.f564d) {
                    K k2 = s2.b.f641a;
                    Throwable th = m2.f563c;
                    Objects.requireNonNull(th);
                    k2.getClass();
                    K.b(th);
                    return null;
                }
                List list = (List) m2.b;
                Objects.requireNonNull(list);
                if (!z2) {
                    return null;
                }
                Uri[] uriArr = new Uri[list.size()];
                for (int i2 = 0; i2 < list.size(); i2++) {
                    uriArr[i2] = Uri.parse((String) list.get(i2));
                }
                valueCallback.onReceiveValue(uriArr);
                return null;
            }
        });
        C0028m c0028m = this.b;
        c0028m.getClass();
        h.e(webView, "webViewArg");
        h.e(fileChooserParams, "paramsArg");
        K k2 = c0028m.f641a;
        k2.getClass();
        new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", k2.a(), (H.a) null).d(f.C(this, webView, fileChooserParams), new D(l2, 2));
        return z2;
    }
}
