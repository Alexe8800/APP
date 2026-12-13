package x0;

/* JADX INFO: loaded from: classes.dex */
public final class P extends O {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f1222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q f1223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0049i f1224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1225i;

    public P(T t2, Q q2, C0049i c0049i, Object obj) {
        this.f1222f = t2;
        this.f1223g = q2;
        this.f1224h = c0049i;
        this.f1225i = obj;
    }

    @Override // o0.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return p008e0.g.f676a;
    }

    @Override // x0.O
    public final void o(Throwable th) {
        C0049i c0049i = this.f1224h;
        T t2 = this.f1222f;
        t2.getClass();
        C0049i c0049iD = T.D(c0049i);
        Q q2 = this.f1223g;
        Object obj = this.f1225i;
        if (c0049iD != null) {
            while (AbstractC0059t.d(c0049iD.f1245f, false, new P(t2, q2, c0049iD, obj), 1) == V.b) {
                c0049iD = T.D(c0049iD);
                if (c0049iD == null) {
                }
            }
            return;
        }
        t2.m(t2.u(q2, obj));
    }
}
