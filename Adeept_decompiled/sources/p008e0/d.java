package p008e0;

import java.io.Serializable;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {
    public final Object b;

    public static final Throwable a(Object obj) {
        if (obj instanceof c) {
            return ((c) obj).b;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return h.a(this.b, ((d) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.b;
        if (obj instanceof c) {
            return ((c) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
