package g;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, Map.Entry {
    public int b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.a f707e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f706d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f705c = -1;

    public e(Q.a aVar) {
        this.f707e = aVar;
        this.b = ((a) aVar.f370d).f697d - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f706d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i2 = this.f705c;
        Q.a aVar = this.f707e;
        Object objA = aVar.a(i2, 0);
        if (key != objA && (key == null || !key.equals(objA))) {
            return false;
        }
        Object value = entry.getValue();
        Object objA2 = aVar.a(this.f705c, 1);
        return value == objA2 || (value != null && value.equals(objA2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f706d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f707e.a(this.f705c, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f706d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f707e.a(this.f705c, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f705c < this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f706d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = this.f705c;
        Q.a aVar = this.f707e;
        Object objA = aVar.a(i2, 0);
        Object objA2 = aVar.a(this.f705c, 1);
        return (objA == null ? 0 : objA.hashCode()) ^ (objA2 != null ? objA2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f705c++;
        this.f706d = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f706d) {
            throw new IllegalStateException();
        }
        this.f707e.b(this.f705c);
        this.f705c--;
        this.b--;
        this.f706d = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!this.f706d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = (this.f705c << 1) + 1;
        Object[] objArr = ((a) this.f707e.f370d).f696c;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
