package z0;

import C0.AbstractC0000a;
import C0.D;
import C0.v;
import C0.x;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import x0.AbstractC0059t;
import x0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f1329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceArray f1330f;

    public k(long j2, k kVar, c cVar, int i2) {
        super(j2, kVar, i2);
        this.f1329e = cVar;
        this.f1330f = new AtomicReferenceArray(e.b * 2);
    }

    @Override // C0.v
    public final int f() {
        return e.b;
    }

    @Override // C0.v
    public final void g(int i2, g0.i iVar) {
        c cVar;
        D dA;
        D dA2;
        int i3 = e.b;
        boolean z2 = i2 >= i3;
        if (z2) {
            i2 -= i3;
        }
        Object obj = this.f1330f.get(i2 * 2);
        while (true) {
            Object objK = k(i2);
            boolean z3 = objK instanceof d0;
            cVar = this.f1329e;
            if (z3 || (objK instanceof t)) {
                if (j(i2, objK, z2 ? e.f1316j : e.f1317k)) {
                    m(i2, null);
                    l(i2, !z2);
                    if (z2) {
                        p0.h.b(cVar);
                        o0.l lVar = cVar.f1306c;
                        if (lVar == null || (dA = AbstractC0000a.a(lVar, obj, null)) == null) {
                            return;
                        }
                        AbstractC0059t.c(iVar, dA);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == e.f1316j || objK == e.f1317k) {
                    break;
                }
                if (objK != e.f1313g && objK != e.f1312f) {
                    if (objK == e.f1315i || objK == e.f1310d || objK == e.f1318l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i2, null);
        if (z2) {
            p0.h.b(cVar);
            o0.l lVar2 = cVar.f1306c;
            if (lVar2 == null || (dA2 = AbstractC0000a.a(lVar2, obj, null)) == null) {
                return;
            }
            AbstractC0059t.c(iVar, dA2);
        }
    }

    public final boolean j(int i2, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f1330f;
        int i3 = (i2 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i2) {
        return this.f1330f.get((i2 * 2) + 1);
    }

    public final void l(int i2, boolean z2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater2;
        long j3;
        if (z2) {
            c cVar = this.f1329e;
            p0.h.b(cVar);
            long j4 = (this.f113c * ((long) e.b)) + ((long) i2);
            if (!cVar.r()) {
                do {
                    atomicLongFieldUpdater = c.f1299f;
                } while (atomicLongFieldUpdater.get(cVar) <= j4);
                int i3 = e.f1309c;
                int i4 = 0;
                while (true) {
                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = c.f1300g;
                    if (i4 < i3) {
                        long j5 = atomicLongFieldUpdater.get(cVar);
                        if (j5 == (atomicLongFieldUpdater3.get(cVar) & 4611686018427387903L) && j5 == atomicLongFieldUpdater.get(cVar)) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        do {
                            j2 = atomicLongFieldUpdater3.get(cVar);
                        } while (!atomicLongFieldUpdater3.compareAndSet(cVar, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
                        while (true) {
                            long j6 = atomicLongFieldUpdater.get(cVar);
                            atomicLongFieldUpdater2 = c.f1300g;
                            long j7 = atomicLongFieldUpdater2.get(cVar);
                            long j8 = j7 & 4611686018427387903L;
                            boolean z3 = (j7 & 4611686018427387904L) != 0;
                            if (j6 == j8 && j6 == atomicLongFieldUpdater.get(cVar)) {
                                break;
                            } else if (!z3) {
                                atomicLongFieldUpdater2.compareAndSet(cVar, j7, j8 + 4611686018427387904L);
                            }
                        }
                        do {
                            j3 = atomicLongFieldUpdater2.get(cVar);
                        } while (!atomicLongFieldUpdater2.compareAndSet(cVar, j3, j3 & 4611686018427387903L));
                    }
                }
            }
        }
        h();
    }

    public final void m(int i2, Object obj) {
        this.f1330f.lazySet(i2 * 2, obj);
    }

    public final void n(int i2, x xVar) {
        this.f1330f.set((i2 * 2) + 1, xVar);
    }
}
