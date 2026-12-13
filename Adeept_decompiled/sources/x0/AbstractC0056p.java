package x0;

/* JADX INFO: renamed from: x0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0056p extends g0.a implements g0.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0055o f1256c = new C0055o(g0.e.b, C0054n.f1254c);

    public AbstractC0056p() {
        super(g0.e.b);
    }

    public abstract void c(g0.i iVar, Runnable runnable);

    /* JADX WARN: Type inference failed for: r4v2, types: [o0.l, p0.i] */
    @Override // g0.a, g0.i
    public final g0.i f(g0.h hVar) {
        p0.h.e(hVar, "key");
        boolean z2 = hVar instanceof C0055o;
        g0.j jVar = g0.j.b;
        if (z2) {
            C0055o c0055o = (C0055o) hVar;
            g0.h hVar2 = this.b;
            if ((hVar2 == c0055o || c0055o.f1255c == hVar2) && ((g0.g) c0055o.b.h(this)) != null) {
                return jVar;
            }
        } else if (g0.e.b == hVar) {
            return jVar;
        }
        return this;
    }

    public boolean g() {
        return !(this instanceof b0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [o0.l, p0.i] */
    @Override // g0.a, g0.i
    public final g0.g h(g0.h hVar) {
        p0.h.e(hVar, "key");
        if (!(hVar instanceof C0055o)) {
            if (g0.e.b == hVar) {
                return this;
            }
            return null;
        }
        C0055o c0055o = (C0055o) hVar;
        g0.h hVar2 = this.b;
        if (hVar2 != c0055o && c0055o.f1255c != hVar2) {
            return null;
        }
        g0.g gVar = (g0.g) c0055o.b.h(this);
        if (gVar instanceof g0.g) {
            return gVar;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0059t.a(this);
    }
}
