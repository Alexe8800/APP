package p002b0;

import A.a;
import o0.l;
import p0.i;
import p008e0.c;
import p008e0.d;
import p008e0.g;

/* JADX INFO: renamed from: b0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0040z extends i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0040z(a aVar, int i2) {
        super(1);
        this.f663c = i2;
        this.f664d = aVar;
    }

    @Override // o0.l
    public final Object h(Object obj) {
        switch (this.f663c) {
            case 0:
                Object obj2 = ((d) obj).b;
                Throwable thA = d.a(obj2);
                a aVar = this.f664d;
                if (thA != null) {
                    aVar.b(p000a.a.b(thA));
                } else {
                    if (obj2 instanceof c) {
                        obj2 = null;
                    }
                    aVar.b(E0.a.p((Boolean) obj2));
                }
                break;
            default:
                Object obj3 = ((d) obj).b;
                Throwable thA2 = d.a(obj3);
                a aVar2 = this.f664d;
                if (thA2 != null) {
                    aVar2.b(p000a.a.b(thA2));
                } else {
                    if (obj3 instanceof c) {
                        obj3 = null;
                    }
                    aVar2.b(E0.a.p((String) obj3));
                }
                break;
        }
        return g.f676a;
    }
}
