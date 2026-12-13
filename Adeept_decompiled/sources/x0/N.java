package x0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class N extends T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(K k2) {
        super(true);
        boolean z2 = true;
        B(k2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T.f1232c;
        InterfaceC0048h interfaceC0048h = (InterfaceC0048h) atomicReferenceFieldUpdater.get(this);
        C0049i c0049i = interfaceC0048h instanceof C0049i ? (C0049i) interfaceC0048h : null;
        if (c0049i == null) {
            z2 = false;
            break;
        }
        T tN = c0049i.n();
        while (!tN.w()) {
            InterfaceC0048h interfaceC0048h2 = (InterfaceC0048h) atomicReferenceFieldUpdater.get(tN);
            C0049i c0049i2 = interfaceC0048h2 instanceof C0049i ? (C0049i) interfaceC0048h2 : null;
            if (c0049i2 == null) {
                z2 = false;
                break;
            }
            tN = c0049i2.n();
        }
        this.f1220d = z2;
    }

    @Override // x0.T
    public final boolean w() {
        return this.f1220d;
    }
}
