package p002b0;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WebViewClient f581g;

    public /* synthetic */ T(WebViewClient webViewClient, WebView webView, int i2, String str, String str2, int i3) {
        this.b = i3;
        this.f581g = webViewClient;
        this.f577c = webView;
        this.f578d = i2;
        this.f579e = str;
        this.f580f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                long j2 = this.f578d;
                C0031p c0031p = new C0031p(2);
                Y y2 = (Y) this.f581g;
                y2.b.d(y2, this.f577c, j2, this.f579e, this.f580f, c0031p);
                break;
            default:
                long j3 = this.f578d;
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var = (a0) this.f581g;
                a0Var.f606a.d(a0Var, this.f577c, j3, this.f579e, this.f580f, c0031p2);
                break;
        }
    }
}
