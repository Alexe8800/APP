package M;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f335a;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f336c = new AtomicBoolean(false);

    public i(ExecutorService executorService) {
        this.f335a = executorService;
    }

    @Override // M.e
    public final void a(c cVar) {
        this.b.add(cVar);
        this.f335a.execute(new h(this, 0));
    }

    public final void b() {
        ExecutorService executorService = this.f335a;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.b;
        AtomicBoolean atomicBoolean = this.f336c;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable != null) {
                    runnable.run();
                }
            } finally {
                atomicBoolean.set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    executorService.execute(new h(this, 1));
                }
            }
        }
    }
}
