package x0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: x0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046f extends C0051k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1243c = AtomicIntegerFieldUpdater.newUpdater(C0046f.class, "_resumed");
    private volatile int _resumed;

    public C0046f(C0045e c0045e, Throwable th, boolean z2) {
        super(th, z2);
        this._resumed = 0;
    }
}
