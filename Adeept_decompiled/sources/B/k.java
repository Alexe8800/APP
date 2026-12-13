package B;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i0.f implements o0.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f51f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f52g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f53h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Activity f54i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar, Activity activity, g0.d dVar) {
        super(dVar);
        this.f53h = bVar;
        this.f54i = activity;
    }

    @Override // i0.b
    public final g0.d b(Object obj, g0.d dVar) {
        k kVar = new k(this.f53h, this.f54i, dVar);
        kVar.f52g = obj;
        return kVar;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        return ((k) b((z0.q) obj, (g0.d) obj2)).e(p008e0.g.f676a);
    }

    @Override // i0.b
    public final Object e(Object obj) throws Throwable {
        h0.a aVar = h0.a.b;
        int i2 = this.f51f;
        if (i2 == 0) {
            E0.a.x(obj);
            z0.q qVar = (z0.q) this.f52g;
            i iVar = new i(0, qVar);
            b bVar = this.f53h;
            ((C.a) bVar.f37c).b(this.f54i, new p019r.e(), iVar);
            j jVar = new j(bVar, iVar);
            this.f51f = 1;
            if (z0.j.a(qVar, jVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            E0.a.x(obj);
        }
        return p008e0.g.f676a;
    }
}
