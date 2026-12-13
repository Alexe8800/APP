package z0;

import java.lang.reflect.InvocationTargetException;
import x0.d0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1331m;

    public n(int i2, int i3, o0.l lVar) {
        super(i2, lVar);
        this.f1331m = i3;
        if (i3 == 1) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + p0.l.a(c.class).b() + " instead").toString());
        }
        if (i2 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i2 + " was specified").toString());
    }

    @Override // z0.c, z0.s
    public final Object j(Object obj) throws IllegalAccessException, InvocationTargetException {
        k kVar;
        p008e0.g gVar = p008e0.g.f676a;
        if (this.f1331m == 3) {
            Object objJ = super.j(obj);
            return (!(objJ instanceof i) || (objJ instanceof h)) ? objJ : gVar;
        }
        U.k kVar2 = e.f1310d;
        k kVar3 = (k) c.f1301h.get(this);
        while (true) {
            long andIncrement = c.f1297d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zO = o(andIncrement, false);
            int i2 = e.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (kVar3.f113c != j4) {
                k kVarB = c.b(this, j4, kVar3);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zO) {
                    return new h(l());
                }
            } else {
                kVar = kVar3;
            }
            int iC = c.c(this, kVar, i3, obj, j2, kVar2, zO);
            if (iC == 0) {
                kVar.a();
                return gVar;
            }
            if (iC == 1) {
                return gVar;
            }
            if (iC == 2) {
                if (zO) {
                    kVar.h();
                    return new h(l());
                }
                d0 d0Var = kVar2 instanceof d0 ? (d0) kVar2 : null;
                if (d0Var != null) {
                    d0Var.a(kVar, i3 + i2);
                }
                g((kVar.f113c * j3) + ((long) i3));
                return gVar;
            }
            if (iC == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iC == 4) {
                if (j2 < c.f1298e.get(this)) {
                    kVar.a();
                }
                return new h(l());
            }
            if (iC == 5) {
                kVar.a();
            }
            kVar3 = kVar;
        }
    }

    @Override // z0.c
    public final boolean q() {
        return this.f1331m == 2;
    }
}
