package B0;

import A0.h;
import i0.f;
import o0.p;
import p008e0.g;
import x0.AbstractC0059t;
import x0.r;
import z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A0.d f63h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A0.b f64i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(A0.d dVar, A0.b bVar, g0.d dVar2) {
        super(dVar2);
        this.f63h = dVar;
        this.f64i = bVar;
    }

    @Override // i0.b
    public final g0.d b(Object obj, g0.d dVar) {
        c cVar = new c(this.f63h, this.f64i, dVar);
        cVar.f62g = obj;
        return cVar;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        return ((c) b((r) obj, (g0.d) obj2)).e(g.f676a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[RETURN] */
    @Override // i0.b
    public final Object e(Object obj) throws Throwable {
        z0.c nVar;
        z0.c nVar2;
        Object objA;
        h0.a aVar = h0.a.b;
        int i2 = this.f61f;
        g gVar = g.f676a;
        if (i2 == 0) {
            E0.a.x(obj);
            r rVar = (r) this.f62g;
            A0.b bVar = this.f64i;
            int i3 = bVar.f8c;
            if (i3 == -3) {
                i3 = -2;
            }
            p dVar = new d(bVar, null);
            int i4 = bVar.f9d;
            if (i3 != -2) {
                if (i3 != -1) {
                    if (i3 == 0) {
                        nVar = i4 == 1 ? new z0.c(0, null) : new n(1, i4, null);
                    } else if (i3 != Integer.MAX_VALUE) {
                        nVar2 = i4 == 1 ? new z0.c(i3, null) : new n(i3, i4, null);
                    } else {
                        nVar = new z0.c(Integer.MAX_VALUE, null);
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                    }
                    nVar2 = new n(1, 2, null);
                }
                z0.p pVar = new z0.p(AbstractC0059t.f(rVar, bVar.b), nVar2);
                pVar.M(3, pVar, dVar);
                this.f61f = 1;
                objA = h.a(this.f63h, pVar, true, this);
                if (objA != aVar) {
                    objA = gVar;
                }
                if (objA == aVar) {
                    return aVar;
                }
            } else if (i4 == 1) {
                z0.g.f1326a.getClass();
                nVar = new z0.c(z0.f.b, null);
            } else {
                nVar = new n(1, i4, null);
            }
            nVar2 = nVar;
            z0.p pVar2 = new z0.p(AbstractC0059t.f(rVar, bVar.b), nVar2);
            pVar2.M(3, pVar2, dVar);
            this.f61f = 1;
            objA = h.a(this.f63h, pVar2, true, this);
            if (objA != aVar) {
                objA = gVar;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            E0.a.x(obj);
        }
        return gVar;
    }
}
