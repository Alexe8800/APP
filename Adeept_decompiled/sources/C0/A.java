package C0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends p0.i implements o0.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A f69d = new A(2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final A f70e = new A(2, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final A f71f = new A(2, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f72c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i2, int i3) {
        super(i2);
        this.f72c = i3;
    }

    @Override // o0.p
    public final Object d(Object obj, Object obj2) {
        switch (this.f72c) {
            case 0:
                return obj;
            case 1:
                z.e(obj);
                return null;
            default:
                return (C) obj;
        }
    }
}
