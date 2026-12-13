package x0;

/* JADX INFO: renamed from: x0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0053m extends p0.i implements o0.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0053m f1251d = new C0053m(2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0053m f1252e = new C0053m(2, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1253c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0053m(int i2, int i3) {
        super(i2);
        this.f1253c = i3;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        switch (this.f1253c) {
            case 0:
                return ((g0.i) obj).d((g0.g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool;
            default:
                return ((g0.i) obj).d((g0.g) obj2);
        }
    }
}
