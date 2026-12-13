package io.flutter.plugin.platform;

import K.C0014k;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class d extends C0014k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f839g;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        a aVar = this.f839g;
        if (aVar != null) {
            io.flutter.view.k kVar = aVar.f832a;
            if (kVar == null ? false : kVar.e(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
