package p017o;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p013k.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f1043f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f1044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Class f1045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Field f1046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Field f1047j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f1048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f1049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f1050e;

    public l(r rVar, WindowInsets windowInsets) {
        super(rVar);
        this.f1049d = null;
        this.f1048c = windowInsets;
    }

    private b m(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f1043f) {
            n();
        }
        Method method = f1044g;
        if (method != null && f1045h != null && f1046i != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f1046i.get(f1047j.get(objInvoke));
                if (rect != null) {
                    return b.a(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    private static void n() {
        try {
            f1044g = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f1045h = cls;
            f1046i = cls.getDeclaredField("mVisibleInsets");
            f1047j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f1046i.setAccessible(true);
            f1047j.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f1043f = true;
    }

    @Override // p017o.q
    public void d(View view) {
        b bVarM = m(view);
        if (bVarM == null) {
            bVarM = b.f1025e;
        }
        o(bVarM);
    }

    @Override // p017o.q
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f1050e, ((l) obj).f1050e);
        }
        return false;
    }

    @Override // p017o.q
    public final b g() {
        if (this.f1049d == null) {
            WindowInsets windowInsets = this.f1048c;
            this.f1049d = b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f1049d;
    }

    @Override // p017o.q
    public boolean i() {
        return this.f1048c.isRound();
    }

    public void o(b bVar) {
        this.f1050e = bVar;
    }

    @Override // p017o.q
    public void j(b[] bVarArr) {
    }

    @Override // p017o.q
    public void k(r rVar) {
    }
}
