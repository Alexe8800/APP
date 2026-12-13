package x0;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class T implements K, X {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_state");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1232c = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public T(boolean z2) {
        this._state = z2 ? AbstractC0059t.f1265i : AbstractC0059t.f1264h;
    }

    public static C0049i D(C0.l lVar) {
        while (lVar.m()) {
            C0.l lVarI = lVar.i();
            if (lVarI == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.l.f96c;
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (C0.l) obj;
                    if (!lVar.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarI;
            }
        }
        while (true) {
            lVar = lVar.l();
            if (!lVar.m()) {
                if (lVar instanceof C0049i) {
                    return (C0049i) lVar;
                }
                if (lVar instanceof U) {
                    return null;
                }
            }
        }
    }

    public static String I(Object obj) {
        if (!(obj instanceof Q)) {
            if (obj instanceof H) {
                return ((H) obj).b() ? "Active" : "New";
            }
            return obj instanceof C0051k ? "Cancelled" : "Completed";
        }
        Q q2 = (Q) obj;
        if (q2.e()) {
            return "Cancelling";
        }
        return q2.f() ? "Completing" : "Active";
    }

    public final void B(K k2) {
        byte b2;
        V v2 = V.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1232c;
        if (k2 == null) {
            atomicReferenceFieldUpdater.set(this, v2);
            return;
        }
        T t2 = (T) k2;
        do {
            Object objY = t2.y();
            boolean z2 = objY instanceof A;
            b2 = 0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            if (z2) {
                if (!((A) objY).b) {
                    A a2 = AbstractC0059t.f1265i;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(t2, objY, a2)) {
                            t2.getClass();
                            b2 = 1;
                        } else if (atomicReferenceFieldUpdater2.get(t2) != objY) {
                            b2 = -1;
                        }
                    }
                }
            } else if (objY instanceof G) {
                U u2 = ((G) objY).b;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(t2, objY, u2)) {
                        t2.getClass();
                        b2 = 1;
                    } else if (atomicReferenceFieldUpdater2.get(t2) != objY) {
                        b2 = -1;
                    }
                }
            }
            if (b2 == 0) {
                break;
            }
        } while (b2 != 1);
        InterfaceC0048h interfaceC0048h = (InterfaceC0048h) AbstractC0059t.d(t2, true, new C0049i(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0048h);
        if (y() instanceof H) {
            return;
        }
        interfaceC0048h.e();
        atomicReferenceFieldUpdater.set(this, v2);
    }

    public final Object C(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objJ;
        do {
            objJ = J(y(), obj);
            if (objJ == AbstractC0059t.f1259c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0051k c0051k = obj instanceof C0051k ? (C0051k) obj : null;
                throw new IllegalStateException(str, c0051k != null ? c0051k.f1249a : null);
            }
        } while (objJ == AbstractC0059t.f1261e);
        return objJ;
    }

    public final void E(U u2, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objK = u2.k();
        p0.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0.D d2 = null;
        for (C0.l lVarL = (C0.l) objK; !lVarL.equals(u2); lVarL = lVarL.l()) {
            if (lVarL instanceof M) {
                O o2 = (O) lVarL;
                try {
                    o2.o(th);
                } catch (Throwable th2) {
                    if (d2 != null) {
                        p000a.a.c(d2, th2);
                    } else {
                        d2 = new C0.D("Exception in completion handler " + o2 + " for " + this, th2);
                    }
                }
            }
        }
        if (d2 != null) {
            A(d2);
        }
        q(th);
    }

    public final void H(O o2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        U u2 = new U();
        o2.getClass();
        C0.l.f96c.lazySet(u2, o2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0.l.b;
        atomicReferenceFieldUpdater2.lazySet(u2, o2);
        loop0: while (o2.k() == o2) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(o2, o2, u2)) {
                    u2.j(o2);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(o2) == o2);
        }
        C0.l lVarL = o2.l();
        do {
            atomicReferenceFieldUpdater = b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, o2, lVarL)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == o2);
    }

    public final Object J(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof H)) {
            return AbstractC0059t.f1259c;
        }
        if (((obj instanceof A) || (obj instanceof O)) && !(obj instanceof C0049i) && !(obj2 instanceof C0051k)) {
            H h2 = (H) obj;
            Object i2 = obj2 instanceof H ? new I((H) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = b;
                if (atomicReferenceFieldUpdater.compareAndSet(this, h2, i2)) {
                    F(obj2);
                    s(h2, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == h2);
            return AbstractC0059t.f1261e;
        }
        H h3 = (H) obj;
        U uX = x(h3);
        if (uX == null) {
            return AbstractC0059t.f1261e;
        }
        C0049i c0049iD = null;
        Q q2 = h3 instanceof Q ? (Q) h3 : null;
        if (q2 == null) {
            q2 = new Q(uX, null);
        }
        synchronized (q2) {
            if (q2.f()) {
                return AbstractC0059t.f1259c;
            }
            Q.f1226c.set(q2, 1);
            if (q2 != h3) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, h3, q2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != h3) {
                        return AbstractC0059t.f1261e;
                    }
                }
            }
            boolean zE = q2.e();
            C0051k c0051k = obj2 instanceof C0051k ? (C0051k) obj2 : null;
            if (c0051k != null) {
                q2.a(c0051k.f1249a);
            }
            Throwable thD = q2.d();
            if (zE) {
                thD = null;
            }
            if (thD != null) {
                E(uX, thD);
            }
            C0049i c0049i = h3 instanceof C0049i ? (C0049i) h3 : null;
            if (c0049i == null) {
                U uC = h3.c();
                if (uC != null) {
                    c0049iD = D(uC);
                }
            } else {
                c0049iD = c0049i;
            }
            if (c0049iD != null) {
                while (AbstractC0059t.d(c0049iD.f1245f, false, new P(this, q2, c0049iD, obj2), 1) == V.b) {
                    c0049iD = D(c0049iD);
                    if (c0049iD == null) {
                    }
                }
                return AbstractC0059t.f1260d;
            }
            return u(q2, obj2);
        }
    }

    @Override // x0.K
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new L(r(), null, this);
        }
        p(cancellationException);
    }

    @Override // x0.K
    public boolean b() {
        Object objY = y();
        return (objY instanceof H) && ((H) objY).b();
    }

    @Override // g0.i
    public final g0.i d(g0.i iVar) {
        return p000a.a.p(this, iVar);
    }

    @Override // g0.i
    public final Object e(Object obj, o0.p pVar) {
        return pVar.d(obj, this);
    }

    @Override // g0.i
    public final g0.i f(g0.h hVar) {
        return p000a.a.o(this, hVar);
    }

    @Override // g0.g
    public final g0.h getKey() {
        return C0057q.f1257c;
    }

    @Override // g0.i
    public final g0.g h(g0.h hVar) {
        return p000a.a.f(this, hVar);
    }

    public final boolean l(H h2, U u2, O o2) {
        char c2;
        S s2 = new S(o2, this, h2);
        do {
            C0.l lVarI = u2.i();
            if (lVarI == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.l.f96c;
                Object obj = atomicReferenceFieldUpdater.get(u2);
                while (true) {
                    lVarI = (C0.l) obj;
                    if (!lVarI.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarI);
                }
            }
            C0.l.f96c.lazySet(o2, lVarI);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0.l.b;
            atomicReferenceFieldUpdater2.lazySet(o2, u2);
            s2.f1229c = u2;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lVarI, u2, s2)) {
                    if (s2.a(lVarI) != null) {
                        c2 = 2;
                        break;
                    }
                    c2 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(lVarI) != u2) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void n(Object obj) {
        m(obj);
    }

    public final boolean o(Object obj) {
        C0.x xVar;
        Object objJ = AbstractC0059t.f1259c;
        if (this instanceof N) {
            do {
                Object objY = y();
                if (!(objY instanceof H) || ((objY instanceof Q) && ((Q) objY).f())) {
                    objJ = AbstractC0059t.f1259c;
                    break;
                }
                objJ = J(objY, new C0051k(t(obj), false));
            } while (objJ == AbstractC0059t.f1261e);
            if (objJ == AbstractC0059t.f1260d) {
                return true;
            }
        }
        if (objJ == AbstractC0059t.f1259c) {
            Throwable thT = null;
            loop1: while (true) {
                Object objY2 = y();
                if (objY2 instanceof Q) {
                    synchronized (objY2) {
                        try {
                            Q q2 = (Q) objY2;
                            q2.getClass();
                            if (Q.f1228e.get(q2) == AbstractC0059t.f1263g) {
                                xVar = AbstractC0059t.f1262f;
                            } else {
                                boolean zE = ((Q) objY2).e();
                                if (thT == null) {
                                    thT = t(obj);
                                }
                                ((Q) objY2).a(thT);
                                Throwable thD = zE ? null : ((Q) objY2).d();
                                if (thD != null) {
                                    E(((Q) objY2).b, thD);
                                }
                                xVar = AbstractC0059t.f1259c;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objY2 instanceof H) {
                    if (thT == null) {
                        thT = t(obj);
                    }
                    H h2 = (H) objY2;
                    if (h2.b()) {
                        U uX = x(h2);
                        if (uX == null) {
                            continue;
                        } else {
                            Q q3 = new Q(uX, thT);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, h2, q3)) {
                                    E(uX, thT);
                                    xVar = AbstractC0059t.f1259c;
                                } else if (atomicReferenceFieldUpdater.get(this) != h2) {
                                }
                            }
                        }
                    } else {
                        Object objJ2 = J(objY2, new C0051k(thT, false));
                        if (objJ2 == AbstractC0059t.f1259c) {
                            throw new IllegalStateException(("Cannot happen in " + objY2).toString());
                        }
                        if (objJ2 != AbstractC0059t.f1261e) {
                            objJ = objJ2;
                            break;
                        }
                    }
                } else {
                    xVar = AbstractC0059t.f1262f;
                }
                objJ = xVar;
                break;
            }
        }
        if (objJ == AbstractC0059t.f1259c || objJ == AbstractC0059t.f1260d) {
            return true;
        }
        if (objJ == AbstractC0059t.f1262f) {
            return false;
        }
        m(objJ);
        return true;
    }

    public void p(CancellationException cancellationException) {
        o(cancellationException);
    }

    public final boolean q(Throwable th) {
        if (this instanceof C0.u) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0048h interfaceC0048h = (InterfaceC0048h) f1232c.get(this);
        if (interfaceC0048h == null || interfaceC0048h == V.b) {
            return z2;
        }
        return interfaceC0048h.g(th) || z2;
    }

    public String r() {
        return "Job was cancelled";
    }

    public final void s(H h2, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1232c;
        InterfaceC0048h interfaceC0048h = (InterfaceC0048h) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0048h != null) {
            interfaceC0048h.e();
            atomicReferenceFieldUpdater.set(this, V.b);
        }
        C0.D d2 = null;
        C0051k c0051k = obj instanceof C0051k ? (C0051k) obj : null;
        Throwable th = c0051k != null ? c0051k.f1249a : null;
        if (h2 instanceof O) {
            try {
                ((O) h2).o(th);
                return;
            } catch (Throwable th2) {
                A(new C0.D("Exception in completion handler " + h2 + " for " + this, th2));
                return;
            }
        }
        U uC = h2.c();
        if (uC != null) {
            Object objK = uC.k();
            p0.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (C0.l lVarL = (C0.l) objK; !lVarL.equals(uC); lVarL = lVarL.l()) {
                if (lVarL instanceof O) {
                    O o2 = (O) lVarL;
                    try {
                        o2.o(th);
                    } catch (Throwable th3) {
                        if (d2 != null) {
                            p000a.a.c(d2, th3);
                        } else {
                            d2 = new C0.D("Exception in completion handler " + o2 + " for " + this, th3);
                        }
                    }
                }
            }
            if (d2 != null) {
                A(d2);
            }
        }
    }

    public final Throwable t(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        T t2 = (T) ((X) obj);
        Object objY = t2.y();
        if (objY instanceof Q) {
            thD = ((Q) objY).d();
        } else if (objY instanceof C0051k) {
            thD = ((C0051k) objY).f1249a;
        } else {
            if (objY instanceof H) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objY).toString());
            }
            thD = null;
        }
        CancellationException l2 = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (l2 == null) {
            l2 = new L("Parent job is ".concat(I(objY)), thD, t2);
        }
        return l2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + I(y()) + '}');
        sb.append('@');
        sb.append(AbstractC0059t.a(this));
        return sb.toString();
    }

    public final Object u(Q q2, Object obj) throws IllegalAccessException, InvocationTargetException {
        Object obj2 = null;
        Throwable l2 = null;
        C0051k c0051k = obj instanceof C0051k ? (C0051k) obj : null;
        Throwable th = c0051k != null ? c0051k.f1249a : null;
        synchronized (q2) {
            q2.e();
            ArrayList<Throwable> arrayListG = q2.g(th);
            if (!arrayListG.isEmpty()) {
                for (Object obj3 : arrayListG) {
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        obj2 = obj3;
                        break;
                    }
                }
                l2 = (Throwable) obj2;
                if (l2 == null) {
                    l2 = (Throwable) arrayListG.get(0);
                }
            } else if (q2.e()) {
                l2 = new L(r(), null, this);
            }
            if (l2 != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != l2 && th2 != l2 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p000a.a.c(l2, th2);
                    }
                }
            }
        }
        if (l2 != null && l2 != th) {
            obj = new C0051k(l2, false);
        }
        if (l2 != null && (q(l2) || z(l2))) {
            p0.h.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0051k.b.compareAndSet((C0051k) obj, 0, 1);
        }
        F(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        Object i2 = obj instanceof H ? new I((H) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, q2, i2) && atomicReferenceFieldUpdater.get(this) == q2) {
        }
        s(q2, obj);
        return obj;
    }

    public final CancellationException v() {
        CancellationException cancellationException;
        Object objY = y();
        if (!(objY instanceof Q)) {
            if (objY instanceof H) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objY instanceof C0051k)) {
                return new L(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0051k) objY).f1249a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new L(r(), th, this) : cancellationException;
        }
        Throwable thD = ((Q) objY).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = r();
        }
        return new L(strConcat, thD, this);
    }

    public boolean w() {
        return true;
    }

    public final U x(H h2) {
        U uC = h2.c();
        if (uC != null) {
            return uC;
        }
        if (h2 instanceof A) {
            return new U();
        }
        if (h2 instanceof O) {
            H((O) h2);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + h2).toString());
    }

    public final Object y() {
        while (true) {
            Object obj = b.get(this);
            if (!(obj instanceof C0.r)) {
                return obj;
            }
            ((C0.r) obj).a(this);
        }
    }

    public boolean z(Throwable th) {
        return false;
    }

    public void G() {
    }

    public void A(C0.D d2) {
        throw d2;
    }

    public void F(Object obj) {
    }

    public void m(Object obj) {
    }
}
