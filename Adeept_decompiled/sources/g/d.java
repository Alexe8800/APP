package g;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Set {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.a f704c;

    public /* synthetic */ d(Q.a aVar, int i2) {
        this.b = i2;
        this.f704c = aVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.b) {
            case 0:
                Q.a aVar = this.f704c;
                int i2 = ((a) aVar.f370d).f697d;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ((a) aVar.f370d).put(entry.getKey(), entry.getValue());
                }
                return i2 != ((a) aVar.f370d).f697d;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.b) {
            case 0:
                ((a) this.f704c.f370d).clear();
                break;
            default:
                ((a) this.f704c.f370d).clear();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Q.a aVar = this.f704c;
                int iE = ((a) aVar.f370d).e(key);
                if (iE < 0) {
                    return false;
                }
                Object objA = aVar.a(iE, 1);
                Object value = entry.getValue();
                return objA == value || (objA != null && objA.equals(value));
            default:
                return ((a) this.f704c.f370d).e(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                a aVar = (a) this.f704c.f370d;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!aVar.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Q.a.c(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.b) {
            case 0:
                Q.a aVar = this.f704c;
                int iHashCode = 0;
                for (int i2 = ((a) aVar.f370d).f697d - 1; i2 >= 0; i2--) {
                    Object objA = aVar.a(i2, 0);
                    Object objA2 = aVar.a(i2, 1);
                    iHashCode += (objA == null ? 0 : objA.hashCode()) ^ (objA2 == null ? 0 : objA2.hashCode());
                }
                return iHashCode;
            default:
                Q.a aVar2 = this.f704c;
                int iHashCode2 = 0;
                for (int i3 = ((a) aVar2.f370d).f697d - 1; i3 >= 0; i3--) {
                    Object objA3 = aVar2.a(i3, 0);
                    iHashCode2 += objA3 == null ? 0 : objA3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.b) {
            case 0:
                return ((a) this.f704c.f370d).f697d == 0;
            default:
                return ((a) this.f704c.f370d).f697d == 0;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new e(this.f704c);
            default:
                return new c(this.f704c, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Q.a aVar = this.f704c;
                int iE = ((a) aVar.f370d).e(obj);
                if (iE < 0) {
                    return false;
                }
                aVar.b(iE);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                a aVar = (a) this.f704c.f370d;
                int size = aVar.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    aVar.remove(it.next());
                }
                return size != aVar.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                a aVar = (a) this.f704c.f370d;
                int size = aVar.size();
                Iterator it = aVar.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != aVar.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.b) {
            case 0:
                break;
        }
        return ((a) this.f704c.f370d).f697d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Q.a aVar = this.f704c;
                int i2 = ((a) aVar.f370d).f697d;
                Object[] objArr = new Object[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    objArr[i3] = aVar.a(i3, 0);
                }
                return objArr;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f704c.f(objArr, 0);
        }
    }
}
