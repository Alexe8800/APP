package K;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class m extends SurfaceView implements io.flutter.embedding.engine.renderer.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f234a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0010g f236d;

    public m(AbstractActivityC0009f abstractActivityC0009f, boolean z2) {
        super(abstractActivityC0009f, null);
        this.f234a = false;
        this.b = false;
        SurfaceHolderCallbackC0015l surfaceHolderCallbackC0015l = new SurfaceHolderCallbackC0015l(this);
        this.f236d = new C0010g(1, this);
        if (z2) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(surfaceHolderCallbackC0015l);
        setAlpha(0.0f);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.f235c;
        if (lVar2 != null) {
            lVar2.g();
            this.f235c.f765a.removeIsDisplayingFlutterUiListener(this.f236d);
        }
        this.f235c = lVar;
        b();
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
        io.flutter.embedding.engine.renderer.l lVar = this.f235c;
        if (lVar == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        FlutterJNI flutterJNI = lVar.f765a;
        C0010g c0010g = this.f236d;
        flutterJNI.addIsDisplayingFlutterUiListener(c0010g);
        if (lVar.f767d) {
            c0010g.a();
        }
        if (this.f234a) {
            e();
        }
        this.b = false;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
        if (this.f235c == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
        if (this.f235c == null) {
            Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.l lVar = this.f235c;
            if (lVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            lVar.g();
        }
        setAlpha(0.0f);
        this.f235c.f765a.removeIsDisplayingFlutterUiListener(this.f236d);
        this.f235c = null;
    }

    public final void e() {
        if (this.f235c == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        io.flutter.embedding.engine.renderer.l lVar = this.f235c;
        Surface surface = getHolder().getSurface();
        boolean z2 = this.b;
        if (!z2) {
            lVar.g();
        }
        lVar.f766c = surface;
        FlutterJNI flutterJNI = lVar.f765a;
        if (z2) {
            flutterJNI.onSurfaceWindowChanged(surface);
        } else {
            flutterJNI.onSurfaceCreated(surface);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], (getRight() + i2) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f235c;
    }
}
