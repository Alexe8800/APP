package g0;

import java.io.Serializable;
import o0.p;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {
    public static final j b = new j();

    @Override // g0.i
    public final i d(i iVar) {
        p0.h.e(iVar, "context");
        return iVar;
    }

    @Override // g0.i
    public final i f(h hVar) {
        p0.h.e(hVar, "key");
        return this;
    }

    @Override // g0.i
    public final g h(h hVar) {
        p0.h.e(hVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // g0.i
    public final Object e(Object obj, p pVar) {
        return obj;
    }
}
