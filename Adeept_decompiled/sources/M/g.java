package M;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements U.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f332a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f333c = new AtomicBoolean(false);

    public g(FlutterJNI flutterJNI, int i2) {
        this.f332a = flutterJNI;
        this.b = i2;
    }

    @Override // U.e
    public final void a(ByteBuffer byteBuffer) {
        if (this.f333c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i2 = this.b;
        FlutterJNI flutterJNI = this.f332a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i2);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i2, byteBuffer, byteBuffer.position());
        }
    }
}
