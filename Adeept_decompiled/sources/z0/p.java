package z0;

import C0.x;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002b0.L;
import x0.AbstractC0041a;
import x0.AbstractC0059t;
import x0.C0051k;
import x0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC0041a implements q, g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f1335e;

    public p(g0.i iVar, c cVar) {
        super(iVar, true);
        this.f1335e = cVar;
    }

    @Override // x0.AbstractC0041a
    public final void K(Throwable th, boolean z2) {
        if (this.f1335e.e(th, false) || z2) {
            return;
        }
        AbstractC0059t.c(this.f1233d, th);
    }

    @Override // x0.AbstractC0041a
    public final void L(Object obj) {
        this.f1335e.e(null, false);
    }

    public final void N(L l2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c cVar = this.f1335e;
        cVar.getClass();
        do {
            atomicReferenceFieldUpdater = c.f1305l;
            if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, l2)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(cVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(cVar);
            x xVar = e.f1322q;
            if (obj != xVar) {
                if (obj == e.f1323r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            x xVar2 = e.f1323r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(cVar, xVar, xVar2)) {
                    l2.h(cVar.k());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(cVar) == xVar);
        }
    }

    @Override // x0.T, x0.K
    public final void a(CancellationException cancellationException) {
        Object objY = y();
        if (objY instanceof C0051k) {
            return;
        }
        if ((objY instanceof Q) && ((Q) objY).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new x0.L(r(), null, this);
        }
        p(cancellationException);
    }

    @Override // z0.s
    public final Object j(Object obj) {
        return this.f1335e.j(obj);
    }

    @Override // x0.T
    public final void p(CancellationException cancellationException) {
        this.f1335e.e(cancellationException, true);
        o(cancellationException);
    }
}
