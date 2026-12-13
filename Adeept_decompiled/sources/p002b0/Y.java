package p002b0;

import K.A;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends WebViewClientCompat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f598d = 0;
    public final C0028m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f599c = false;

    public Y(C0028m c0028m) {
        this.b = c0028m;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
        this.b.f641a.c(new U(this, webView, str, z2, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.b.f641a.c(new V(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.b.f641a.c(new V(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        this.b.f641a.c(new T(this, webView, i2, str, str2, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.b.f641a.c(new W(this, webView, httpAuthHandler, str, str2, 0));
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.b.f641a.c(new X(this, webView, webResourceRequest, webResourceResponse, 1));
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.b.f641a.c(new A(this, webView, webResourceRequest, 1));
        return webResourceRequest.isForMainFrame() && this.f599c;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.b.f641a.c(new V(this, webView, str, 2));
        return this.f599c;
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }
}
