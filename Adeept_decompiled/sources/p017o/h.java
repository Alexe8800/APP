package p017o;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p013k.b;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f1037c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f1038d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Constructor f1039e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f1040f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowInsets f1041a = e();
    public b b;

    private static WindowInsets e() {
        if (!f1038d) {
            try {
                f1037c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f1038d = true;
        }
        Field field = f1037c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f1040f) {
            try {
                f1039e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f1040f = true;
        }
        Constructor constructor = f1039e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // p017o.k
    public r b() {
        a();
        r rVarA = r.a(this.f1041a, null);
        q qVar = rVarA.f1054a;
        qVar.j(null);
        qVar.l(this.b);
        return rVarA;
    }

    @Override // p017o.k
    public void c(b bVar) {
        this.b = bVar;
    }

    @Override // p017o.k
    public void d(b bVar) {
        WindowInsets windowInsets = this.f1041a;
        if (windowInsets != null) {
            this.f1041a = windowInsets.replaceSystemWindowInsets(bVar.f1026a, bVar.b, bVar.f1027c, bVar.f1028d);
        }
    }
}
