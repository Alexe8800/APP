package io.flutter.plugin.platform;

import K.AbstractActivityC0009f;
import android.os.Build;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0009f f841a;
    public final A.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractActivityC0009f f842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T.f f843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f844e;

    public f(AbstractActivityC0009f abstractActivityC0009f, A.a aVar, AbstractActivityC0009f abstractActivityC0009f2) {
        m mVar = new m(this);
        this.f841a = abstractActivityC0009f;
        this.b = aVar;
        aVar.f3d = mVar;
        this.f842c = abstractActivityC0009f2;
        this.f844e = 1280;
    }

    public final void a(T.f fVar) {
        p000a.a tVar;
        Window window = this.f841a.getWindow();
        window.getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            tVar = new p017o.v(window);
        } else if (i2 >= 26) {
            tVar = new p017o.u(window);
        } else {
            tVar = i2 >= 23 ? new p017o.t(window) : new p017o.s(window);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        if (i3 >= 23) {
            int i4 = fVar.b;
            if (i4 != 0) {
                int iA = p019r.d.a(i4);
                if (iA == 0) {
                    tVar.s(false);
                } else if (iA == 1) {
                    tVar.s(true);
                }
            }
            Integer num = fVar.f377a;
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
        }
        Boolean bool = fVar.f378c;
        if (bool != null && i3 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i3 >= 26) {
            int i5 = fVar.f380e;
            if (i5 != 0) {
                int iA2 = p019r.d.a(i5);
                if (iA2 == 0) {
                    tVar.r(false);
                } else if (iA2 == 1) {
                    tVar.r(true);
                }
            }
            Integer num2 = fVar.f379d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = fVar.f381f;
        if (num3 != null && i3 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = fVar.f382g;
        if (bool2 != null && i3 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f843d = fVar;
    }

    public final void b() {
        this.f841a.getWindow().getDecorView().setSystemUiVisibility(this.f844e);
        T.f fVar = this.f843d;
        if (fVar != null) {
            a(fVar);
        }
    }
}
