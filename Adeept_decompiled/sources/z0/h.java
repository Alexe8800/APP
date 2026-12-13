package z0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1327a;

    public h(Throwable th) {
        this.f1327a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (p0.h.a(this.f1327a, ((h) obj).f1327a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f1327a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // z0.i
    public final String toString() {
        return "Closed(" + this.f1327a + ')';
    }
}
