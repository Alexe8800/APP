package K;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: K.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0008e implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0009f f211a;

    public C0008e(AbstractActivityC0009f abstractActivityC0009f) {
        this.f211a = abstractActivityC0009f;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        AbstractActivityC0009f abstractActivityC0009f = this.f211a;
        if (abstractActivityC0009f.k("cancelBackGesture")) {
            C0012i c0012i = abstractActivityC0009f.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                cVar.f286j.f371a.g("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        AbstractActivityC0009f abstractActivityC0009f = this.f211a;
        if (abstractActivityC0009f.k("commitBackGesture")) {
            C0012i c0012i = abstractActivityC0009f.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                cVar.f286j.f371a.g("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0009f abstractActivityC0009f = this.f211a;
        if (abstractActivityC0009f.k("updateBackGestureProgress")) {
            C0012i c0012i = abstractActivityC0009f.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
                return;
            }
            T.b bVar = cVar.f286j;
            bVar.getClass();
            bVar.f371a.g("updateBackGestureProgress", T.b.a(backEvent), null);
        }
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0009f abstractActivityC0009f = this.f211a;
        if (abstractActivityC0009f.k("startBackGesture")) {
            C0012i c0012i = abstractActivityC0009f.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
                return;
            }
            T.b bVar = cVar.f286j;
            bVar.getClass();
            bVar.f371a.g("startBackGesture", T.b.a(backEvent), null);
        }
    }
}
