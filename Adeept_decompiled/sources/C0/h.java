package C0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.AbstractC0056p;
import x0.AbstractC0059t;
import x0.AbstractC0063x;
import x0.C0051k;
import x0.C0052l;
import x0.a0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0063x implements i0.c, g0.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f84i = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0056p f85e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0.b f86f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f87g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f88h;

    public h(AbstractC0056p abstractC0056p, i0.b bVar) {
        super(-1);
        this.f85e = abstractC0056p;
        this.f86f = bVar;
        this.f87g = AbstractC0000a.f76c;
        g0.i iVar = bVar.f729c;
        p0.h.b(iVar);
        this.f88h = AbstractC0000a.k(iVar);
    }

    @Override // x0.AbstractC0063x
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0052l) {
            ((C0052l) obj).b.h(cancellationException);
        }
    }

    @Override // g0.d
    public final void c(Object obj) {
        i0.b bVar = this.f86f;
        g0.i iVar = bVar.f729c;
        p0.h.b(iVar);
        Throwable thA = p008e0.d.a(obj);
        Object c0051k = thA == null ? obj : new C0051k(thA, false);
        AbstractC0056p abstractC0056p = this.f85e;
        if (abstractC0056p.g()) {
            this.f87g = c0051k;
            this.f1269d = 0;
            abstractC0056p.c(iVar, this);
            return;
        }
        x0.D dA = a0.a();
        if (dA.f1213d >= 4294967296L) {
            this.f87g = c0051k;
            this.f1269d = 0;
            f0.c cVar = dA.f1215f;
            if (cVar == null) {
                cVar = new f0.c();
                dA.f1215f = cVar;
            }
            cVar.addLast(this);
            return;
        }
        dA.k(true);
        try {
            g0.i iVar2 = bVar.f729c;
            p0.h.b(iVar2);
            Object objL = AbstractC0000a.l(iVar2, this.f88h);
            try {
                bVar.c(obj);
                AbstractC0000a.g(iVar2, objL);
                while (dA.l()) {
                }
            } catch (Throwable th) {
                AbstractC0000a.g(iVar2, objL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2, null);
            } finally {
                dA.i();
            }
        }
    }

    @Override // i0.c
    public final i0.c g() {
        i0.b bVar = this.f86f;
        if (bVar instanceof i0.c) {
            return bVar;
        }
        return null;
    }

    @Override // g0.d
    public final g0.i i() {
        g0.i iVar = this.f86f.f729c;
        p0.h.b(iVar);
        return iVar;
    }

    @Override // x0.AbstractC0063x
    public final Object j() {
        Object obj = this.f87g;
        this.f87g = AbstractC0000a.f76c;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f85e + ", " + AbstractC0059t.h(this.f86f) + ']';
    }

    @Override // x0.AbstractC0063x
    public final g0.d d() {
        return this;
    }
}
