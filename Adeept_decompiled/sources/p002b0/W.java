package p002b0;

import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HttpAuthHandler f590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WebViewClient f593g;

    public /* synthetic */ W(WebViewClient webViewClient, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2, int i2) {
        this.b = i2;
        this.f593g = webViewClient;
        this.f589c = webView;
        this.f590d = httpAuthHandler;
        this.f591e = str;
        this.f592f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(2);
                Y y2 = (Y) this.f593g;
                y2.b.e(y2, this.f589c, this.f590d, this.f591e, this.f592f, c0031p);
                break;
            default:
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var = (a0) this.f593g;
                a0Var.f606a.e(a0Var, this.f589c, this.f590d, this.f591e, this.f592f, c0031p2);
                break;
        }
    }
}
