package p013k;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f1025e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1026a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1028d;

    public b(int i2, int i3, int i4, int i5) {
        this.f1026a = i2;
        this.b = i3;
        this.f1027c = i4;
        this.f1028d = i5;
    }

    public static b a(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f1025e : new b(i2, i3, i4, i5);
    }

    public final Insets b() {
        return a.a(this.f1026a, this.b, this.f1027c, this.f1028d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1028d == bVar.f1028d && this.f1026a == bVar.f1026a && this.f1027c == bVar.f1027c && this.b == bVar.b;
    }

    public final int hashCode() {
        return (((((this.f1026a * 31) + this.b) * 31) + this.f1027c) * 31) + this.f1028d;
    }

    public final String toString() {
        return "Insets{left=" + this.f1026a + ", top=" + this.b + ", right=" + this.f1027c + ", bottom=" + this.f1028d + '}';
    }
}
