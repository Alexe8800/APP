package B;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f42a;
    public final p024x.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p024x.b f43c;

    public e(ClassLoader classLoader, p024x.b bVar) {
        this.f42a = classLoader;
        this.b = bVar;
        this.f43c = new p024x.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        p024x.b bVar = this.f43c;
        bVar.getClass();
        boolean zB = false;
        try {
            p0.h.d(bVar.f1209a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (E0.a.y("WindowExtensionsProvider#getWindowExtensions is not valid", new p024x.a(0, bVar)) && E0.a.y("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && E0.a.y("FoldingFeature class is not valid", new d(this, 0))) {
                int iA = p025y.e.a();
                if (iA == 1) {
                    zB = b();
                } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                    if (E0.a.y("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        zB = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return E0.a.y("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
