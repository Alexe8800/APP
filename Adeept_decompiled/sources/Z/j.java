package Z;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f472a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f472a.equals(jVar.f472a) && Objects.equals(this.b, jVar.b);
    }

    public final int hashCode() {
        return Objects.hash(this.f472a, this.b);
    }
}
