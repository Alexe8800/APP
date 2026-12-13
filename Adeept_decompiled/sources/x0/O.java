package x0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class O extends C0.l implements InterfaceC0065z, H, o0.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f1221e;

    @Override // x0.H
    public final boolean b() {
        return true;
    }

    @Override // x0.H
    public final U c() {
        return null;
    }

    @Override // x0.InterfaceC0065z
    public final void e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        T tN = n();
        while (true) {
            Object objY = tN.y();
            if (objY instanceof O) {
                if (objY != this) {
                    return;
                }
                A a2 = AbstractC0059t.f1265i;
                do {
                    atomicReferenceFieldUpdater2 = T.b;
                    if (atomicReferenceFieldUpdater2.compareAndSet(tN, objY, a2)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(tN) == objY);
            } else {
                if (!(objY instanceof H) || ((H) objY).c() == null) {
                    return;
                }
                while (true) {
                    Object objK = k();
                    if (objK instanceof C0.s) {
                        C0.l lVar = ((C0.s) objK).f110a;
                        return;
                    }
                    if (objK == this) {
                        return;
                    }
                    p0.h.c(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    C0.l lVar2 = (C0.l) objK;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C0.l.f97d;
                    C0.s sVar = (C0.s) atomicReferenceFieldUpdater3.get(lVar2);
                    if (sVar == null) {
                        sVar = new C0.s(lVar2);
                        atomicReferenceFieldUpdater3.lazySet(lVar2, sVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = C0.l.b;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objK, sVar)) {
                            lVar2.i();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objK);
                }
            }
        }
    }

    public final T n() {
        T t2 = this.f1221e;
        if (t2 != null) {
            return t2;
        }
        p0.h.g("job");
        throw null;
    }

    public abstract void o(Throwable th);

    @Override // C0.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0059t.a(this) + "[job@" + AbstractC0059t.a(n()) + ']';
    }
}
