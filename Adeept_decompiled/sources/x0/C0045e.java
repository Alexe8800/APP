package x0;

import C0.AbstractC0000a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: x0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0045e extends AbstractC0063x implements InterfaceC0044d, i0.c, d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1238g = AtomicIntegerFieldUpdater.newUpdater(C0045e.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1239h = AtomicReferenceFieldUpdater.newUpdater(C0045e.class, Object.class, "_state");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1240i = AtomicReferenceFieldUpdater.newUpdater(C0045e.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0.d f1241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0.i f1242f;

    public C0045e(g0.d dVar, int i2) {
        super(i2);
        this.f1241e = dVar;
        this.f1242f = dVar.i();
        this._decisionAndIndex = 536870911;
        this._state = C0042b.f1235a;
    }

    public static void t(C0.v vVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + vVar + ", already has " + obj).toString());
    }

    public static Object w(Object obj, int i2, o0.l lVar) {
        return ((obj instanceof C0051k) || !AbstractC0059t.e(i2) || lVar == null) ? obj : new C0050j(obj, lVar, (CancellationException) null, 16);
    }

    @Override // x0.d0
    public final void a(z0.k kVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1238g;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1239h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0042b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof C0.v) {
                t(kVar, obj);
                throw null;
            }
            if (!(obj instanceof C0051k)) {
                if (obj instanceof C0050j) {
                    ((C0050j) obj).getClass();
                    return;
                }
                return;
            }
            C0051k c0051k = (C0051k) obj;
            c0051k.getClass();
            if (!C0051k.b.compareAndSet(c0051k, 0, 1)) {
                t(kVar, obj);
                throw null;
            }
            if (obj instanceof C0046f) {
                if (!(obj instanceof C0051k)) {
                    c0051k = null;
                }
                l(kVar, c0051k != null ? c0051k.f1249a : null);
                return;
            }
            return;
        }
    }

    @Override // x0.AbstractC0063x
    public final void b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1239h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof W) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0051k) {
                return;
            }
            if (!(obj2 instanceof C0050j)) {
                C0050j c0050j = new C0050j(obj2, (o0.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0050j)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C0050j c0050j2 = (C0050j) obj2;
            if (c0050j2.f1248d != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            Object obj3 = c0050j2.f1246a;
            if ((15 & 2) != 0) {
                c0050j2.getClass();
            }
            o0.l lVar = c0050j2.b;
            Object obj4 = c0050j2.f1247c;
            Throwable th = (15 & 16) != 0 ? c0050j2.f1248d : cancellationException;
            c0050j2.getClass();
            C0050j c0050j3 = new C0050j(obj3, lVar, obj4, th);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0050j3)) {
                    o0.l lVar2 = c0050j2.b;
                    if (lVar2 != null) {
                        k(lVar2, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // g0.d
    public final void c(Object obj) {
        Throwable thA = p008e0.d.a(obj);
        if (thA != null) {
            obj = new C0051k(thA, false);
        }
        v(obj, this.f1269d, null);
    }

    @Override // x0.AbstractC0063x
    public final g0.d d() {
        return this.f1241e;
    }

    @Override // x0.AbstractC0063x
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // x0.AbstractC0063x
    public final Object f(Object obj) {
        return obj instanceof C0050j ? ((C0050j) obj).f1246a : obj;
    }

    @Override // i0.c
    public final i0.c g() {
        g0.d dVar = this.f1241e;
        if (dVar instanceof i0.c) {
            return (i0.c) dVar;
        }
        return null;
    }

    @Override // g0.d
    public final g0.i i() {
        return this.f1242f;
    }

    @Override // x0.AbstractC0063x
    public final Object j() {
        return f1239h.get(this);
    }

    public final void k(o0.l lVar, Throwable th) {
        try {
            lVar.h(th);
        } catch (Throwable th2) {
            AbstractC0059t.c(this.f1242f, new C0.D("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(C0.v vVar, Throwable th) {
        g0.i iVar = this.f1242f;
        int i2 = f1238g.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            vVar.g(i2, iVar);
        } catch (Throwable th2) {
            AbstractC0059t.c(iVar, new C0.D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1239h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof W)) {
                return;
            }
            C0046f c0046f = new C0046f(this, th, obj instanceof C0.v);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0046f)) {
                    if (((W) obj) instanceof C0.v) {
                        l((C0.v) obj, th);
                    }
                    if (!s()) {
                        n();
                    }
                    o(this.f1269d);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1240i;
        InterfaceC0065z interfaceC0065z = (InterfaceC0065z) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0065z == null) {
            return;
        }
        interfaceC0065z.e();
        atomicReferenceFieldUpdater.set(this, V.b);
    }

    public final void o(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1238g;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z2 = i2 == 4;
                g0.d dVar = this.f1241e;
                if (z2 || !(dVar instanceof C0.h) || AbstractC0059t.e(i2) != AbstractC0059t.e(this.f1269d)) {
                    AbstractC0059t.g(this, dVar, z2);
                    return;
                }
                AbstractC0056p abstractC0056p = ((C0.h) dVar).f85e;
                g0.i iVar = ((C0.h) dVar).f86f.f729c;
                p0.h.b(iVar);
                if (abstractC0056p.g()) {
                    abstractC0056p.c(iVar, this);
                    return;
                }
                D dA = a0.a();
                if (dA.f1213d >= 4294967296L) {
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
                    AbstractC0059t.g(this, dVar, true);
                    do {
                    } while (dA.l());
                } catch (Throwable th) {
                    try {
                        h(th, null);
                    } finally {
                        dA.i();
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public final Object p() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zS = s();
        do {
            atomicIntegerFieldUpdater = f1238g;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zS) {
                    u();
                }
                Object obj = f1239h.get(this);
                if (obj instanceof C0051k) {
                    throw ((C0051k) obj).f1249a;
                }
                if (AbstractC0059t.e(this.f1269d)) {
                    K k2 = (K) this.f1242f.h(C0057q.f1257c);
                    if (k2 != null && !k2.b()) {
                        CancellationException cancellationExceptionV = ((T) k2).v();
                        b(obj, cancellationExceptionV);
                        throw cancellationExceptionV;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((InterfaceC0065z) f1240i.get(this)) == null) {
            r();
        }
        if (zS) {
            u();
        }
        return h0.a.b;
    }

    public final void q() {
        InterfaceC0065z interfaceC0065zR = r();
        if (interfaceC0065zR == null || (f1239h.get(this) instanceof W)) {
            return;
        }
        interfaceC0065zR.e();
        f1240i.set(this, V.b);
    }

    public final InterfaceC0065z r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        K k2 = (K) this.f1242f.h(C0057q.f1257c);
        if (k2 == null) {
            return null;
        }
        InterfaceC0065z interfaceC0065zD = AbstractC0059t.d(k2, true, new C0047g(this), 2);
        do {
            atomicReferenceFieldUpdater = f1240i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC0065zD)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC0065zD;
    }

    public final boolean s() {
        if (this.f1269d == 2) {
            g0.d dVar = this.f1241e;
            p0.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (C0.h.f84i.get((C0.h) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0059t.h(this.f1241e));
        sb.append("){");
        Object obj = f1239h.get(this);
        if (obj instanceof W) {
            str = "Active";
        } else {
            str = obj instanceof C0046f ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0059t.a(this));
        return sb.toString();
    }

    public final void u() {
        g0.d dVar = this.f1241e;
        Throwable th = null;
        C0.h hVar = dVar instanceof C0.h ? (C0.h) dVar : null;
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.h.f84i;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                C0.x xVar = AbstractC0000a.f77d;
                if (obj != xVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == xVar);
            }
            if (th == null) {
                return;
            }
            n();
            m(th);
        }
    }

    public final void v(Object obj, int i2, o0.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1239h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof W)) {
                if (obj2 instanceof C0046f) {
                    C0046f c0046f = (C0046f) obj2;
                    c0046f.getClass();
                    if (C0046f.f1243c.compareAndSet(c0046f, 0, 1)) {
                        if (lVar != null) {
                            k(lVar, c0046f.f1249a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objW = w(obj, i2, lVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objW)) {
                    if (!s()) {
                        n();
                    }
                    o(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }
}
