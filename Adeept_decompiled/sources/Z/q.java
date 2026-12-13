package Z;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Double f483a;
    public Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f484c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return Objects.equals(this.f483a, qVar.f483a) && Objects.equals(this.b, qVar.b) && this.f484c.equals(qVar.f484c);
    }

    public final int hashCode() {
        return Objects.hash(this.f483a, this.b, this.f484c);
    }
}
