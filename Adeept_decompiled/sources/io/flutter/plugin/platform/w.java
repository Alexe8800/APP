package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f892c;

    public /* synthetic */ w(int i2, Object obj) {
        this.b = i2;
        this.f892c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                E.i iVar = (E.i) this.f892c;
                ((View) iVar.b).postDelayed((l) iVar.f175c, 128L);
                break;
            default:
                x xVar = (x) this.f892c;
                xVar.f893a.getViewTreeObserver().removeOnDrawListener(xVar);
                break;
        }
    }
}
