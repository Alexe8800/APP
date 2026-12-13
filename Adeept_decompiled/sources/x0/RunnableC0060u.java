package x0;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: x0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0060u extends C implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final RunnableC0060u f1266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f1267k;

    static {
        Long l2;
        RunnableC0060u runnableC0060u = new RunnableC0060u();
        f1266j = runnableC0060u;
        runnableC0060u.k(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f1267k = timeUnit.toNanos(l2.longValue());
    }

    @Override // x0.D
    public final Thread j() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // x0.C, x0.D
    public final void m() {
        debugStatus = 4;
        super.m();
    }

    @Override // x0.C
    public final void n(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n(runnable);
    }

    public final synchronized void r() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            C.f1210g.set(this, null);
            C.f1211h.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0.f1234a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 == 2 || i2 == 3) {
                    _thread = null;
                    r();
                    if (p()) {
                        return;
                    }
                    j();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jQ = q();
                    if (jQ == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = f1267k + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            r();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        if (jQ > j3) {
                            jQ = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jQ > 0) {
                        int i3 = debugStatus;
                        if (i3 == 2 || i3 == 3) {
                            _thread = null;
                            r();
                            if (p()) {
                                return;
                            }
                            j();
                            return;
                        }
                        LockSupport.parkNanos(this, jQ);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            r();
            if (!p()) {
                j();
            }
            throw th;
        }
    }
}
