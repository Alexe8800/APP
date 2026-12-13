package p025y;

import java.math.BigInteger;
import p0.h;
import p008e0.e;
import p024x.a;
import w0.g;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f1283g;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f1287f = new e(new a(1, this));

    static {
        new i(0, 0, 0, "");
        f1283g = new i(0, 1, 0, "");
        new i(1, 0, 0, "");
    }

    public i(int i2, int i3, int i4, String str) {
        this.b = i2;
        this.f1284c = i3;
        this.f1285d = i4;
        this.f1286e = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        h.e(iVar, "other");
        Object objA = this.f1287f.a();
        h.d(objA, "<get-bigInteger>(...)");
        Object objA2 = iVar.f1287f.a();
        h.d(objA2, "<get-bigInteger>(...)");
        return ((BigInteger) objA).compareTo((BigInteger) objA2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.b == iVar.b && this.f1284c == iVar.f1284c && this.f1285d == iVar.f1285d;
    }

    public final int hashCode() {
        return ((((527 + this.b) * 31) + this.f1284c) * 31) + this.f1285d;
    }

    public final String toString() {
        String str;
        String str2 = this.f1286e;
        if (g.B(str2)) {
            str = "";
        } else {
            str = "-" + str2;
        }
        return this.b + '.' + this.f1284c + '.' + this.f1285d + str;
    }
}
