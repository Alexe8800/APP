package C0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import x0.W;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends AbstractC0003d implements W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f112d = AtomicIntegerFieldUpdater.newUpdater(v.class, "cleanedAndPointers");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f113c;
    private volatile int cleanedAndPointers;

    public v(long j2, z0.k kVar, int i2) {
        super(kVar);
        this.f113c = j2;
        this.cleanedAndPointers = i2 << 16;
    }

    @Override // C0.AbstractC0003d
    public final boolean c() {
        return f112d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f112d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i2, g0.i iVar);

    public final void h() {
        if (f112d.incrementAndGet(this) == z0.e.b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f112d;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 65536 + i2));
        return true;
    }
}
