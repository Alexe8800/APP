package p026z;

import A0.c;
import B.i;
import g0.d;
import i0.f;
import o0.p;
import p008e0.g;
import x0.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f1293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f1294h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, i iVar, d dVar) {
        super(dVar);
        this.f1293g = cVar;
        this.f1294h = iVar;
    }

    @Override // i0.b
    public final d b(Object obj, d dVar) {
        return new a(this.f1293g, this.f1294h, dVar);
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        return ((a) b((r) obj, (d) obj2)).e(g.f676a);
    }

    @Override // i0.b
    public final Object e(Object obj) throws Throwable {
        h0.a aVar = h0.a.b;
        int i2 = this.f1292f;
        if (i2 == 0) {
            E0.a.x(obj);
            p019r.f fVar = new p019r.f(this.f1294h);
            this.f1292f = 1;
            if (this.f1293g.a(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            E0.a.x(obj);
        }
        return g.f676a;
    }
}
