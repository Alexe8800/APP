package io.flutter.plugin.platform;

import K.AbstractC0006c;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f834a;
    public ImageReader b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f835c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f836d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f837e = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f838f = new b(this);

    public c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f834a = textureRegistry$ImageTextureEntry;
    }

    @Override // io.flutter.plugin.platform.h
    public final long a() {
        return this.f834a.id();
    }

    @Override // io.flutter.plugin.platform.h
    public final void b(int i2, int i3) {
        ImageReader imageReaderNewInstance;
        ImageReader imageReader = this.b;
        if (imageReader != null && this.f835c == i2 && this.f836d == i3) {
            return;
        }
        if (imageReader != null) {
            this.f834a.pushImage(null);
            this.b.close();
            this.b = null;
        }
        this.f835c = i2;
        this.f836d = i3;
        int i4 = Build.VERSION.SDK_INT;
        Handler handler = this.f837e;
        b bVar = this.f838f;
        if (i4 >= 33) {
            AbstractC0006c.j();
            ImageReader.Builder builderF = AbstractC0006c.f(this.f835c, this.f836d);
            builderF.setMaxImages(4);
            builderF.setImageFormat(34);
            builderF.setUsage(256L);
            imageReaderNewInstance = builderF.build();
            imageReaderNewInstance.setOnImageAvailableListener(bVar, handler);
        } else {
            if (i4 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            imageReaderNewInstance = ImageReader.newInstance(i2, i3, 34, 4, 256L);
            imageReaderNewInstance.setOnImageAvailableListener(bVar, handler);
        }
        this.b = imageReaderNewInstance;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f836d;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        return this.b.getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f835c;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        if (this.b != null) {
            this.f834a.pushImage(null);
            this.b.close();
            this.b = null;
        }
        this.f834a = null;
    }

    @Override // io.flutter.plugin.platform.h
    public final /* synthetic */ void scheduleFrame() {
    }
}
