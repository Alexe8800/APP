package p002b0;

import Q.a;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import f0.f;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebViewClient f594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebResourceRequest f596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f597f;

    public /* synthetic */ X(WebViewClient webViewClient, WebView webView, WebResourceRequest webResourceRequest, Object obj, int i2) {
        this.b = i2;
        this.f594c = webViewClient;
        this.f595d = webView;
        this.f596e = webResourceRequest;
        this.f597f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebResourceRequest webResourceRequest = this.f596e;
        WebView webView = this.f595d;
        int i2 = 4;
        Object obj = this.f597f;
        WebViewClient webViewClient = this.f594c;
        int i3 = 3;
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(2);
                Y y2 = (Y) webViewClient;
                C0028m c0028m = y2.b;
                c0028m.getClass();
                h.e(webView, "webViewArg");
                h.e(webResourceRequest, "requestArg");
                K k2 = c0028m.f641a;
                k2.getClass();
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestErrorCompat", k2.a(), (H.a) null).d(f.C(y2, webView, webResourceRequest, (p023w.h) obj), new G(i3, c0031p));
                break;
            case 1:
                Y y3 = (Y) webViewClient;
                y3.b.f(y3, this.f595d, this.f596e, (WebResourceResponse) obj, new C0031p(2));
                break;
            case 2:
                WebResourceError webResourceError = (WebResourceError) obj;
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var = (a0) webViewClient;
                C0028m c0028m2 = a0Var.f606a;
                c0028m2.getClass();
                h.e(webView, "webViewArg");
                h.e(webResourceRequest, "requestArg");
                h.e(webResourceError, "errorArg");
                K k3 = c0028m2.f641a;
                k3.getClass();
                new a(k3.f556a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", k3.a(), (H.a) null).d(f.C(a0Var, webView, webResourceRequest, webResourceError), new G(i2, c0031p2));
                break;
            default:
                a0 a0Var2 = (a0) webViewClient;
                a0Var2.f606a.f(a0Var2, this.f595d, this.f596e, (WebResourceResponse) obj, new C0031p(3));
                break;
        }
    }
}
