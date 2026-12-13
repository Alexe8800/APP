package p0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends c implements f, u0.a, p008e0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1068i;

    public g(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f1067h = i2;
        this.f1068i = 0;
    }

    public final u0.a c() {
        l.f1071a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f1061e.equals(gVar.f1061e) && this.f1062f.equals(gVar.f1062f) && this.f1068i == gVar.f1068i && this.f1067h == gVar.f1067h && this.f1059c.equals(gVar.f1059c) && b().equals(gVar.b());
        }
        if (!(obj instanceof g)) {
            return false;
        }
        u0.a aVar = this.b;
        if (aVar == null) {
            c();
            this.b = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // p0.f
    public final int f() {
        return this.f1067h;
    }

    public final int hashCode() {
        b();
        return this.f1062f.hashCode() + ((this.f1061e.hashCode() + (b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        u0.a aVar = this.b;
        if (aVar == null) {
            c();
            this.b = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f1061e;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }
}
