package C0;

import java.lang.reflect.InvocationTargetException;
import x0.AbstractC0059t;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p0.i implements o0.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0.l f107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0.i f109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o0.l lVar, Object obj, g0.i iVar) {
        super(1);
        this.f107c = lVar;
        this.f108d = obj;
        this.f109e = iVar;
    }

    @Override // o0.l
    public final Object h(Object obj) throws IllegalAccessException, InvocationTargetException {
        D dA = AbstractC0000a.a(this.f107c, this.f108d, null);
        if (dA != null) {
            AbstractC0059t.c(this.f109e, dA);
        }
        return p008e0.g.f676a;
    }
}
