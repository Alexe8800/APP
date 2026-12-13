package x0;

import C0.AbstractC0002c;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E implements InterfaceC0062w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f1216d;

    public F(Executor executor) {
        Method method;
        this.f1216d = executor;
        Method method2 = AbstractC0002c.f81a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC0002c.f81a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // x0.AbstractC0056p
    public final void c(g0.i iVar, Runnable runnable) {
        try {
            this.f1216d.execute(runnable);
        } catch (RejectedExecutionException e2) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e2);
            K k2 = (K) iVar.h(C0057q.f1257c);
            if (k2 != null) {
                k2.a(cancellationException);
            }
            AbstractC0064y.b.c(iVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f1216d;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof F) && ((F) obj).f1216d == this.f1216d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1216d);
    }

    @Override // x0.AbstractC0056p
    public final String toString() {
        return this.f1216d.toString();
    }
}
