package p018q;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f1072c;

    public a(g gVar) {
        this.f1072c = gVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        if (j2 < 0) {
            return -1;
        }
        try {
            long j3 = this.b;
            if (j3 != j2) {
                if (j3 >= 0 && j2 >= j3 + ((long) this.f1072c.b.available())) {
                    return -1;
                }
                this.f1072c.b(j2);
                this.b = j2;
            }
            if (i3 > this.f1072c.b.available()) {
                i3 = this.f1072c.b.available();
            }
            int i4 = this.f1072c.read(bArr, i2, i3);
            if (i4 >= 0) {
                this.b += (long) i4;
                return i4;
            }
        } catch (IOException unused) {
        }
        this.b = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
