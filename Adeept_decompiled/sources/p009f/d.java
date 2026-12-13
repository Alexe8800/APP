package p009f;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f686c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f687d;

    public d(a aVar) {
        this.f687d = aVar;
    }

    @Override // p009f.e
    public final void a(c cVar) {
        c cVar2 = this.b;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f685e;
            this.b = cVar3;
            this.f686c = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f686c) {
            return this.f687d.b != null;
        }
        c cVar = this.b;
        return (cVar == null || cVar.f684d == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f686c) {
            this.f686c = false;
            this.b = this.f687d.b;
        } else {
            c cVar = this.b;
            this.b = cVar != null ? cVar.f684d : null;
        }
        return this.b;
    }
}
