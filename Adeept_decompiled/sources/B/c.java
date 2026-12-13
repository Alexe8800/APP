package B;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p025y.b f38a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f39c;

    public c(p025y.b bVar, b bVar2, b bVar3) {
        this.f38a = bVar;
        this.b = bVar2;
        this.f39c = bVar3;
        if (bVar.b() == 0 && bVar.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bVar.f1272a != 0 && bVar.b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        p0.h.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        return p0.h.a(this.f38a, cVar.f38a) && p0.h.a(this.b, cVar.b) && p0.h.a(this.f39c, cVar.f39c);
    }

    public final int hashCode() {
        return this.f39c.hashCode() + ((this.b.hashCode() + (this.f38a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f38a + ", type=" + this.b + ", state=" + this.f39c + " }";
    }
}
