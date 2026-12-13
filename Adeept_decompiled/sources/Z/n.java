package Z;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f478a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f479c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f478a.equals(nVar.f478a) && this.b.equals(nVar.b) && Objects.equals(this.f479c, nVar.f479c);
    }

    public final int hashCode() {
        return Objects.hash(this.f478a, this.b, this.f479c);
    }
}
