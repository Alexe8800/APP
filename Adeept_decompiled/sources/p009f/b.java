package p009f;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f682d;

    public b(c cVar, c cVar2, int i2) {
        this.f682d = i2;
        this.b = cVar2;
        this.f681c = cVar;
    }

    @Override // p009f.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.b == cVar && cVar == this.f681c) {
            this.f681c = null;
            this.b = null;
        }
        c cVar3 = this.b;
        if (cVar3 == cVar) {
            switch (this.f682d) {
                case 0:
                    cVar2 = cVar3.f685e;
                    break;
                default:
                    cVar2 = cVar3.f684d;
                    break;
            }
            this.b = cVar2;
        }
        c cVar4 = this.f681c;
        if (cVar4 == cVar) {
            c cVar5 = this.b;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f681c = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f682d) {
            case 0:
                return cVar.f684d;
            default:
                return cVar.f685e;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f681c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f681c;
        c cVar2 = this.b;
        this.f681c = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
