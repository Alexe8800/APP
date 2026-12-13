package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class u implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f887a;
    public SurfaceTexture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Surface f888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f889d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f890e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f891f = false;

    public u(io.flutter.embedding.engine.renderer.i iVar) {
        t tVar = new t(this);
        if (Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("Platform views cannot be displayed below API level 23You can prevent this issue by setting `minSdkVersion: 23` in build.gradle.");
        }
        this.f887a = iVar;
        this.b = iVar.b.surfaceTexture();
        iVar.f746d = tVar;
    }

    @Override // io.flutter.plugin.platform.h
    public final long a() {
        return this.f887a.f744a;
    }

    @Override // io.flutter.plugin.platform.h
    public final void b(int i2, int i3) {
        this.f889d = i2;
        this.f890e = i3;
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i2, i3);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f890e;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        Surface surface = this.f888c;
        if (surface == null || this.f891f) {
            if (surface != null) {
                surface.release();
                this.f888c = null;
            }
            this.f888c = new Surface(this.b);
            this.f891f = false;
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f888c;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f889d;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        this.b = null;
        Surface surface = this.f888c;
        if (surface != null) {
            surface.release();
            this.f888c = null;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final /* synthetic */ void scheduleFrame() {
    }
}
