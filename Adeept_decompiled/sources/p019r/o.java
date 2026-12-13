package p019r;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1164a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1166d;

    public o(int i2, int i3, long j2, long j3) {
        this.f1164a = i2;
        this.b = i3;
        this.f1165c = j2;
        this.f1166d = j3;
    }

    public static o a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            o oVar = new o(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return oVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1164a);
            dataOutputStream.writeInt(this.b);
            dataOutputStream.writeLong(this.f1165c);
            dataOutputStream.writeLong(this.f1166d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.b == oVar.b && this.f1165c == oVar.f1165c && this.f1164a == oVar.f1164a && this.f1166d == oVar.f1166d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Long.valueOf(this.f1165c), Integer.valueOf(this.f1164a), Long.valueOf(this.f1166d));
    }
}
