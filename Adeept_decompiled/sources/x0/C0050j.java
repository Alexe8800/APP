package x0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: x0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0050j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1246a;
    public final o0.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f1248d;

    public C0050j(Object obj, o0.l lVar, Object obj2, Throwable th) {
        this.f1246a = obj;
        this.b = lVar;
        this.f1247c = obj2;
        this.f1248d = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0050j)) {
            return false;
        }
        C0050j c0050j = (C0050j) obj;
        return p0.h.a(this.f1246a, c0050j.f1246a) && p0.h.a(null, null) && p0.h.a(this.b, c0050j.b) && p0.h.a(this.f1247c, c0050j.f1247c) && p0.h.a(this.f1248d, c0050j.f1248d);
    }

    public final int hashCode() {
        Object obj = this.f1246a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 961;
        o0.l lVar = this.b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f1247c;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f1248d;
        return iHashCode3 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f1246a + ", cancelHandler=null, onCancellation=" + this.b + ", idempotentResume=" + this.f1247c + ", cancelCause=" + this.f1248d + ')';
    }

    public /* synthetic */ C0050j(Object obj, o0.l lVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 4) != 0 ? null : lVar, (Object) null, (i2 & 16) != 0 ? null : cancellationException);
    }
}
