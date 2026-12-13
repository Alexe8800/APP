package Z;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f473a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f474c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f473a.equals(kVar.f473a) && Objects.equals(this.b, kVar.b) && this.f474c.equals(kVar.f474c);
    }

    public final int hashCode() {
        return Objects.hash(this.f473a, this.b, this.f474c);
    }
}
