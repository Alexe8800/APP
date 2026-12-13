package p0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1070a;

    public j(Class cls) {
        this.f1070a = cls;
    }

    @Override // p0.d
    public final Class a() {
        return this.f1070a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (h.a(this.f1070a, ((j) obj).f1070a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1070a.hashCode();
    }

    public final String toString() {
        return this.f1070a.toString() + " (Kotlin reflection is not available)";
    }
}
