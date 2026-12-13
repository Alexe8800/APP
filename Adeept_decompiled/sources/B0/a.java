package B0;

import A0.i;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public b[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60d;

    public final void c(i iVar) {
        synchronized (this) {
            try {
                int i2 = this.f59c - 1;
                this.f59c = i2;
                if (i2 == 0) {
                    this.f60d = 0;
                }
                h.c(iVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                i.f29a.set(iVar, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
