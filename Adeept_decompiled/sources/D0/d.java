package D0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f148e;

    static {
        int i2 = k.f155c;
        int i3 = k.f156d;
        long j2 = k.f157e;
        String str = k.f154a;
        d dVar = new d();
        dVar.f150d = new b(i2, i3, j2, str);
        f148e = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // x0.AbstractC0056p
    public final String toString() {
        return "Dispatchers.Default";
    }
}
