package C0;

import x0.AbstractC0041a;
import x0.C0051k;

/* JADX INFO: loaded from: classes.dex */
public class u extends AbstractC0041a implements i0.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0.f f111e;

    public u(g0.i iVar, i0.f fVar) {
        super(iVar, true);
        this.f111e = fVar;
    }

    @Override // i0.c
    public final i0.c g() {
        i0.f fVar = this.f111e;
        if (fVar instanceof i0.c) {
            return fVar;
        }
        return null;
    }

    @Override // x0.T
    public final void m(Object obj) {
        g0.d dVarM = p000a.a.m(this.f111e);
        if (obj instanceof C0051k) {
            obj = E0.a.j(((C0051k) obj).f1249a);
        }
        AbstractC0000a.h(dVarM, obj, null);
    }

    @Override // x0.T
    public final void n(Object obj) {
        i0.f fVar = this.f111e;
        if (obj instanceof C0051k) {
            obj = E0.a.j(((C0051k) obj).f1249a);
        }
        fVar.c(obj);
    }
}
