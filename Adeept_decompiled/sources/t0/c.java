package t0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    static {
        new c(1, 0, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.b == cVar.b) {
                    if (this.f1177c == cVar.f1177c) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.b * 31) + this.f1177c;
    }

    public final boolean isEmpty() {
        return this.b > this.f1177c;
    }

    public final String toString() {
        return this.b + ".." + this.f1177c;
    }
}
