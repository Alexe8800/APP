package z0;

import C0.AbstractC0000a;
import C0.AbstractC0003d;
import C0.D;
import C0.v;
import C0.x;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.C0045e;
import x0.InterfaceC0044d;
import x0.d0;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1297d = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1298e = AtomicLongFieldUpdater.newUpdater(c.class, "receivers");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1299f = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1300g = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1301h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1302i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1303j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1304k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1305l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    public final int b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0.l f1306c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public c(int i2, o0.l lVar) {
        this.b = i2;
        this.f1306c = lVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        k kVar = e.f1308a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f1299f.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment = kVar2;
        this.receiveSegment = kVar2;
        if (r()) {
            kVar2 = e.f1308a;
            p0.h.c(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = kVar2;
        this._closeCause = e.f1324s;
    }

    public static final k b(c cVar, long j2, k kVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        cVar.getClass();
        k kVar2 = e.f1308a;
        d dVar = d.f1307j;
        loop0: while (true) {
            objB = AbstractC0000a.b(j2, kVar);
            if (!AbstractC0000a.e(objB)) {
                v vVarC = AbstractC0000a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1301h;
                    v vVar = (v) atomicReferenceFieldUpdater.get(cVar);
                    if (vVar.f113c >= vVarC.f113c) {
                        break loop0;
                    }
                    if (!vVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVarC)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == vVar);
                    if (vVarC.e()) {
                        vVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = AbstractC0000a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1298e;
        if (zE) {
            cVar.p();
            if (kVar.f113c * ((long) e.b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
            kVar.a();
            return null;
        }
        k kVar3 = (k) AbstractC0000a.c(objB);
        long j5 = kVar3.f113c;
        if (j5 <= j2) {
            return kVar3;
        }
        long j6 = ((long) e.b) * j5;
        do {
            atomicLongFieldUpdater = f1297d;
            j3 = atomicLongFieldUpdater.get(cVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
        if (j5 * ((long) e.b) >= atomicLongFieldUpdater2.get(cVar)) {
            return null;
        }
        kVar3.a();
        return null;
    }

    public static final int c(c cVar, k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        cVar.getClass();
        kVar.m(i2, obj);
        if (z2) {
            return cVar.x(kVar, i2, obj, j2, obj2, z2);
        }
        Object objK = kVar.k(i2);
        if (objK == null) {
            if (cVar.d(j2)) {
                if (kVar.j(i2, null, e.f1310d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof d0) {
            kVar.m(i2, null);
            if (cVar.u(objK, obj)) {
                kVar.n(i2, e.f1315i);
                return 0;
            }
            x xVar = e.f1317k;
            if (kVar.f1330f.getAndSet((i2 * 2) + 1, xVar) != xVar) {
                kVar.l(i2, true);
            }
            return 5;
        }
        return cVar.x(kVar, i2, obj, j2, obj2, z2);
    }

    public static void n(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1300g;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean v(Object obj) {
        if (obj instanceof InterfaceC0044d) {
            p0.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((InterfaceC0044d) obj, p008e0.g.f676a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    @Override // z0.r
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        e(cancellationException, true);
    }

    public final boolean d(long j2) {
        return j2 < f1299f.get(this) || j2 < f1298e.get(this) + ((long) this.b);
    }

    public final boolean e(Throwable th, boolean z2) {
        boolean z3;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1297d;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                k kVar = e.f1308a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 1) << 60) + (j6 & 1152921504606846975L)));
        }
        x xVar = e.f1324s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1304k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        p();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1305l;
                obj = atomicReferenceFieldUpdater2.get(this);
                x xVar2 = obj == null ? e.f1322q : e.f1323r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, xVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                p0.n.a(1, obj);
                ((o0.l) obj).h(k());
            }
        }
        return z3;
    }

    public final k f(long j2) {
        Object objF;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f1303j.get(this);
        k kVar = (k) f1301h.get(this);
        if (kVar.f113c > ((k) obj).f113c) {
            obj = kVar;
        }
        k kVar2 = (k) f1302i.get(this);
        if (kVar2.f113c > ((k) obj).f113c) {
            obj = kVar2;
        }
        AbstractC0003d abstractC0003d = (AbstractC0003d) obj;
        loop0: while (true) {
            abstractC0003d.getClass();
            Object obj2 = AbstractC0003d.f82a.get(abstractC0003d);
            x xVar = AbstractC0000a.b;
            objF = null;
            if (obj2 == xVar) {
                break;
            }
            AbstractC0003d abstractC0003d2 = (AbstractC0003d) obj2;
            if (abstractC0003d2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC0003d.f82a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0003d, null, xVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC0003d) == null);
            } else {
                abstractC0003d = abstractC0003d2;
            }
        }
        k kVar3 = (k) abstractC0003d;
        if (q()) {
            k kVar4 = kVar3;
            loop2: while (true) {
                int i2 = e.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (kVar4.f113c * ((long) e.b)) + ((long) i2);
                        if (j3 >= f1298e.get(this)) {
                            while (true) {
                                Object objK = kVar4.k(i2);
                                if (objK != null && objK != e.f1311e) {
                                    if (objK != e.f1310d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (kVar4.j(i2, objK, e.f1318l)) {
                                    kVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        kVar4 = (k) ((AbstractC0003d) AbstractC0003d.b.get(kVar4));
                        if (kVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                g(j3);
            }
        }
        loop5: for (k kVar5 = kVar3; kVar5 != null; kVar5 = (k) ((AbstractC0003d) AbstractC0003d.b.get(kVar5))) {
            for (int i3 = e.b - 1; -1 < i3; i3--) {
                if ((kVar5.f113c * ((long) e.b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = kVar5.k(i3);
                    if (objK2 != null && objK2 != e.f1311e) {
                        if (!(objK2 instanceof t)) {
                            if (!(objK2 instanceof d0)) {
                                break;
                            }
                            if (kVar5.j(i3, objK2, e.f1318l)) {
                                objF = AbstractC0000a.f(objF, objK2);
                                kVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (kVar5.j(i3, objK2, e.f1318l)) {
                                objF = AbstractC0000a.f(objF, ((t) objK2).f1336a);
                                kVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (kVar5.j(i3, objK2, e.f1318l)) {
                            kVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (objF instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objF;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    t((d0) arrayList.get(size), true);
                }
            } else {
                t((d0) objF, true);
            }
        }
        return kVar3;
    }

    public final void g(long j2) {
        D dA;
        k kVar = (k) f1302i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1298e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.b) + j3, f1299f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = e.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (kVar.f113c != j5) {
                    k kVarI = i(j5, kVar);
                    if (kVarI == null) {
                        continue;
                    } else {
                        kVar = kVarI;
                    }
                }
                Object objW = w(kVar, i2, j3, null);
                if (objW != e.f1321o) {
                    kVar.a();
                    o0.l lVar = this.f1306c;
                    if (lVar != null && (dA = AbstractC0000a.a(lVar, objW, null)) != null) {
                        throw dA;
                    }
                } else if (j3 < m()) {
                    kVar.a();
                }
            }
        }
    }

    public final void h() {
        Object objB;
        if (r()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1303j;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f1299f.getAndIncrement(this);
            long j2 = andIncrement / ((long) e.b);
            if (m() <= andIncrement) {
                if (kVar.f113c < j2 && kVar.b() != null) {
                    s(j2, kVar);
                }
                n(this);
                return;
            }
            if (kVar.f113c != j2) {
                d dVar = d.f1307j;
                while (true) {
                    objB = AbstractC0000a.b(j2, kVar);
                    if (!AbstractC0000a.e(objB)) {
                        v vVarC = AbstractC0000a.c(objB);
                        while (true) {
                            v vVar = (v) atomicReferenceFieldUpdater.get(this);
                            if (vVar.f113c >= vVarC.f113c) {
                                break;
                            }
                            if (!vVarC.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarC)) {
                                    if (!vVar.e()) {
                                        break;
                                    }
                                    vVar.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == vVar);
                            if (vVarC.e()) {
                                vVarC.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                k kVar2 = null;
                if (AbstractC0000a.e(objB)) {
                    p();
                    s(j2, kVar);
                    n(this);
                } else {
                    k kVar3 = (k) AbstractC0000a.c(objB);
                    long j3 = kVar3.f113c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) e.b);
                        if (f1299f.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f1300g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            n(this);
                        }
                    } else {
                        kVar2 = kVar3;
                    }
                }
                if (kVar2 == null) {
                    continue;
                } else {
                    kVar = kVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) e.b));
            Object objK = kVar.k(i2);
            boolean z2 = objK instanceof d0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f1298e;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !kVar.j(i2, objK, e.f1313g)) {
                while (true) {
                    Object objK2 = kVar.k(i2);
                    if (objK2 instanceof d0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (kVar.j(i2, objK2, new t((d0) objK2))) {
                                n(this);
                                return;
                            }
                        } else if (kVar.j(i2, objK2, e.f1313g)) {
                            if (!v(objK2)) {
                                kVar.n(i2, e.f1316j);
                                kVar.h();
                                break;
                            } else {
                                kVar.n(i2, e.f1310d);
                                n(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == e.f1316j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (kVar.j(i2, objK2, e.f1311e)) {
                                n(this);
                                return;
                            }
                        } else if (objK2 == e.f1310d || objK2 == e.f1314h || objK2 == e.f1315i || objK2 == e.f1317k || objK2 == e.f1318l) {
                            n(this);
                            return;
                        } else if (objK2 != e.f1312f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                n(this);
            } else if (v(objK)) {
                kVar.n(i2, e.f1310d);
                n(this);
                return;
            } else {
                kVar.n(i2, e.f1316j);
                kVar.h();
                n(this);
            }
        }
    }

    public final k i(long j2, k kVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        k kVar2 = e.f1308a;
        d dVar = d.f1307j;
        loop0: while (true) {
            objB = AbstractC0000a.b(j2, kVar);
            if (!AbstractC0000a.e(objB)) {
                v vVarC = AbstractC0000a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1302i;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f113c >= vVarC.f113c) {
                        break loop0;
                    }
                    if (!vVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarC)) {
                            if (!vVar.e()) {
                                break loop0;
                            }
                            vVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (vVarC.e()) {
                        vVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0000a.e(objB)) {
            p();
            if (kVar.f113c * ((long) e.b) >= m()) {
                return null;
            }
            kVar.a();
            return null;
        }
        k kVar3 = (k) AbstractC0000a.c(objB);
        boolean zR = r();
        long j4 = kVar3.f113c;
        if (!zR && j2 <= f1299f.get(this) / ((long) e.b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f1303j;
                v vVar2 = (v) atomicReferenceFieldUpdater2.get(this);
                if (vVar2.f113c >= j4 || !kVar3.i()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, kVar3)) {
                        if (!vVar2.e()) {
                            break loop3;
                        }
                        vVar2.d();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == vVar2);
                if (kVar3.e()) {
                    kVar3.d();
                }
            }
        }
        if (j4 <= j2) {
            return kVar3;
        }
        long j5 = ((long) e.b) * j4;
        do {
            atomicLongFieldUpdater = f1298e;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * ((long) e.b) >= m()) {
            return null;
        }
        kVar3.a();
        return null;
    }

    @Override // z0.s
    public Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        k kVar;
        k kVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1297d;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z2 = o(j2, false) ? false : !d(j2 & 1152921504606846975L);
        i iVar = j.f1328a;
        if (z2) {
            return iVar;
        }
        U.k kVar3 = e.f1316j;
        k kVar4 = (k) f1301h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zO = o(andIncrement, false);
            int i2 = e.b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (kVar4.f113c != j5) {
                k kVarB = b(this, j5, kVar4);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zO) {
                    return new h(l());
                }
            } else {
                kVar = kVar4;
            }
            k kVar5 = kVar;
            int iC = c(this, kVar, i3, obj, j3, kVar3, zO);
            p008e0.g gVar = p008e0.g.f676a;
            if (iC == 0) {
                kVar5.a();
            } else if (iC != 1) {
                if (iC == 2) {
                    if (zO) {
                        kVar5.h();
                        return new h(l());
                    }
                    d0 d0Var = kVar3 instanceof d0 ? (d0) kVar3 : null;
                    if (d0Var != null) {
                        kVar2 = kVar5;
                        d0Var.a(kVar2, i3 + i2);
                    } else {
                        kVar2 = kVar5;
                    }
                    kVar2.h();
                    return iVar;
                }
                if (iC == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iC == 4) {
                    if (j3 < f1298e.get(this)) {
                        kVar5.a();
                    }
                    return new h(l());
                }
                if (iC == 5) {
                    kVar5.a();
                }
                kVar4 = kVar5;
            }
            return gVar;
        }
    }

    public final Throwable k() {
        return (Throwable) f1304k.get(this);
    }

    public final Throwable l() {
        Throwable thK = k();
        return thK == null ? new m("Channel was closed") : thK;
    }

    public final long m() {
        return f1297d.get(this) & 1152921504606846975L;
    }

    public final boolean o(long j2, boolean z2) throws IllegalAccessException, InvocationTargetException {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1298e;
        if (i2 == 2) {
            f(j2 & 1152921504606846975L);
            if (z2) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1302i;
                    k kVarI = (k) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (m() <= j3) {
                        break;
                    }
                    long j4 = e.b;
                    long j5 = j3 / j4;
                    if (kVarI.f113c != j5 && (kVarI = i(j5, kVarI)) == null) {
                        if (((k) atomicReferenceFieldUpdater.get(this)).f113c < j5) {
                            break;
                        }
                    } else {
                        kVarI.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = kVarI.k(i3);
                            if (objK != null && objK != e.f1311e) {
                                if (objK != e.f1310d) {
                                    if (objK != e.f1316j && objK != e.f1318l && objK != e.f1315i && objK != e.f1314h) {
                                        if (objK != e.f1313g) {
                                            if (objK == e.f1312f || j3 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (kVarI.j(i3, objK, e.f1314h)) {
                                h();
                                break;
                            }
                        }
                        f1298e.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            k kVarF = f(j2 & 1152921504606846975L);
            D dA = null;
            Object objF = null;
            loop0: do {
                for (int i4 = e.b - 1; -1 < i4; i4--) {
                    long j6 = (kVarF.f113c * ((long) e.b)) + ((long) i4);
                    while (true) {
                        Object objK2 = kVarF.k(i4);
                        if (objK2 == e.f1315i) {
                            break loop0;
                        }
                        x xVar = e.f1310d;
                        AtomicReferenceArray atomicReferenceArray = kVarF.f1330f;
                        o0.l lVar = this.f1306c;
                        if (objK2 != xVar) {
                            if (objK2 != e.f1311e && objK2 != null) {
                                if (!(objK2 instanceof d0) && !(objK2 instanceof t)) {
                                    x xVar2 = e.f1313g;
                                    if (objK2 == xVar2 || objK2 == e.f1312f) {
                                        break loop0;
                                    }
                                    if (objK2 != xVar2) {
                                        break;
                                    }
                                } else {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    d0 d0Var = objK2 instanceof t ? ((t) objK2).f1336a : (d0) objK2;
                                    if (kVarF.j(i4, objK2, e.f1318l)) {
                                        if (lVar != null) {
                                            dA = AbstractC0000a.a(lVar, atomicReferenceArray.get(i4 * 2), dA);
                                        }
                                        objF = AbstractC0000a.f(objF, d0Var);
                                        kVarF.m(i4, null);
                                        kVarF.h();
                                        break;
                                    }
                                }
                            } else if (kVarF.j(i4, objK2, e.f1318l)) {
                                kVarF.h();
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (kVarF.j(i4, objK2, e.f1318l)) {
                                if (lVar != null) {
                                    dA = AbstractC0000a.a(lVar, atomicReferenceArray.get(i4 * 2), dA);
                                }
                                kVarF.m(i4, null);
                                kVarF.h();
                                break;
                            }
                        }
                    }
                }
                kVarF = (k) ((AbstractC0003d) AbstractC0003d.b.get(kVarF));
            } while (kVarF != null);
            if (objF != null) {
                if (objF instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objF;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        t((d0) arrayList.get(size), false);
                    }
                } else {
                    t((d0) objF, false);
                }
            }
            if (dA != null) {
                throw dA;
            }
        }
        return true;
    }

    public final boolean p() {
        return o(f1297d.get(this), false);
    }

    public boolean q() {
        return false;
    }

    public final boolean r() {
        long j2 = f1299f.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void s(long j2, k kVar) {
        k kVar2;
        k kVar3;
        while (kVar.f113c < j2 && (kVar3 = (k) kVar.b()) != null) {
            kVar = kVar3;
        }
        while (true) {
            if (!kVar.c() || (kVar2 = (k) kVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1303j;
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.f113c >= kVar.f113c) {
                        return;
                    }
                    if (!kVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, vVar, kVar)) {
                            if (vVar.e()) {
                                vVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == vVar);
                    if (kVar.e()) {
                        kVar.d();
                    }
                }
            } else {
                kVar = kVar2;
            }
        }
    }

    public final void t(d0 d0Var, boolean z2) {
        Throwable thL;
        if (d0Var instanceof InterfaceC0044d) {
            g0.d dVar = (g0.d) d0Var;
            if (z2) {
                thL = k();
                if (thL == null) {
                    thL = new l("Channel was closed");
                }
            } else {
                thL = l();
            }
            dVar.c(E0.a.j(thL));
            return;
        }
        if (!(d0Var instanceof a)) {
            throw new IllegalStateException(("Unexpected waiter: " + d0Var).toString());
        }
        a aVar = (a) d0Var;
        C0045e c0045e = aVar.f1295c;
        p0.h.b(c0045e);
        aVar.f1295c = null;
        aVar.b = e.f1318l;
        Throwable thK = aVar.f1296d.k();
        if (thK == null) {
            c0045e.c(Boolean.FALSE);
        } else {
            c0045e.c(E0.a.j(thK));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f1297d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.b + ',');
        sb.append("data=[");
        List listC = f0.f.C(f1302i.get(this), f1301h.get(this), f1303j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((k) obj) != e.f1308a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((k) next).f113c;
            do {
                Object next2 = it.next();
                long j3 = ((k) next2).f113c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        k kVar = (k) next;
        long j4 = f1298e.get(this);
        long jM = m();
        loop2: do {
            int i3 = e.b;
            for (int i4 = 0; i4 < i3; i4++) {
                long j5 = (kVar.f113c * ((long) e.b)) + ((long) i4);
                if (j5 >= jM && j5 >= j4) {
                    break loop2;
                }
                Object objK = kVar.k(i4);
                Object obj2 = kVar.f1330f.get(i4 * 2);
                if (objK instanceof InterfaceC0044d) {
                    string = (j5 >= j4 || j5 < jM) ? (j5 >= jM || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof t) {
                    string = "EB(" + objK + ')';
                } else if (p0.h.a(objK, e.f1312f) ? true : p0.h.a(objK, e.f1313g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? true : objK.equals(e.f1311e) ? true : p0.h.a(objK, e.f1315i) ? true : p0.h.a(objK, e.f1314h) ? true : p0.h.a(objK, e.f1317k) ? true : p0.h.a(objK, e.f1316j) ? true : p0.h.a(objK, e.f1318l))) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            kVar = (k) kVar.b();
        } while (kVar != null);
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(w0.g.A(sb)) == ',') {
            p0.h.d(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u(Object obj, Object obj2) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof InterfaceC0044d)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            p0.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0044d interfaceC0044d = (InterfaceC0044d) obj;
            o0.l lVar = this.f1306c;
            return e.a(interfaceC0044d, obj2, lVar != null ? new C0.q(lVar, obj2, ((C0045e) interfaceC0044d).f1242f) : null);
        }
        p0.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C0045e c0045e = aVar.f1295c;
        p0.h.b(c0045e);
        aVar.f1295c = null;
        aVar.b = obj2;
        Boolean bool = Boolean.TRUE;
        o0.l lVar2 = aVar.f1296d.f1306c;
        return e.a(c0045e, bool, lVar2 != null ? new C0.q(lVar2, obj2, c0045e.f1242f) : null);
    }

    public final Object w(k kVar, int i2, long j2, a aVar) {
        Object objK = kVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = kVar.f1330f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1297d;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (aVar == null) {
                    return e.f1320n;
                }
                if (kVar.j(i2, objK, aVar)) {
                    h();
                    return e.f1319m;
                }
            }
        } else if (objK == e.f1310d && kVar.j(i2, objK, e.f1315i)) {
            h();
            Object obj = atomicReferenceArray.get(i2 * 2);
            kVar.m(i2, null);
            return obj;
        }
        while (true) {
            Object objK2 = kVar.k(i2);
            if (objK2 == null || objK2 == e.f1311e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(i2, objK2, e.f1314h)) {
                        h();
                        return e.f1321o;
                    }
                } else {
                    if (aVar == null) {
                        return e.f1320n;
                    }
                    if (kVar.j(i2, objK2, aVar)) {
                        h();
                        return e.f1319m;
                    }
                }
            } else if (objK2 != e.f1310d) {
                x xVar = e.f1316j;
                if (objK2 == xVar) {
                    return e.f1321o;
                }
                if (objK2 == e.f1314h) {
                    return e.f1321o;
                }
                if (objK2 == e.f1318l) {
                    h();
                    return e.f1321o;
                }
                if (objK2 != e.f1313g && kVar.j(i2, objK2, e.f1312f)) {
                    boolean z2 = objK2 instanceof t;
                    if (z2) {
                        objK2 = ((t) objK2).f1336a;
                    }
                    if (v(objK2)) {
                        kVar.n(i2, e.f1315i);
                        h();
                        Object obj2 = atomicReferenceArray.get(i2 * 2);
                        kVar.m(i2, null);
                        return obj2;
                    }
                    kVar.n(i2, xVar);
                    kVar.h();
                    if (z2) {
                        h();
                    }
                    return e.f1321o;
                }
            } else if (kVar.j(i2, objK2, e.f1315i)) {
                h();
                Object obj3 = atomicReferenceArray.get(i2 * 2);
                kVar.m(i2, null);
                return obj3;
            }
        }
    }

    public final int x(k kVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        while (true) {
            Object objK = kVar.k(i2);
            if (objK == null) {
                if (!d(j2) || z2) {
                    if (z2) {
                        if (kVar.j(i2, null, e.f1316j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(i2, null, e.f1310d)) {
                    return 1;
                }
            } else {
                if (objK != e.f1311e) {
                    x xVar = e.f1317k;
                    if (objK == xVar) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f1314h) {
                        kVar.m(i2, null);
                        return 5;
                    }
                    if (objK == e.f1318l) {
                        kVar.m(i2, null);
                        p();
                        return 4;
                    }
                    kVar.m(i2, null);
                    if (objK instanceof t) {
                        objK = ((t) objK).f1336a;
                    }
                    if (u(objK, obj)) {
                        kVar.n(i2, e.f1315i);
                        return 0;
                    }
                    if (kVar.f1330f.getAndSet((i2 * 2) + 1, xVar) == xVar) {
                        return 5;
                    }
                    kVar.l(i2, true);
                    return 5;
                }
                if (kVar.j(i2, objK, e.f1310d)) {
                    return 1;
                }
            }
        }
    }
}
