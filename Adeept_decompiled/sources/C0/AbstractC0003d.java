package C0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: C0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0003d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f82a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0003d.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0003d.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public AbstractC0003d(v vVar) {
        this._prev = vVar;
    }

    public final void a() {
        b.lazySet(this, null);
    }

    public final AbstractC0003d b() {
        Object obj = f82a.get(this);
        if (obj == AbstractC0000a.b) {
            return null;
        }
        return (AbstractC0003d) obj;
    }

    public abstract boolean c();

    public final void d() {
        AbstractC0003d abstractC0003dB;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            AbstractC0003d abstractC0003d = (AbstractC0003d) atomicReferenceFieldUpdater.get(this);
            while (abstractC0003d != null && abstractC0003d.c()) {
                abstractC0003d = (AbstractC0003d) atomicReferenceFieldUpdater.get(abstractC0003d);
            }
            AbstractC0003d abstractC0003dB2 = b();
            p0.h.b(abstractC0003dB2);
            while (abstractC0003dB2.c() && (abstractC0003dB = abstractC0003dB2.b()) != null) {
                abstractC0003dB2 = abstractC0003dB;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC0003dB2);
                AbstractC0003d abstractC0003d2 = ((AbstractC0003d) obj) == null ? null : abstractC0003d;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0003dB2, obj, abstractC0003d2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(abstractC0003dB2) != obj) {
                    }
                }
            }
            if (abstractC0003d != null) {
                f82a.set(abstractC0003d, abstractC0003dB2);
            }
            if (!abstractC0003dB2.c() || abstractC0003dB2.b() == null) {
                if (abstractC0003d == null || !abstractC0003d.c()) {
                    return;
                }
            }
        }
    }
}
