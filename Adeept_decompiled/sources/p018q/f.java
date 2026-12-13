package p018q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1084a;
    public final long b;

    public f(long j2, long j3) {
        if (j3 == 0) {
            this.f1084a = 0L;
            this.b = 1L;
        } else {
            this.f1084a = j2;
            this.b = j3;
        }
    }

    public final String toString() {
        return this.f1084a + "/" + this.b;
    }
}
