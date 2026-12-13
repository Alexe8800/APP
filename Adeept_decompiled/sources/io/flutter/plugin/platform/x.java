package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f893a;
    public w b;

    public x(View view, w wVar) {
        this.f893a = view;
        this.b = wVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        w wVar = this.b;
        if (wVar == null) {
            return;
        }
        wVar.run();
        this.b = null;
        this.f893a.post(new w(1, this));
    }
}
