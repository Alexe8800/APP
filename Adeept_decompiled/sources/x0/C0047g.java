package x0;

import C0.AbstractC0000a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: x0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047g extends M {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0045e f1244f;

    public C0047g(C0045e c0045e) {
        this.f1244f = c0045e;
    }

    @Override // o0.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return p008e0.g.f676a;
    }

    @Override // x0.O
    public final void o(Throwable th) {
        T tN = n();
        C0045e c0045e = this.f1244f;
        c0045e.getClass();
        CancellationException cancellationExceptionV = tN.v();
        if (c0045e.s()) {
            g0.d dVar = c0045e.f1241e;
            p0.h.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C0.h hVar = (C0.h) dVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0.h.f84i;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                C0.x xVar = AbstractC0000a.f77d;
                if (p0.h.a(obj, xVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, xVar, cancellationExceptionV)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != xVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar) == obj);
                }
            }
        }
        c0045e.m(cancellationExceptionV);
        if (c0045e.s()) {
            return;
        }
        c0045e.n();
    }
}
