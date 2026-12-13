package E;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.w;
import io.flutter.plugin.platform.x;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f174a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f175c;

    public i(View view, io.flutter.plugin.platform.l lVar) {
        this.b = view;
        this.f175c = lVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f174a) {
            case 0:
                p0.h.e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f175c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((j) this.b).g(iBinder, activity);
                }
                break;
            default:
                w wVar = new w(0, this);
                View view2 = (View) this.b;
                view2.getViewTreeObserver().addOnDrawListener(new x(view2, wVar));
                view2.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f174a) {
            case 0:
                p0.h.e(view, "view");
                break;
        }
    }

    public i(j jVar, Activity activity) {
        p0.h.e(jVar, "sidecarCompat");
        this.b = jVar;
        this.f175c = new WeakReference(activity);
    }

    private final void a(View view) {
    }
}
