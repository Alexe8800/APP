package x0;

import C0.AbstractC0000a;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: x0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0063x extends D0.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1269d;

    public AbstractC0063x(int i2) {
        super(0L, D0.k.f159g);
        this.f1269d = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract g0.d d();

    public Throwable e(Object obj) {
        C0051k c0051k = obj instanceof C0051k ? (C0051k) obj : null;
        if (c0051k != null) {
            return c0051k.f1249a;
        }
        return null;
    }

    public final void h(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            p000a.a.c(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        p0.h.b(th);
        AbstractC0059t.c(d().i(), new C0058s("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        Object objJ = p008e0.g.f676a;
        D0.i iVar = this.f151c;
        try {
            g0.d dVarD = d();
            p0.h.c(dVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0.h hVar = (C0.h) dVarD;
            i0.b bVar = hVar.f86f;
            Object obj = hVar.f88h;
            g0.i iVar2 = bVar.f729c;
            p0.h.b(iVar2);
            Object objL = AbstractC0000a.l(iVar2, obj);
            if (objL != AbstractC0000a.f79f) {
                AbstractC0059t.i(bVar, iVar2);
            }
            try {
                g0.i iVar3 = bVar.f729c;
                p0.h.b(iVar3);
                Object objJ2 = j();
                Throwable thE = e(objJ2);
                K k2 = (thE == null && AbstractC0059t.e(this.f1269d)) ? (K) iVar3.h(C0057q.f1257c) : null;
                if (k2 != null && !k2.b()) {
                    CancellationException cancellationExceptionV = ((T) k2).v();
                    b(objJ2, cancellationExceptionV);
                    bVar.c(E0.a.j(cancellationExceptionV));
                } else if (thE != null) {
                    bVar.c(E0.a.j(thE));
                } else {
                    bVar.c(f(objJ2));
                }
                AbstractC0000a.g(iVar2, objL);
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objJ = E0.a.j(th);
                }
                h(null, p008e0.d.a(objJ));
            } catch (Throwable th2) {
                AbstractC0000a.g(iVar2, objL);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objJ = E0.a.j(th4);
            }
            h(th3, p008e0.d.a(objJ));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
