package F;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import p0.h;
import p017o.r;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f185a = new d();

    public final r a(Context context) {
        h.e(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        h.d(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return r.a(windowInsets, null);
    }
}
