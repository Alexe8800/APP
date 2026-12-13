package g;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Collection {
    public final /* synthetic */ Q.a b;

    public f(Q.a aVar) {
        this.b = aVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        ((a) this.b.f370d).clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return ((a) this.b.f370d).g(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return ((a) this.b.f370d).f697d == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.b, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        Q.a aVar = this.b;
        int iG = ((a) aVar.f370d).g(obj);
        if (iG < 0) {
            return false;
        }
        aVar.b(iG);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        Q.a aVar = this.b;
        int i2 = ((a) aVar.f370d).f697d;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (collection.contains(aVar.a(i3, 1))) {
                aVar.b(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        Q.a aVar = this.b;
        int i2 = ((a) aVar.f370d).f697d;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < i2) {
            if (!collection.contains(aVar.a(i3, 1))) {
                aVar.b(i3);
                i3--;
                i2--;
                z2 = true;
            }
            i3++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final int size() {
        return ((a) this.b.f370d).f697d;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        Q.a aVar = this.b;
        int i2 = ((a) aVar.f370d).f697d;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = aVar.a(i3, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.b.f(objArr, 1);
    }
}
