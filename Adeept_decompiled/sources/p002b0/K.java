package p002b0;

import C0.x;
import U.f;
import U.j;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f556a;
    public final C0019d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0023h f557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0033s f559e;

    public K(f fVar, Context context, C0033s c0033s) {
        h.e(fVar, "binaryMessenger");
        this.f556a = fVar;
        this.b = new C0019d(new x(27, new C0022g(fVar)));
        this.f558d = context;
        this.f559e = c0033s;
    }

    public static void b(Throwable th) {
        Log.e("WebChromeClientImpl", th.getClass().getSimpleName() + ", Message: " + th.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public final j a() {
        if (this.f557c == null) {
            this.f557c = new C0023h(this);
        }
        C0023h c0023h = this.f557c;
        h.b(c0023h);
        return c0023h;
    }

    public final void c(Runnable runnable) {
        Context context = this.f558d;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }
}
