package g0;

import o0.p;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p0.i implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f708d = new b(2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f709e = new b(2, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f710c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3) {
        super(i2);
        this.f710c = i3;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        c cVar;
        switch (this.f710c) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                p0.h.e(str, "acc");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                p0.h.e(iVar, "acc");
                i iVarF = iVar.f(gVar2.getKey());
                j jVar = j.b;
                if (iVarF == jVar) {
                    return gVar2;
                }
                e eVar = e.b;
                f fVar = (f) iVarF.h(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarF);
                } else {
                    i iVarF2 = iVarF.f(eVar);
                    if (iVarF2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarF2));
                }
                return cVar;
        }
    }
}
