package B;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f45a = new g();
    public static final p008e0.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f46c;

    static {
        p0.l.a(h.class).b();
        b = new p008e0.e(f.f44c);
        f46c = a.f30a;
    }

    public static b a(Context context) {
        p0.h.e(context, "context");
        C.a aVar = (C.a) b.a();
        if (aVar == null) {
            E.l lVar = E.l.f182c;
            if (E.l.f182c == null) {
                ReentrantLock reentrantLock = E.l.f183d;
                reentrantLock.lock();
                try {
                    if (E.l.f182c == null) {
                        E.j jVar = null;
                        try {
                            p025y.i iVarC = E.g.c();
                            if (iVarC != null) {
                                p025y.i iVar = p025y.i.f1283g;
                                p0.h.e(iVar, "other");
                                Object objA = iVarC.f1287f.a();
                                p0.h.d(objA, "<get-bigInteger>(...)");
                                Object objA2 = iVar.f1287f.a();
                                p0.h.d(objA2, "<get-bigInteger>(...)");
                                if (((BigInteger) objA).compareTo((BigInteger) objA2) >= 0) {
                                    E.j jVar2 = new E.j(context);
                                    if (jVar2.i()) {
                                        jVar = jVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        E.l.f182c = new E.l(jVar);
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            aVar = E.l.f182c;
            p0.h.b(aVar);
        }
        int i2 = q.b;
        b bVar = new b(aVar);
        f46c.getClass();
        return bVar;
    }
}
