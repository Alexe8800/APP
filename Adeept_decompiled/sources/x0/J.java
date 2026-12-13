package x0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class J extends M {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1218g = AtomicIntegerFieldUpdater.newUpdater(J.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0.l f1219f;

    public J(o0.l lVar) {
        this.f1219f = lVar;
    }

    @Override // o0.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return p008e0.g.f676a;
    }

    @Override // x0.O
    public final void o(Throwable th) {
        if (f1218g.compareAndSet(this, 0, 1)) {
            this.f1219f.h(th);
        }
    }
}
