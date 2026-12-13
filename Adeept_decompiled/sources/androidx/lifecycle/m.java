package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f521a;
    public b b;

    public final void a(l lVar, f fVar) {
        g gVarA = fVar.a();
        g gVar = this.f521a;
        p0.h.e(gVar, "state1");
        if (gVarA.compareTo(gVar) < 0) {
            gVar = gVarA;
        }
        this.f521a = gVar;
        this.b.g(lVar, fVar);
        this.f521a = gVarA;
    }
}
