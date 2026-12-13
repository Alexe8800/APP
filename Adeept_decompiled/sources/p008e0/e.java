package p008e0;

import java.io.Serializable;
import o0.a;
import p0.h;
import p0.i;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Serializable {
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f673c = f.f675a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f674d = this;

    /* JADX WARN: Multi-variable type inference failed */
    public e(a aVar) {
        this.b = (i) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, o0.a, p0.i] */
    public final Object a() {
        Object objA;
        Object obj = this.f673c;
        f fVar = f.f675a;
        if (obj != fVar) {
            return obj;
        }
        synchronized (this.f674d) {
            objA = this.f673c;
            if (objA == fVar) {
                ?? r1 = this.b;
                h.b(r1);
                objA = r1.a();
                this.f673c = objA;
                this.b = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f673c != f.f675a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
