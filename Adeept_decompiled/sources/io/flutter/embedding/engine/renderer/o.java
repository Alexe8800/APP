package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.p;

/* JADX INFO: loaded from: classes.dex */
public final class o implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f772a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FlutterJNI f778h;

    public o(long j2, Handler handler, FlutterJNI flutterJNI, i iVar) {
        this.f772a = j2;
        this.f777g = handler;
        this.f778h = flutterJNI;
        this.f776f = iVar;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f774d) {
                return;
            }
            release();
            this.f777g.post(new j(this.f772a, this.f778h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f773c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        if (this.f775e == null) {
            this.f775e = new Surface(this.f776f.b.surfaceTexture());
        }
        return this.f775e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f776f.b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f772a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f776f.release();
        this.f774d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f778h.markTextureFrameAvailable(this.f772a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(p pVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i2, int i3) {
        this.b = i2;
        this.f773c = i3;
        this.f776f.b.surfaceTexture().setDefaultBufferSize(i2, i3);
    }
}
