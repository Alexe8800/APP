package K;

import android.view.SurfaceHolder;

/* JADX INFO: renamed from: K.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceHolderCallbackC0015l implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f233a;

    public SurfaceHolderCallbackC0015l(m mVar) {
        this.f233a = mVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        m mVar = this.f233a;
        io.flutter.embedding.engine.renderer.l lVar = mVar.f235c;
        if (lVar == null || mVar.b) {
            return;
        }
        if (lVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        lVar.f765a.onSurfaceChanged(i3, i4);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        m mVar = this.f233a;
        mVar.f234a = true;
        if ((mVar.f235c == null || mVar.b) ? false : true) {
            mVar.e();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m mVar = this.f233a;
        boolean z2 = false;
        mVar.f234a = false;
        io.flutter.embedding.engine.renderer.l lVar = mVar.f235c;
        if (lVar != null && !mVar.b) {
            z2 = true;
        }
        if (z2) {
            if (lVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            lVar.g();
        }
    }
}
