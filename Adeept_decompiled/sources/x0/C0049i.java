package x0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: x0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0049i extends M implements InterfaceC0048h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f1245f;

    public C0049i(T t2) {
        this.f1245f = t2;
    }

    @Override // x0.InterfaceC0048h
    public final boolean g(Throwable th) {
        T tN = n();
        if (th instanceof CancellationException) {
            return true;
        }
        return tN.o(th) && tN.w();
    }

    @Override // o0.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return p008e0.g.f676a;
    }

    @Override // x0.O
    public final void o(Throwable th) {
        this.f1245f.o(n());
    }
}
