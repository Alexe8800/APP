package io.flutter.view;

import C0.x;
import K.t;
import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class c implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f904a;

    public c(k kVar) {
        this.f904a = kVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z2) {
        k kVar = this.f904a;
        if (kVar.f1001u) {
            return;
        }
        boolean z3 = false;
        E.h hVar = kVar.b;
        if (z2) {
            b bVar = kVar.f1002v;
            hVar.f173c = bVar;
            ((FlutterJNI) hVar.b).setAccessibilityDelegate(bVar);
            ((FlutterJNI) hVar.b).setSemanticsEnabled(true);
        } else {
            kVar.i(false);
            hVar.f173c = null;
            ((FlutterJNI) hVar.b).setAccessibilityDelegate(null);
            ((FlutterJNI) hVar.b).setSemanticsEnabled(false);
        }
        x xVar = kVar.f999s;
        if (xVar != null) {
            boolean zIsTouchExplorationEnabled = kVar.f984c.isTouchExplorationEnabled();
            t tVar = (t) xVar.f115c;
            if (tVar.f250h.b.f765a.getIsSoftwareRenderingEnabled()) {
                tVar.setWillNotDraw(false);
                return;
            }
            if (!z2 && !zIsTouchExplorationEnabled) {
                z3 = true;
            }
            tVar.setWillNotDraw(z3);
        }
    }
}
