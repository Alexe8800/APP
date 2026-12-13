package x0;

/* JADX INFO: renamed from: x0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0052l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1250a;
    public final o0.l b;

    public C0052l(Object obj, o0.l lVar) {
        this.f1250a = obj;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0052l)) {
            return false;
        }
        C0052l c0052l = (C0052l) obj;
        return p0.h.a(this.f1250a, c0052l.f1250a) && p0.h.a(this.b, c0052l.b);
    }

    public final int hashCode() {
        Object obj = this.f1250a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f1250a + ", onCancellation=" + this.b + ')';
    }
}
