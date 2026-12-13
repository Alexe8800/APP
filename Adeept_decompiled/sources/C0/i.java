package C0;

import x0.AbstractC0059t;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {
    public Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f89c;

    public i(j jVar, Runnable runnable) {
        this.f89c = jVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar;
        int i2 = 0;
        do {
            try {
                this.b.run();
            } catch (Throwable th) {
                AbstractC0059t.c(g0.j.b, th);
            }
            jVar = this.f89c;
            Runnable runnableI = jVar.i();
            if (runnableI == null) {
                return;
            }
            this.b = runnableI;
            i2++;
        } while (i2 < 16);
        D0.l lVar = jVar.f91d;
        lVar.getClass();
        lVar.c(jVar, this);
    }
}
