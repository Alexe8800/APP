package p010h;

import E0.a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    @Override // E0.a
    public final boolean a(g gVar, c cVar) {
        c cVar2 = c.b;
        synchronized (gVar) {
            try {
                if (gVar.b != cVar) {
                    return false;
                }
                gVar.b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E0.a
    public final boolean b(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f725a != obj) {
                    return false;
                }
                gVar.f725a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E0.a
    public final boolean c(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f726c != fVar) {
                    return false;
                }
                gVar.f726c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E0.a
    public final void r(f fVar, f fVar2) {
        fVar.b = fVar2;
    }

    @Override // E0.a
    public final void s(f fVar, Thread thread) {
        fVar.f720a = thread;
    }
}
