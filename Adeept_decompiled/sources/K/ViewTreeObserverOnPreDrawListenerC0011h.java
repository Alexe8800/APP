package K;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: K.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0011h implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f217a;
    public final /* synthetic */ C0012i b;

    public ViewTreeObserverOnPreDrawListenerC0011h(C0012i c0012i, t tVar) {
        this.b = c0012i;
        this.f217a = tVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C0012i c0012i = this.b;
        if (c0012i.f223g && c0012i.f221e != null) {
            this.f217a.getViewTreeObserver().removeOnPreDrawListener(this);
            c0012i.f221e = null;
        }
        return c0012i.f223g;
    }
}
