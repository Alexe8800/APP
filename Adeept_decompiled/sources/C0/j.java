package C0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import x0.AbstractC0056p;
import x0.AbstractC0061v;
import x0.InterfaceC0062w;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC0056p implements InterfaceC0062w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f90h = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.l f91d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f92e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f93f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f94g;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public j(D0.l lVar, int i2) {
        this.f91d = lVar;
        this.f92e = i2;
        if ((lVar instanceof InterfaceC0062w ? (InterfaceC0062w) lVar : null) == null) {
            int i3 = AbstractC0061v.f1268a;
        }
        this.f93f = new m();
        this.f94g = new Object();
    }

    @Override // x0.AbstractC0056p
    public final void c(g0.i iVar, Runnable runnable) {
        this.f93f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f90h;
        if (atomicIntegerFieldUpdater.get(this) < this.f92e) {
            synchronized (this.f94g) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f92e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableI = i();
                if (runnableI == null) {
                    return;
                }
                this.f91d.c(this, new i(this, runnableI));
            }
        }
    }

    public final Runnable i() {
        while (true) {
            Runnable runnable = (Runnable) this.f93f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f94g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f90h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f93f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
