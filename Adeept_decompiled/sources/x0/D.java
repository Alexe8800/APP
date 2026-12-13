package x0;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends AbstractC0056p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f0.c f1215f;

    public final void i() {
        long j2 = this.f1213d - 4294967296L;
        this.f1213d = j2;
        if (j2 <= 0 && this.f1214e) {
            m();
        }
    }

    public abstract Thread j();

    public final void k(boolean z2) {
        this.f1213d = (z2 ? 4294967296L : 1L) + this.f1213d;
        if (z2) {
            return;
        }
        this.f1214e = true;
    }

    public final boolean l() throws IllegalAccessException, InvocationTargetException {
        f0.c cVar = this.f1215f;
        if (cVar == null) {
            return false;
        }
        AbstractC0063x abstractC0063x = (AbstractC0063x) (cVar.isEmpty() ? null : cVar.removeFirst());
        if (abstractC0063x == null) {
            return false;
        }
        abstractC0063x.run();
        return true;
    }

    public abstract void m();
}
