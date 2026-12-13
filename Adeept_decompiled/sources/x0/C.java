package x0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class C extends D implements InterfaceC0062w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1210g = AtomicReferenceFieldUpdater.newUpdater(C.class, Object.class, "_queue");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1211h = AtomicReferenceFieldUpdater.newUpdater(C.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1212i = AtomicIntegerFieldUpdater.newUpdater(C.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // x0.AbstractC0056p
    public final void c(g0.i iVar, Runnable runnable) {
        n(runnable);
    }

    @Override // x0.D
    public void m() {
        a0.f1234a.set(null);
        f1212i.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1210g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C0.x xVar = AbstractC0059t.b;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof C0.o) {
                ((C0.o) obj).b();
                break;
            } else {
                if (obj == xVar) {
                    break;
                }
                C0.o oVar = new C0.o(8, true);
                oVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (q() <= 0) {
        }
        System.nanoTime();
    }

    public void n(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1210g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f1212i.get(this) == 0) {
                if (obj == null) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == null);
                } else if (obj instanceof C0.o) {
                    C0.o oVar = (C0.o) obj;
                    int iA = oVar.a(runnable);
                    if (iA == 0) {
                        break;
                    }
                    if (iA == 1) {
                        C0.o oVarC = oVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (iA != 2) {
                    }
                } else if (obj != AbstractC0059t.b) {
                    C0.o oVar2 = new C0.o(8, true);
                    oVar2.a((Runnable) obj);
                    oVar2.a(runnable);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar2)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            RunnableC0060u.f1266j.n(runnable);
            return;
        }
        Thread threadJ = j();
        if (Thread.currentThread() != threadJ) {
            LockSupport.unpark(threadJ);
        }
    }

    public final long o() {
        f0.c cVar = this.f1215f;
        if (((cVar == null || cVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj = f1210g.get(this);
        if (obj != null) {
            if (!(obj instanceof C0.o)) {
                return obj == AbstractC0059t.b ? Long.MAX_VALUE : 0L;
            }
            long j2 = C0.o.f101f.get((C0.o) obj);
            if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
        }
        return Long.MAX_VALUE;
    }

    public final boolean p() {
        f0.c cVar = this.f1215f;
        if (!(cVar != null ? cVar.isEmpty() : true)) {
            return false;
        }
        Object obj = f1210g.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C0.o) {
            long j2 = C0.o.f101f.get((C0.o) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0059t.b) {
            return true;
        }
        return false;
    }

    public final long q() {
        Runnable runnable;
        if (l()) {
            return 0L;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1210g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (obj instanceof C0.o) {
                C0.o oVar = (C0.o) obj;
                Object objD = oVar.d();
                if (objD != C0.o.f102g) {
                    runnable = (Runnable) objD;
                    break;
                }
                C0.o oVarC = oVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == AbstractC0059t.b) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        if (runnable == null) {
            return o();
        }
        runnable.run();
        return 0L;
    }
}
