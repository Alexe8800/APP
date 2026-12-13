package B;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f31d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f32e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f33f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f34g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f35h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f36i;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37c;

    static {
        int i2 = 0;
        f31d = new b("NONE", i2);
        f32e = new b("FULL", i2);
        int i3 = 1;
        f33f = new b("FLAT", i3);
        f34g = new b("HALF_OPENED", i3);
        int i4 = 2;
        f35h = new b("FOLD", i4);
        f36i = new b("HINGE", i4);
    }

    public /* synthetic */ b(String str, int i2) {
        this.b = i2;
        this.f37c = str;
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return (String) this.f37c;
            case 1:
                return (String) this.f37c;
            case 2:
                return (String) this.f37c;
            default:
                return super.toString();
        }
    }

    public b(C.a aVar) {
        this.b = 3;
        int i2 = q.b;
        this.f37c = aVar;
    }
}
