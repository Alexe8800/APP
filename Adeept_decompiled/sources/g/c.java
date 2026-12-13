package g;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f702e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.a f703f;

    public c(Q.a aVar, int i2) {
        this.f703f = aVar;
        this.b = i2;
        this.f700c = ((a) aVar.f370d).f697d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f701d < this.f700c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = this.f703f.a(this.f701d, this.b);
        this.f701d++;
        this.f702e = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f702e) {
            throw new IllegalStateException();
        }
        int i2 = this.f701d - 1;
        this.f701d = i2;
        this.f700c--;
        this.f702e = false;
        this.f703f.b(i2);
    }
}
