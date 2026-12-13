package B;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f55a;

    public l(List list) {
        this.f55a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !l.class.equals(obj.getClass())) {
            return false;
        }
        return this.f55a.equals(((l) obj).f55a);
    }

    public final int hashCode() {
        return this.f55a.hashCode();
    }

    public final String toString() {
        return f0.e.D((Collection) this.f55a, "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
