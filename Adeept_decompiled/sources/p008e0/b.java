package p008e0;

import java.io.Serializable;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Serializable {
    public final Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f672c;

    public b(Serializable serializable, Serializable serializable2) {
        this.b = serializable;
        this.f672c = serializable2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.a(this.b, bVar.b) && this.f672c.equals(bVar.f672c);
    }

    public final int hashCode() {
        Serializable serializable = this.b;
        return this.f672c.hashCode() + ((serializable == null ? 0 : serializable.hashCode()) * 31);
    }

    public final String toString() {
        return "(" + this.b + ", " + this.f672c + ')';
    }
}
