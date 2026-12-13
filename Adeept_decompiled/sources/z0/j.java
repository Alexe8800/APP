package z0;

import p002b0.L;
import x0.C0045e;
import x0.C0057q;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f1328a = new i();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [B.j, o0.a] */
    /* JADX WARN: Type inference failed for: r5v1, types: [o0.a] */
    /* JADX WARN: Type inference failed for: r5v3, types: [o0.a] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static final Object a(q qVar, B.j jVar, i0.b bVar) throws Throwable {
        o oVar;
        if (bVar instanceof o) {
            oVar = (o) bVar;
            int i2 = oVar.f1334g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.f1334g = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(bVar);
            }
        } else {
            oVar = new o(bVar);
        }
        Object obj = oVar.f1333f;
        h0.a aVar = h0.a.b;
        int i3 = oVar.f1334g;
        try {
            if (i3 == 0) {
                E0.a.x(obj);
                g0.i iVar = oVar.f729c;
                p0.h.b(iVar);
                if (iVar.h(C0057q.f1257c) != qVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                oVar.f1332e = jVar;
                oVar.f1334g = 1;
                C0045e c0045e = new C0045e(p000a.a.m(oVar), 1);
                c0045e.q();
                ((p) qVar).N(new L(1, c0045e));
                jVar = jVar;
                if (c0045e.p() == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o0.a aVar2 = oVar.f1332e;
                E0.a.x(obj);
                jVar = aVar2;
            }
            jVar.a();
            return p008e0.g.f676a;
        } catch (Throwable th) {
            jVar.a();
            throw th;
        }
    }
}
