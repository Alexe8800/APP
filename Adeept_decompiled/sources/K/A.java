package K;

import android.view.KeyEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import p002b0.C0031p;
import p002b0.Y;
import p002b0.a0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f191e;

    public /* synthetic */ A(Object obj, Object obj2, Object obj3, int i2) {
        this.b = i2;
        this.f189c = obj;
        this.f190d = obj2;
        this.f191e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                B b = (B) this.f189c;
                b.getClass();
                H h2 = (H) this.f190d;
                b.c(false, Long.valueOf(h2.b), Long.valueOf(h2.f199a), ((KeyEvent) this.f191e).getEventTime());
                break;
            case 1:
                C0031p c0031p = new C0031p(2);
                Y y2 = (Y) this.f189c;
                y2.b.h(y2, (WebView) this.f190d, (WebResourceRequest) this.f191e, c0031p);
                break;
            default:
                C0031p c0031p2 = new C0031p(3);
                a0 a0Var = (a0) this.f189c;
                a0Var.f606a.h(a0Var, (WebView) this.f190d, (WebResourceRequest) this.f191e, c0031p2);
                break;
        }
    }
}
