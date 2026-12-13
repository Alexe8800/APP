package B;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p0.i implements o0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f41d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i2) {
        super(0);
        this.f40c = i2;
        this.f41d = eVar;
    }

    @Override // o0.a
    public final Object a() throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsB = null;
        e eVar = this.f41d;
        boolean z2 = false;
        switch (this.f40c) {
            case 0:
                Class<?> clsLoadClass = eVar.f42a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                p0.h.d(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                p0.h.d(method, "getBoundsMethod");
                if (E0.a.k(method, p0.l.a(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    p0.h.d(method2, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (E0.a.k(method2, p0.l.a(cls)) && Modifier.isPublic(method2.getModifiers())) {
                        p0.h.d(method3, "getStateMethod");
                        if (E0.a.k(method3, p0.l.a(cls)) && Modifier.isPublic(method3.getModifiers())) {
                            z2 = true;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 1:
                try {
                    clsB = eVar.b.b();
                    break;
                } catch (ClassNotFoundException unused) {
                }
                if (clsB == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = eVar.f42a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                p0.h.d(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method4 = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                Method method5 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsB);
                p0.h.d(method4, "addListenerMethod");
                if (Modifier.isPublic(method4.getModifiers())) {
                    p0.h.d(method5, "removeListenerMethod");
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 2:
                Class<?> clsLoadClass3 = eVar.f42a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                p0.h.d(clsLoadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method6 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                p0.h.d(method6, "addListenerMethod");
                if (Modifier.isPublic(method6.getModifiers())) {
                    p0.h.d(method7, "removeListenerMethod");
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            default:
                Class<?> clsLoadClass4 = eVar.f43c.f1209a.loadClass("androidx.window.extensions.WindowExtensions");
                p0.h.d(clsLoadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method method8 = clsLoadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass5 = eVar.f42a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                p0.h.d(clsLoadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                p0.h.d(method8, "getWindowLayoutComponentMethod");
                if (Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(clsLoadClass5)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
        }
    }
}
