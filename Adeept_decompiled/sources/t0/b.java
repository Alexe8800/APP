package t0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, q0.a {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1181e;

    public b(int i2, int i3, int i4) {
        this.b = i4;
        this.f1179c = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f1180d = z2;
        this.f1181e = z2 ? i2 : i3;
    }

    public final int a() {
        int i2 = this.f1181e;
        if (i2 != this.f1179c) {
            this.f1181e = this.b + i2;
        } else {
            if (!this.f1180d) {
                throw new NoSuchElementException();
            }
            this.f1180d = false;
        }
        return i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1180d;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
