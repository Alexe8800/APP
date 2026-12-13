package Z;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f485a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        return this.f485a.equals(((r) obj).f485a);
    }

    public final int hashCode() {
        return Objects.hash(this.f485a);
    }
}
