package p002b0;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewClient f585f;

    public /* synthetic */ U(WebViewClient webViewClient, WebView webView, String str, boolean z2, int i2) {
        this.b = i2;
        this.f585f = webViewClient;
        this.f582c = webView;
        this.f583d = str;
        this.f584e = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(2);
                Y y2 = (Y) this.f585f;
                y2.b.a(y2, this.f582c, this.f583d, this.f584e, c0031p);
                break;
            default:
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var = (a0) this.f585f;
                a0Var.f606a.a(a0Var, this.f582c, this.f583d, this.f584e, c0031p2);
                break;
        }
    }
}
