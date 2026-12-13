package Z;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f490a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f490a, ((w) obj).f490a);
    }

    public final int hashCode() {
        return Objects.hash(this.f490a);
    }
}
