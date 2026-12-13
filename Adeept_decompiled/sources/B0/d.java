package B0;

import i0.f;
import o0.p;
import p008e0.g;
import z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f65f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f66g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A0.b f67h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(A0.b bVar, g0.d dVar) {
        super(dVar);
        this.f67h = bVar;
    }

    @Override // i0.b
    public final g0.d b(Object obj, g0.d dVar) {
        d dVar2 = new d(this.f67h, dVar);
        dVar2.f66g = obj;
        return dVar2;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        return ((d) b((q) obj, (g0.d) obj2)).e(g.f676a);
    }

    @Override // i0.b
    public final Object e(Object obj) throws Throwable {
        h0.a aVar = h0.a.b;
        int i2 = this.f65f;
        if (i2 == 0) {
            E0.a.x(obj);
            q qVar = (q) this.f66g;
            this.f65f = 1;
            if (this.f67h.b(qVar, this) == aVar) {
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
