package B;

import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p0.i implements o0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f44c = new f(0);

    @Override // o0.a
    public final Object a() {
        WindowLayoutComponent windowLayoutComponentA;
        Object cVar;
        try {
            ClassLoader classLoader = h.class.getClassLoader();
            e eVar = classLoader != null ? new e(classLoader, new p024x.b(classLoader)) : null;
            if (eVar == null || (windowLayoutComponentA = eVar.a()) == null) {
                return null;
            }
            p0.h.d(classLoader, "loader");
            p024x.b bVar = new p024x.b(classLoader);
            int iA = p025y.e.a();
            if (iA >= 2) {
                cVar = new D.d(windowLayoutComponentA);
            } else {
                cVar = iA == 1 ? new D.c(windowLayoutComponentA, bVar) : new D.a();
            }
            return cVar;
        } catch (Throwable unused) {
            g gVar = g.f45a;
            return null;
        }
    }
}
