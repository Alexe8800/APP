package p025y;

import C0.z;
import o0.l;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1281a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1282c;

    public h(Object obj, int i2, a aVar) {
        p0.h.e(obj, "value");
        z.f("verificationMode", i2);
        this.f1281a = obj;
        this.b = i2;
        this.f1282c = aVar;
    }

    @Override // p025y.g
    public final Object a() {
        return this.f1281a;
    }

    @Override // p025y.g
    public final g d(String str, l lVar) {
        Object obj = this.f1281a;
        return ((Boolean) lVar.h(obj)).booleanValue() ? this : new f(obj, str, this.f1282c, this.b);
    }
}
