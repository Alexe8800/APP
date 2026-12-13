package p018q;

import java.io.BufferedInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public g(byte[] bArr) {
        super(bArr);
        this.b.mark(Integer.MAX_VALUE);
    }

    public final void b(long j2) throws IOException {
        int i2 = this.f1073c;
        if (i2 > j2) {
            this.f1073c = 0;
            this.b.reset();
        } else {
            j2 -= (long) i2;
        }
        a((int) j2);
    }

    public g(BufferedInputStream bufferedInputStream) {
        super(bufferedInputStream);
        if (bufferedInputStream.markSupported()) {
            this.b.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
