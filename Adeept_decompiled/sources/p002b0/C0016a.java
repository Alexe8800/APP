package p002b0;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016a extends Throwable {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f604d;

    public C0016a(String str, String str2, String str3) {
        this.b = str;
        this.f603c = str2;
        this.f604d = str3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f603c;
    }
}
