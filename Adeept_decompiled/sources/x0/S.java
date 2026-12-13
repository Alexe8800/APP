package x0;

import C0.AbstractC0000a;
import C0.AbstractC0001b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC0001b {
    public final O b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U f1229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f1230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H f1231e;

    public S(O o2, T t2, H h2) {
        this.f1230d = t2;
        this.f1231e = h2;
        this.b = o2;
    }

    @Override // C0.AbstractC0001b
    public final void b(Object obj, Object obj2) {
        C0.l lVar = (C0.l) obj;
        boolean z2 = obj2 == null;
        C0.l lVar2 = this.b;
        C0.l lVar3 = z2 ? lVar2 : this.f1229c;
        if (lVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.l.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, this, lVar3)) {
                if (atomicReferenceFieldUpdater.get(lVar) != this) {
                    return;
                }
            }
            if (z2) {
                C0.l lVar4 = this.f1229c;
                p0.h.b(lVar4);
                lVar2.j(lVar4);
            }
        }
    }

    @Override // C0.AbstractC0001b
    public final C0.x c(Object obj) {
        if (this.f1230d.y() == this.f1231e) {
            return null;
        }
        return AbstractC0000a.f78e;
    }
}
