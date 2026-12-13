package p002b0;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f588e;

    public /* synthetic */ V(Y y2, WebView webView, String str, int i2) {
        this.b = i2;
        this.f586c = y2;
        this.f587d = webView;
        this.f588e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(2);
                Y y2 = this.f586c;
                y2.b.b(y2, this.f587d, this.f588e, c0031p);
                break;
            case 1:
                C0031p c0031p2 = new C0031p(2);
                Y y3 = this.f586c;
                y3.b.c(y3, this.f587d, this.f588e, c0031p2);
                break;
            default:
                C0031p c0031p3 = new C0031p(2);
                Y y4 = this.f586c;
                y4.b.i(y4, this.f587d, this.f588e, c0031p3);
                break;
        }
    }
}
