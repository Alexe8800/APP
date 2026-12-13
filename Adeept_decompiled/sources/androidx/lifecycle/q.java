package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {
    final /* synthetic */ r this$0;

    public static final class a extends c {
        final /* synthetic */ r this$0;

        public a(r rVar) {
            this.this$0 = rVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            p0.h.e(activity, "activity");
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            p0.h.e(activity, "activity");
            r rVar = this.this$0;
            int i2 = rVar.f532a + 1;
            rVar.f532a = i2;
            if (i2 == 1 && rVar.f534d) {
                rVar.f536f.d(f.ON_START);
                rVar.f534d = false;
            }
        }
    }

    public q(r rVar) {
        this.this$0 = rVar;
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        p0.h.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i2 = u.b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            p0.h.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((u) fragmentFindFragmentByTag).f539a = this.this$0.f538h;
        }
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        p0.h.e(activity, "activity");
        r rVar = this.this$0;
        int i2 = rVar.b - 1;
        rVar.b = i2;
        if (i2 == 0) {
            Handler handler = rVar.f535e;
            p0.h.b(handler);
            handler.postDelayed(rVar.f537g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        p0.h.e(activity, "activity");
        p.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        p0.h.e(activity, "activity");
        r rVar = this.this$0;
        int i2 = rVar.f532a - 1;
        rVar.f532a = i2;
        if (i2 == 0 && rVar.f533c) {
            rVar.f536f.d(f.ON_STOP);
            rVar.f534d = true;
        }
    }
}
