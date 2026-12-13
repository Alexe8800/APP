package p002b0;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f602e;

    public /* synthetic */ Z(a0 a0Var, WebView webView, String str, int i2) {
        this.b = i2;
        this.f600c = a0Var;
        this.f601d = webView;
        this.f602e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(3);
                a0 a0Var = this.f600c;
                a0Var.f606a.c(a0Var, this.f601d, this.f602e, c0031p);
                break;
            case 1:
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var2 = this.f600c;
                a0Var2.f606a.b(a0Var2, this.f601d, this.f602e, c0031p2);
                break;
            default:
                C0031p c0031p3 = new C0031p(3);
                a0 a0Var3 = this.f600c;
                a0Var3.f606a.i(a0Var3, this.f601d, this.f602e, c0031p3);
                break;
        }
    }
}
