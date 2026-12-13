package androidx.lifecycle;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DefaultLifecycleObserver f513a;
    public final b b;

    public b(DefaultLifecycleObserver defaultLifecycleObserver, b bVar) {
        p0.h.e(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f513a = defaultLifecycleObserver;
        this.b = bVar;
    }

    public final void g(l lVar, f fVar) {
        int i2 = a.f512a[fVar.ordinal()];
        DefaultLifecycleObserver defaultLifecycleObserver = this.f513a;
        switch (i2) {
            case 1:
                defaultLifecycleObserver.e(lVar);
                break;
            case 2:
                defaultLifecycleObserver.f(lVar);
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                defaultLifecycleObserver.a();
                break;
            case 4:
                defaultLifecycleObserver.b(lVar);
                break;
            case 5:
                defaultLifecycleObserver.d(lVar);
                break;
            case 6:
                defaultLifecycleObserver.c(lVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.g(lVar, fVar);
        }
    }
}
