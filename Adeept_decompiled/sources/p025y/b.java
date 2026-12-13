package p025y;

import android.graphics.Rect;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1272a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1274d;

    public b(Rect rect) {
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        this.f1272a = i2;
        this.b = i3;
        this.f1273c = i4;
        this.f1274d = i5;
        if (i2 > i4) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i2 + ", right: " + i4).toString());
        }
        if (i3 <= i5) {
            return;
        }
        throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i3 + ", bottom: " + i5).toString());
    }

    public final int a() {
        return this.f1274d - this.b;
    }

    public final int b() {
        return this.f1273c - this.f1272a;
    }

    public final Rect c() {
        return new Rect(this.f1272a, this.b, this.f1273c, this.f1274d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f1272a == bVar.f1272a && this.b == bVar.b && this.f1273c == bVar.f1273c && this.f1274d == bVar.f1274d;
    }

    public final int hashCode() {
        return (((((this.f1272a * 31) + this.b) * 31) + this.f1273c) * 31) + this.f1274d;
    }

    public final String toString() {
        return b.class.getSimpleName() + " { [" + this.f1272a + ',' + this.b + ',' + this.f1273c + ',' + this.f1274d + "] }";
    }
}
