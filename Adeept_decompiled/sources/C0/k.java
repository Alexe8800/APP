package C0;

import x0.AbstractC0059t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k extends p0.c implements o0.a, u0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f95h;

    public k(l lVar) {
        super(lVar, AbstractC0059t.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.f95h = false;
    }

    @Override // o0.a
    public final Object a() {
        return this.f1059c.getClass().getSimpleName();
    }

    public final u0.a c() {
        if (!this.f95h) {
            u0.a aVar = this.b;
            if (aVar != null) {
                return aVar;
            }
            p0.l.f1071a.getClass();
            this.b = this;
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return b().equals(kVar.b()) && this.f1061e.equals(kVar.f1061e) && this.f1062f.equals(kVar.f1062f) && this.f1059c.equals(kVar.f1059c);
        }
        if (obj instanceof k) {
            return obj.equals(c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f1062f.hashCode() + ((this.f1061e.hashCode() + (b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        u0.a aVarC = c();
        if (aVarC != this) {
            return aVarC.toString();
        }
        return "property " + this.f1061e + " (Kotlin reflection is not available)";
    }
}
