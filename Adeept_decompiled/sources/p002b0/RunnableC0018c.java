package p002b0;

import p0.h;

/* JADX INFO: renamed from: b0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0018c implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0019d f608c;

    public /* synthetic */ RunnableC0018c(C0019d c0019d, int i2) {
        this.b = i2;
        this.f608c = c0019d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                C0019d c0019d = this.f608c;
                h.e(c0019d, "this$0");
                c0019d.g();
                break;
            case 1:
                C0019d c0019d2 = this.f608c;
                h.e(c0019d2, "this$0");
                c0019d2.g();
                break;
            default:
                C0019d c0019d3 = this.f608c;
                h.e(c0019d3, "this$0");
                c0019d3.g();
                break;
        }
    }
}
