package x0;

/* JADX INFO: renamed from: x0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0061v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1268a = 0;

    static {
        String property;
        int i2 = C0.y.f116a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            RunnableC0060u runnableC0060u = RunnableC0060u.f1266j;
            return;
        }
        D0.d dVar = AbstractC0064y.f1270a;
        y0.c cVar = C0.p.f106a;
        y0.c cVar2 = cVar.f1291g;
        if (cVar instanceof InterfaceC0062w) {
            return;
        }
        RunnableC0060u runnableC0060u2 = RunnableC0060u.f1266j;
    }
}
