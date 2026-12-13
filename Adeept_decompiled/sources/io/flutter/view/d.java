package io.flutter.view;

import C0.x;
import K.t;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f905a;
    public final /* synthetic */ k b;

    public d(k kVar, AccessibilityManager accessibilityManager) {
        this.b = kVar;
        this.f905a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z2) {
        k kVar = this.b;
        if (kVar.f1001u) {
            return;
        }
        boolean z3 = false;
        if (!z2) {
            kVar.i(false);
            h hVar = kVar.f996o;
            if (hVar != null) {
                kVar.g(hVar.b, 256);
                kVar.f996o = null;
            }
        }
        x xVar = kVar.f999s;
        if (xVar != null) {
            boolean zIsEnabled = this.f905a.isEnabled();
            t tVar = (t) xVar.f115c;
            if (tVar.f250h.b.f765a.getIsSoftwareRenderingEnabled()) {
                tVar.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z2) {
                z3 = true;
            }
            tVar.setWillNotDraw(z3);
        }
    }
}
