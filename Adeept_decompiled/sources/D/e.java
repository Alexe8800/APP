package D;

import B.l;
import B.m;
import B.q;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import p0.h;
import p017o.i;
import p017o.j;
import p017o.k;
import p017o.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static B.c a(m mVar, FoldingFeature foldingFeature) {
        B.b bVar;
        B.b bVar2;
        int type = foldingFeature.getType();
        if (type == 1) {
            bVar = B.b.f35h;
        } else {
            if (type != 2) {
                return null;
            }
            bVar = B.b.f36i;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bVar2 = B.b.f33f;
        } else {
            if (state != 2) {
                return null;
            }
            bVar2 = B.b.f34g;
        }
        Rect bounds = foldingFeature.getBounds();
        h.d(bounds, "oemFeature.bounds");
        p025y.b bVar3 = new p025y.b(bounds);
        Rect rectC = mVar.f56a.c();
        if (bVar3.a() == 0 && bVar3.b() == 0) {
            return null;
        }
        if (bVar3.b() != rectC.width() && bVar3.a() != rectC.height()) {
            return null;
        }
        if (bVar3.b() < rectC.width() && bVar3.a() < rectC.height()) {
            return null;
        }
        if (bVar3.b() == rectC.width() && bVar3.a() == rectC.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        h.d(bounds2, "oemFeature.bounds");
        return new B.c(new p025y.b(bounds2), bVar, bVar2);
    }

    public static l b(m mVar, WindowLayoutInfo windowLayoutInfo) {
        B.c cVarA;
        h.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        h.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                h.d(foldingFeature, "feature");
                cVarA = a(mVar, foldingFeature);
            } else {
                cVarA = null;
            }
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return new l(arrayList);
    }

    public static l c(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        boolean z2;
        k iVar;
        m mVar;
        h.e(windowLayoutInfo, "info");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            if (i2 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i3 = q.b;
            return b(q.a((Activity) context), windowLayoutInfo);
        }
        int i4 = q.b;
        if (i2 >= 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            r rVarA = r.a(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            h.d(bounds, "wm.currentWindowMetrics.bounds");
            mVar = new m(bounds, rVarA);
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    throw new IllegalArgumentException("Context " + context + " is not a UiContext");
                }
                z2 = baseContext instanceof Activity;
                if (z2 || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                h.d(baseContext, "iterator.baseContext");
            }
            if (z2) {
                mVar = q.a((Activity) context);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                h.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                h.d(defaultDisplay, "wm.defaultDisplay");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    iVar = new j();
                } else {
                    iVar = i5 >= 29 ? new i() : new p017o.h();
                }
                r rVarB = iVar.b();
                h.d(rVarB, "Builder().build()");
                mVar = new m(rect, rVarB);
            }
        }
        return b(mVar, windowLayoutInfo);
    }
}
