package U;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f444a;

    static {
        o oVar = o.f442a;
        f444a = new p();
    }

    @Override // U.l
    public final ByteBuffer a(String str, String str2) throws IOException {
        n nVar = new n();
        nVar.write(1);
        o oVar = o.f442a;
        oVar.k(nVar, "error");
        oVar.k(nVar, str);
        nVar.write(0);
        oVar.k(nVar, str2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(nVar.size());
        byteBufferAllocateDirect.put(nVar.a(), 0, nVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // U.l
    public final ByteBuffer b(A.a aVar) {
        n nVar = new n();
        o oVar = o.f442a;
        oVar.k(nVar, (String) aVar.f2c);
        oVar.k(nVar, aVar.f3d);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(nVar.size());
        byteBufferAllocateDirect.put(nVar.a(), 0, nVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // U.l
    public final ByteBuffer c(String str, String str2, Object obj) throws IOException {
        n nVar = new n();
        nVar.write(1);
        o oVar = o.f442a;
        oVar.k(nVar, str);
        oVar.k(nVar, str2);
        if (obj instanceof Throwable) {
            oVar.k(nVar, Log.getStackTraceString((Throwable) obj));
        } else {
            oVar.k(nVar, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(nVar.size());
        byteBufferAllocateDirect.put(nVar.a(), 0, nVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // U.l
    public final ByteBuffer d(Object obj) throws IOException {
        n nVar = new n();
        nVar.write(0);
        o.f442a.k(nVar, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(nVar.size());
        byteBufferAllocateDirect.put(nVar.a(), 0, nVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // U.l
    public final A.a e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        o oVar = o.f442a;
        Object objE = oVar.e(byteBuffer);
        Object objE2 = oVar.e(byteBuffer);
        if (!(objE instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new A.a(objE2, (String) objE);
    }

    @Override // U.l
    public final Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objE = o.f442a.e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objE;
        }
        o oVar = o.f442a;
        Object objE2 = oVar.e(byteBuffer);
        Object objE3 = oVar.e(byteBuffer);
        Object objE4 = oVar.e(byteBuffer);
        if ((objE2 instanceof String) && ((objE3 == null || (objE3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new g((String) objE2, (String) objE3, objE4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}
