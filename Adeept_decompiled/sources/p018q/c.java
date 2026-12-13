package p018q;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterOutputStream {
    public final OutputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteOrder f1077c;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.b = outputStream;
        this.f1077c = byteOrder;
    }

    public final void a(int i2) throws IOException {
        this.b.write(i2);
    }

    public final void b(int i2) throws IOException {
        ByteOrder byteOrder = this.f1077c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.b;
        if (byteOrder == byteOrder2) {
            outputStream.write(i2 & 255);
            outputStream.write((i2 >>> 8) & 255);
            outputStream.write((i2 >>> 16) & 255);
            outputStream.write((i2 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i2 >>> 24) & 255);
            outputStream.write((i2 >>> 16) & 255);
            outputStream.write((i2 >>> 8) & 255);
            outputStream.write(i2 & 255);
        }
    }

    public final void c(short s2) throws IOException {
        ByteOrder byteOrder = this.f1077c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.b;
        if (byteOrder == byteOrder2) {
            outputStream.write(s2 & 255);
            outputStream.write((s2 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s2 >>> 8) & 255);
            outputStream.write(s2 & 255);
        }
    }

    public final void d(long j2) throws IOException {
        if (j2 > 4294967295L) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        b((int) j2);
    }

    public final void e(int i2) throws IOException {
        if (i2 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        c((short) i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.b.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        this.b.write(bArr, i2, i3);
    }
}
