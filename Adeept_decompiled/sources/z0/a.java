package z0;

import C0.w;
import C0.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.AbstractC0059t;
import x0.C0045e;
import x0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d0 {
    public Object b = e.p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0045e f1295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f1296d;

    public a(c cVar) {
        this.f1296d = cVar;
    }

    @Override // x0.d0
    public final void a(k kVar, int i2) {
        C0045e c0045e = this.f1295c;
        if (c0045e != null) {
            c0045e.a(kVar, i2);
        }
    }

    public final Object b(A0.e eVar) throws Throwable {
        C0045e c0045e;
        C0.q qVar;
        Boolean bool;
        int i2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f1302i;
        c cVar = this.f1296d;
        k kVar = (k) atomicReferenceFieldUpdater.get(cVar);
        while (true) {
            cVar.getClass();
            if (cVar.o(c.f1297d.get(cVar), true)) {
                this.b = e.f1318l;
                Throwable thK = cVar.k();
                if (thK == null) {
                    return Boolean.FALSE;
                }
                int i3 = w.f114a;
                throw thK;
            }
            long andIncrement = c.f1298e.getAndIncrement(cVar);
            long j2 = e.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (kVar.f113c != j3) {
                k kVarI = cVar.i(j3, kVar);
                if (kVarI == null) {
                    continue;
                } else {
                    kVar = kVarI;
                }
            }
            Object objW = cVar.w(kVar, i4, andIncrement, null);
            x xVar = e.f1319m;
            if (objW == xVar) {
                throw new IllegalStateException("unreachable");
            }
            x xVar2 = e.f1321o;
            if (objW == xVar2) {
                if (andIncrement < cVar.m()) {
                    kVar.a();
                }
            } else {
                if (objW != e.f1320n) {
                    kVar.a();
                    this.b = objW;
                    return Boolean.TRUE;
                }
                c cVar2 = this.f1296d;
                C0045e c0045eB = AbstractC0059t.b(p000a.a.m(eVar));
                try {
                    this.f1295c = c0045eB;
                    c0045e = c0045eB;
                    try {
                        Object objW2 = cVar2.w(kVar, i4, andIncrement, this);
                        if (objW2 != xVar) {
                            g0.i iVar = c0045e.f1242f;
                            o0.l lVar = cVar2.f1306c;
                            if (objW2 == xVar2) {
                                if (andIncrement < cVar2.m()) {
                                    kVar.a();
                                }
                                k kVar2 = (k) c.f1302i.get(cVar2);
                                while (true) {
                                    if (cVar2.o(c.f1297d.get(cVar2), true)) {
                                        C0045e c0045e2 = this.f1295c;
                                        p0.h.b(c0045e2);
                                        this.f1295c = null;
                                        this.b = e.f1318l;
                                        Throwable thK2 = cVar.k();
                                        if (thK2 != null) {
                                            c0045e2.c(E0.a.j(thK2));
                                            break;
                                        }
                                        c0045e2.c(Boolean.FALSE);
                                        break;
                                    }
                                    long andIncrement2 = c.f1298e.getAndIncrement(cVar2);
                                    long j4 = e.b;
                                    long j5 = andIncrement2 / j4;
                                    int i5 = (int) (andIncrement2 % j4);
                                    if (kVar2.f113c != j5) {
                                        k kVarI2 = cVar2.i(j5, kVar2);
                                        if (kVarI2 != null) {
                                            kVar2 = kVarI2;
                                        }
                                    }
                                    o0.l lVar2 = lVar;
                                    Object objW3 = cVar2.w(kVar2, i5, andIncrement2, this);
                                    if (objW3 == e.f1319m) {
                                        a(kVar2, i5);
                                        break;
                                    }
                                    if (objW3 == e.f1321o) {
                                        if (andIncrement2 < cVar2.m()) {
                                            kVar2.a();
                                        }
                                        lVar = lVar2;
                                    } else {
                                        if (objW3 == e.f1320n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVar2.a();
                                        this.b = objW3;
                                        this.f1295c = null;
                                        qVar = lVar2 != null ? new C0.q(lVar2, objW3, iVar) : null;
                                        bool = Boolean.TRUE;
                                        i2 = c0045e.f1269d;
                                    }
                                }
                            } else {
                                kVar.a();
                                this.b = objW2;
                                this.f1295c = null;
                                qVar = lVar != null ? new C0.q(lVar, objW2, iVar) : null;
                                bool = Boolean.TRUE;
                                i2 = c0045e.f1269d;
                            }
                            c0045e.v(bool, i2, qVar);
                            break;
                        }
                        a(kVar, i4);
                        return c0045e.p();
                    } catch (Throwable th) {
                        th = th;
                        c0045e.u();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0045e = c0045eB;
                }
            }
        }
    }
}
