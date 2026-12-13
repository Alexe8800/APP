package D0;

import x0.AbstractC0059t;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f153d;

    public j(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.f153d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f153d.run();
        } finally {
            this.f151c.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f153d;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0059t.a(runnable));
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.f151c);
        sb.append(']');
        return sb.toString();
    }
}
