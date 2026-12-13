package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, f fVar) {
        p0.h.e(activity, "activity");
        p0.h.e(fVar, "event");
        if (activity instanceof l) {
            n nVarA = ((l) activity).a();
            if (nVarA instanceof n) {
                nVarA.d(fVar);
            }
        }
    }
}
