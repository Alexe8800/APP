package p001a0;

import U.n;
import U.o;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f495d = new b();

    @Override // U.o
    public final Object f(byte b, ByteBuffer byteBuffer) {
        if (b != -127) {
            return super.f(b, byteBuffer);
        }
        Object objE = e(byteBuffer);
        if (objE == null) {
            return null;
        }
        return c.values()[((Long) objE).intValue()];
    }

    @Override // U.o
    public final void k(n nVar, Object obj) {
        if (!(obj instanceof c)) {
            super.k(nVar, obj);
        } else {
            nVar.write(129);
            k(nVar, obj == null ? null : Integer.valueOf(((c) obj).b));
        }
    }
}
