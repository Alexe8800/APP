package x0;

import C0.AbstractC0000a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: x0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0059t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0.x f1259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0.x f1260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0.x f1261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0.x f1262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0.x f1263g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0.x f1258a = new C0.x(0, "RESUME_TOKEN");
    public static final C0.x b = new C0.x(0, "CLOSED_EMPTY");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final A f1264h = new A(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f1265i = new A(true);

    static {
        int i2 = 0;
        f1259c = new C0.x(i2, "COMPLETING_ALREADY");
        f1260d = new C0.x(i2, "COMPLETING_WAITING_CHILDREN");
        f1261e = new C0.x(i2, "COMPLETING_RETRY");
        f1262f = new C0.x(i2, "TOO_LATE_TO_CANCEL");
        f1263g = new C0.x(i2, "SEALED");
    }

    public static final String a(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0045e b(g0.d dVar) {
        C0045e c0045e;
        C0045e c0045e2;
        if (!(dVar instanceof C0.h)) {
            return new C0045e(dVar, 1);
        }
        C0.h hVar = (C0.h) dVar;
        hVar.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.h.f84i;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            C0.x xVar = AbstractC0000a.f77d;
            c0045e = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, xVar);
                c0045e2 = null;
                break;
            }
            if (obj instanceof C0045e) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, xVar)) {
                        c0045e2 = (C0045e) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar) == obj);
            } else if (obj != xVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0045e2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0045e.f1239h;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0045e2);
            if (!(obj2 instanceof C0050j) || ((C0050j) obj2).f1247c == null) {
                C0045e.f1238g.set(c0045e2, 536870911);
                atomicReferenceFieldUpdater2.set(c0045e2, C0042b.f1235a);
                c0045e = c0045e2;
            } else {
                c0045e2.n();
            }
            if (c0045e != null) {
                return c0045e;
            }
        }
        return new C0045e(dVar, 2);
    }

    public static final void c(g0.i iVar, Throwable th) {
        try {
            y0.b bVar = (y0.b) iVar.h(C0057q.b);
            if (bVar != null) {
                bVar.c(iVar, th);
            } else {
                AbstractC0000a.d(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p000a.a.c(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0000a.d(iVar, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00dc A[SYNTHETIC] */
    public static InterfaceC0065z d(K k2, boolean z2, O o2, int i2) {
        O j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thD;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 2) != 0;
        T t2 = (T) k2;
        t2.getClass();
        if (z2) {
            j2 = o2 instanceof M ? (M) o2 : null;
            if (j2 == null) {
                j2 = new J(o2);
            }
        } else {
            j2 = o2;
        }
        j2.f1221e = t2;
        while (true) {
            Object objY = t2.y();
            if (objY instanceof A) {
                A a2 = (A) objY;
                if (a2.b) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = T.b;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(t2, objY, j2)) {
                        if (atomicReferenceFieldUpdater2.get(t2) != objY) {
                        }
                    }
                    return j2;
                }
                U u2 = new U();
                H g2 = a2.b ? u2 : new G(u2);
                do {
                    atomicReferenceFieldUpdater = T.b;
                    if (atomicReferenceFieldUpdater.compareAndSet(t2, a2, g2)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(t2) == a2);
            } else {
                if (!(objY instanceof H)) {
                    if (z3) {
                        C0051k c0051k = objY instanceof C0051k ? (C0051k) objY : null;
                        o2.h(c0051k != null ? c0051k.f1249a : null);
                    }
                    return V.b;
                }
                U uC = ((H) objY).c();
                if (uC == null) {
                    p0.h.c(objY, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    t2.H((O) objY);
                } else {
                    InterfaceC0065z interfaceC0065z = V.b;
                    if (z2 && (objY instanceof Q)) {
                        synchronized (objY) {
                            try {
                                thD = ((Q) objY).d();
                                if (thD == null || ((o2 instanceof C0049i) && !((Q) objY).f())) {
                                    if (t2.l((H) objY, uC, j2)) {
                                        if (thD == null) {
                                            return j2;
                                        }
                                        interfaceC0065z = j2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thD != null) {
                            if (z3) {
                                o2.h(thD);
                            }
                            return interfaceC0065z;
                        }
                        if (t2.l((H) objY, uC, j2)) {
                            return j2;
                        }
                    } else {
                        thD = null;
                        if (thD != null) {
                            if (z3) {
                                o2.h(thD);
                            }
                            return interfaceC0065z;
                        }
                        if (t2.l((H) objY, uC, j2)) {
                            return j2;
                        }
                    }
                }
            }
        }
    }

    public static final boolean e(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static final g0.i f(r rVar, g0.i iVar) {
        g0.i iVarD;
        g0.i iVarK = rVar.k();
        Boolean bool = Boolean.FALSE;
        C0053m c0053m = C0053m.f1252e;
        boolean zBooleanValue = ((Boolean) iVarK.e(bool, c0053m)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar.e(bool, c0053m)).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            g0.j jVar = g0.j.b;
            g0.i iVar2 = (g0.i) iVarK.e(jVar, new C0053m(2, 2));
            Object objE = iVar;
            if (zBooleanValue2) {
                objE = iVar.e(jVar, C0053m.f1251d);
            }
            iVarD = iVar2.d((g0.i) objE);
        } else {
            iVarD = iVarK.d(iVar);
        }
        D0.d dVar = AbstractC0064y.f1270a;
        return (iVarD == dVar || iVarD.h(g0.e.b) != null) ? iVarD : iVarD.d(dVar);
    }

    public static final void g(C0045e c0045e, g0.d dVar, boolean z2) {
        Object obj = C0045e.f1239h.get(c0045e);
        Throwable thE = c0045e.e(obj);
        Object objJ = thE != null ? E0.a.j(thE) : c0045e.f(obj);
        if (!z2) {
            dVar.c(objJ);
            return;
        }
        p0.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0.h hVar = (C0.h) dVar;
        i0.b bVar = hVar.f86f;
        g0.i iVar = bVar.f729c;
        p0.h.b(iVar);
        Object objL = AbstractC0000a.l(iVar, hVar.f88h);
        if (objL != AbstractC0000a.f79f) {
            i(bVar, iVar);
        }
        try {
            bVar.c(objJ);
        } finally {
            AbstractC0000a.g(iVar, objL);
        }
    }

    public static final String h(g0.d dVar) {
        Object objJ;
        if (dVar instanceof C0.h) {
            return dVar.toString();
        }
        try {
            objJ = dVar + '@' + a(dVar);
        } catch (Throwable th) {
            objJ = E0.a.j(th);
        }
        if (p008e0.d.a(objJ) != null) {
            objJ = dVar.getClass().getName() + '@' + a(dVar);
        }
        return (String) objJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [i0.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i0.c] */
    /* JADX WARN: Type inference failed for: r1v2, types: [i0.c] */
    public static final void i(i0.b bVar, g0.i iVar) {
        if ((bVar instanceof i0.c) && iVar.h(c0.b) != null) {
            do {
                bVar = bVar.g();
            } while (bVar != 0);
        }
    }
}
