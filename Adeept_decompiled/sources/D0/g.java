package D0;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import x0.E;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f150d;

    @Override // x0.AbstractC0056p
    public final void c(g0.i iVar, Runnable runnable) {
        b bVar = this.f150d;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f136i;
        bVar.b(runnable, k.f159g, false);
    }
}
