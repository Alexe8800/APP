package A0;

import B.k;
import C0.u;
import g0.j;
import java.util.ArrayList;
import p0.n;
import x0.AbstractC0059t;
import x0.C0051k;
import x0.H;
import x0.I;
import z0.p;
import z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public final g0.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f10e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f11f;

    public b(k kVar, g0.i iVar, int i2, int i3) {
        this.b = iVar;
        this.f8c = i2;
        this.f9d = i3;
        this.f10e = kVar;
        this.f11f = kVar;
    }

    @Override // A0.c
    public Object a(d dVar, g0.d dVar2) throws Throwable {
        Object c0051k;
        Object objC;
        H h2;
        B0.c cVar = new B0.c(dVar, this, null);
        g0.i iVar = ((i0.b) dVar2).f729c;
        p0.h.b(iVar);
        u uVar = new u(iVar, (i0.f) dVar2);
        try {
            n.a(2, cVar);
            c0051k = cVar.d(uVar, uVar);
        } catch (Throwable th) {
            c0051k = new C0051k(th, false);
        }
        h0.a aVar = h0.a.b;
        if (c0051k == aVar || (objC = uVar.C(c0051k)) == AbstractC0059t.f1260d) {
            objC = aVar;
        } else {
            if (objC instanceof C0051k) {
                throw ((C0051k) objC).f1249a;
            }
            I i2 = objC instanceof I ? (I) objC : null;
            if (i2 != null && (h2 = i2.f1217a) != null) {
                objC = h2;
            }
        }
        return objC == aVar ? objC : p008e0.g.f676a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(q qVar, g0.d dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i2 = aVar.f7h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f7h = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, (i0.b) dVar);
            }
        } else {
            aVar = new a(this, (i0.b) dVar);
        }
        Object obj = aVar.f5f;
        h0.a aVar2 = h0.a.b;
        int i3 = aVar.f7h;
        p008e0.g gVar = p008e0.g.f676a;
        if (i3 == 0) {
            E0.a.x(obj);
            aVar.f4e = qVar;
            aVar.f7h = 1;
            Object objD = this.f10e.d(qVar, aVar);
            if (objD != aVar2) {
                objD = gVar;
            }
            if (objD == aVar2) {
                return aVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = aVar.f4e;
            E0.a.x(obj);
        }
        if (((p) qVar).f1335e.p()) {
            return gVar;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    public final String c() {
        String str;
        ArrayList arrayList = new ArrayList(4);
        j jVar = j.b;
        g0.i iVar = this.b;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f8c;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        int i3 = this.f9d;
        if (i3 != 1) {
            if (i3 == 1) {
                str = "SUSPEND";
            } else if (i3 != 2) {
                str = i3 != 3 ? "null" : "DROP_LATEST";
            } else {
                str = "DROP_OLDEST";
            }
            arrayList.add("onBufferOverflow=".concat(str));
        }
        return getClass().getSimpleName() + '[' + f0.e.D(arrayList, null, null, null, 62) + ']';
    }

    public final String toString() {
        return "block[" + this.f10e + "] -> " + c();
    }
}
