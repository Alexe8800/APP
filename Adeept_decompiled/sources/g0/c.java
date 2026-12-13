package g0;

import java.io.Serializable;
import o0.p;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f711c;

    public c(g gVar, i iVar) {
        p0.h.e(iVar, "left");
        this.b = iVar;
        this.f711c = gVar;
    }

    @Override // g0.i
    public final i d(i iVar) {
        return E0.a.q(this, iVar);
    }

    @Override // g0.i
    public final Object e(Object obj, p pVar) {
        return pVar.d(this.b.e(obj, pVar), this.f711c);
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i2 = 2;
            c cVar2 = cVar;
            int i3 = 2;
            while (true) {
                i iVar = cVar2.b;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i3++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.b;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 != i2) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                g gVar = cVar4.f711c;
                if (!p0.h.a(cVar.h(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = cVar4.b;
                if (!(iVar3 instanceof c)) {
                    p0.h.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar3;
                    zA = p0.h.a(cVar.h(gVar2.getKey()), gVar2);
                    break;
                }
                cVar4 = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // g0.i
    public final i f(h hVar) {
        p0.h.e(hVar, "key");
        g gVar = this.f711c;
        g gVarH = gVar.h(hVar);
        i iVar = this.b;
        if (gVarH != null) {
            return iVar;
        }
        i iVarF = iVar.f(hVar);
        if (iVarF == iVar) {
            return this;
        }
        return iVarF == j.b ? gVar : new c(gVar, iVarF);
    }

    @Override // g0.i
    public final g h(h hVar) {
        p0.h.e(hVar, "key");
        c cVar = this;
        while (true) {
            g gVarH = cVar.f711c.h(hVar);
            if (gVarH != null) {
                return gVarH;
            }
            i iVar = cVar.b;
            if (!(iVar instanceof c)) {
                return iVar.h(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final int hashCode() {
        return this.f711c.hashCode() + this.b.hashCode();
    }

    public final String toString() {
        return "[" + ((String) e("", b.f708d)) + ']';
    }
}
