package p002b0;

import p008e0.c;
import p008e0.d;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f562a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f564d;

    public M(Object obj) {
        this.f562a = obj;
        boolean z2 = obj instanceof c;
        this.b = z2 ? null : obj;
        this.f563c = d.a(obj);
        this.f564d = z2;
    }
}
