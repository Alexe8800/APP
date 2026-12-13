package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p021u.a;
import p021u.c;
import p021u.d;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f540a;

    public ParcelImpl(Parcel parcel) {
        this.f540a = new c(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        new c(parcel).i(this.f540a);
    }
}
