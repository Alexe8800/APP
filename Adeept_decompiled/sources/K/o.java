package K;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class o extends TextureView implements io.flutter.embedding.engine.renderer.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f238a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Surface f240d;

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.f239c;
        if (lVar2 != null) {
            lVar2.g();
        }
        this.f239c = lVar;
        b();
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
        if (this.f239c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f238a) {
            e();
        }
        this.b = false;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
        if (this.f239c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
        if (this.f239c == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.l lVar = this.f239c;
            if (lVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            lVar.g();
            Surface surface = this.f240d;
            if (surface != null) {
                surface.release();
                this.f240d = null;
            }
        }
        this.f239c = null;
    }

    public final void e() {
        if (this.f239c == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f240d;
        if (surface != null) {
            surface.release();
            this.f240d = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f240d = surface2;
        io.flutter.embedding.engine.renderer.l lVar = this.f239c;
        boolean z2 = this.b;
        if (!z2) {
            lVar.g();
        }
        lVar.f766c = surface2;
        FlutterJNI flutterJNI = lVar.f765a;
        if (z2) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f239c;
    }

    public void setRenderSurface(Surface surface) {
        this.f240d = surface;
    }
}
