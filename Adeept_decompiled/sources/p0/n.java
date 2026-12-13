package p0;

import o0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static void a(int i2, Object obj) {
        if (obj == null || b(i2, obj)) {
            return;
        }
        c(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static boolean b(int i2, Object obj) {
        int iF;
        if (!(obj instanceof p008e0.a)) {
            return false;
        }
        if (obj instanceof f) {
            iF = ((f) obj).f();
        } else if (obj instanceof o0.a) {
            iF = 0;
        } else if (obj instanceof o0.l) {
            iF = 1;
        } else {
            iF = obj instanceof p ? 2 : -1;
        }
        return iF == i2;
    }

    public static void c(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        h.f(classCastException, n.class.getName());
        throw classCastException;
    }
}
