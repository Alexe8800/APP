package x0;

import C0.AbstractC0000a;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0041a extends T implements g0.d, r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.i f1233d;

    public AbstractC0041a(g0.i iVar, boolean z2) {
        super(z2);
        B((K) iVar.h(C0057q.f1257c));
        this.f1233d = iVar.d(this);
    }

    @Override // x0.T
    public final void A(C0.D d2) {
        AbstractC0059t.c(this.f1233d, d2);
    }

    @Override // x0.T
    public final void F(Object obj) {
        if (!(obj instanceof C0051k)) {
            L(obj);
        } else {
            C0051k c0051k = (C0051k) obj;
            K(c0051k.f1249a, C0051k.b.get(c0051k) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(int i2, AbstractC0041a abstractC0041a, o0.p pVar) {
        int iA = p019r.d.a(i2);
        p008e0.g gVar = p008e0.g.f676a;
        if (iA == 0) {
            try {
                AbstractC0000a.h(p000a.a.m(((i0.b) pVar).b(abstractC0041a, this)), gVar, null);
                return;
            } catch (Throwable th) {
                c(E0.a.j(th));
                throw th;
            }
        }
        if (iA != 1) {
            if (iA == 2) {
                p000a.a.m(((i0.b) pVar).b(abstractC0041a, this)).c(gVar);
                return;
            }
            if (iA != 3) {
                throw new C0.D();
            }
            try {
                g0.i iVar = this.f1233d;
                Object objL = AbstractC0000a.l(iVar, null);
                try {
                    p0.n.a(2, pVar);
                    Object objD = pVar.d(abstractC0041a, this);
                    AbstractC0000a.g(iVar, objL);
                    if (objD != h0.a.b) {
                        c(objD);
                    }
                } catch (Throwable th2) {
                    AbstractC0000a.g(iVar, objL);
                    throw th2;
                }
            } catch (Throwable th3) {
                c(E0.a.j(th3));
            }
        }
    }

    @Override // g0.d
    public final void c(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thA = p008e0.d.a(obj);
        if (thA != null) {
            obj = new C0051k(thA, false);
        }
        Object objC = C(obj);
        if (objC == AbstractC0059t.f1260d) {
            return;
        }
        n(objC);
    }

    @Override // g0.d
    public final g0.i i() {
        return this.f1233d;
    }

    @Override // x0.r
    public final g0.i k() {
        return this.f1233d;
    }

    @Override // x0.T
    public final String r() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void L(Object obj) {
    }

    public void K(Throwable th, boolean z2) {
    }
}
