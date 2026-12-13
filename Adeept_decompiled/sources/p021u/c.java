package p021u;

import android.os.Parcel;
import android.util.SparseIntArray;
import g.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f1184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f1185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1191k;

    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new a(), new a(), new a());
    }

    @Override // p021u.b
    public final c a() {
        Parcel parcel = this.f1185e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f1190j;
        if (i2 == this.f1186f) {
            i2 = this.f1187g;
        }
        return new c(parcel, iDataPosition, i2, this.f1188h + "  ", this.f1182a, this.b, this.f1183c);
    }

    @Override // p021u.b
    public final boolean e(int i2) {
        while (this.f1190j < this.f1187g) {
            int i3 = this.f1191k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f1190j;
            Parcel parcel = this.f1185e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f1191k = parcel.readInt();
            this.f1190j += i5;
        }
        return this.f1191k == i2;
    }

    @Override // p021u.b
    public final void h(int i2) {
        int i3 = this.f1189i;
        SparseIntArray sparseIntArray = this.f1184d;
        Parcel parcel = this.f1185e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f1189i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public c(Parcel parcel, int i2, int i3, String str, a aVar, a aVar2, a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f1184d = new SparseIntArray();
        this.f1189i = -1;
        this.f1191k = -1;
        this.f1185e = parcel;
        this.f1186f = i2;
        this.f1187g = i3;
        this.f1190j = i2;
        this.f1188h = str;
    }
}
