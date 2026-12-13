package p002b0;

import o0.l;
import p0.i;
import p008e0.d;
import p008e0.g;
import x0.C0045e;

/* JADX INFO: loaded from: classes.dex */
public final class L extends i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f561d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(int i2, Object obj) {
        super(1);
        this.f560c = i2;
        this.f561d = obj;
    }

    @Override // o0.l
    public final Object h(Object obj) {
        switch (this.f560c) {
            case 0:
                ((l) this.f561d).h(new M(((d) obj).b));
                return g.f676a;
            default:
                g gVar = g.f676a;
                ((C0045e) this.f561d).c(gVar);
                return gVar;
        }
    }
}
