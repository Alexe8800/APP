package K;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: renamed from: K.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0014k extends View implements io.flutter.embedding.engine.renderer.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageReader f228a;
    public Image b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f232f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0014k(Context context, int i2, int i3, int i4) {
        super(context, null);
        ImageReader imageReaderF = f(i2, i3);
        this.f232f = false;
        this.f228a = imageReaderF;
        this.f231e = i4;
        setAlpha(0.0f);
    }

    public static ImageReader f(int i2, int i3) {
        if (i2 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i2 + ", set width=1");
            i2 = 1;
        }
        if (i3 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i3 + ", set height=1");
            i3 = 1;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i2, i3, 1, 3, 768L) : ImageReader.newInstance(i2, i3, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void a(io.flutter.embedding.engine.renderer.l lVar) {
        if (p019r.d.a(this.f231e) == 0) {
            Surface surface = this.f228a.getSurface();
            lVar.f766c = surface;
            lVar.f765a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f230d = lVar;
        this.f232f = true;
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void d() {
        if (this.f232f) {
            setAlpha(0.0f);
            e();
            this.f229c = null;
            Image image = this.b;
            if (image != null) {
                image.close();
                this.b = null;
            }
            invalidate();
            this.f232f = false;
        }
    }

    public final boolean e() {
        if (!this.f232f) {
            return false;
        }
        Image imageAcquireLatestImage = this.f228a.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.b;
            if (image != null) {
                image.close();
                this.b = null;
            }
            this.b = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public final void g(int i2, int i3) {
        if (this.f230d == null) {
            return;
        }
        if (i2 == this.f228a.getWidth() && i3 == this.f228a.getHeight()) {
            return;
        }
        Image image = this.b;
        if (image != null) {
            image.close();
            this.b = null;
        }
        this.f228a.close();
        this.f228a = f(i2, i3);
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f230d;
    }

    public ImageReader getImageReader() {
        return this.f228a;
    }

    public Surface getSurface() {
        return this.f228a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                this.f229c = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.b.getHeight();
                    Bitmap bitmap = this.f229c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f229c.getHeight() != height) {
                        this.f229c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f229c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f229c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (!(i2 == this.f228a.getWidth() && i3 == this.f228a.getHeight()) && this.f231e == 1 && this.f232f) {
            g(i2, i3);
            io.flutter.embedding.engine.renderer.l lVar = this.f230d;
            Surface surface = this.f228a.getSurface();
            lVar.f766c = surface;
            lVar.f765a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.n
    public final void c() {
    }
}
