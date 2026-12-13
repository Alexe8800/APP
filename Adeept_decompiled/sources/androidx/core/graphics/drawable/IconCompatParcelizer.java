package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p021u.b;
import p021u.c;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(b bVar) {
        IconCompat iconCompat = new IconCompat();
        int i2 = iconCompat.f503a;
        if (bVar.e(1)) {
            i2 = ((c) bVar).f1185e.readInt();
        }
        iconCompat.f503a = i2;
        byte[] bArr = iconCompat.f504c;
        if (bVar.e(2)) {
            Parcel parcel = ((c) bVar).f1185e;
            int i3 = parcel.readInt();
            if (i3 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i3];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f504c = bArr;
        iconCompat.f505d = bVar.f(iconCompat.f505d, 3);
        int i4 = iconCompat.f506e;
        if (bVar.e(4)) {
            i4 = ((c) bVar).f1185e.readInt();
        }
        iconCompat.f506e = i4;
        int i5 = iconCompat.f507f;
        if (bVar.e(5)) {
            i5 = ((c) bVar).f1185e.readInt();
        }
        iconCompat.f507f = i5;
        iconCompat.f508g = (ColorStateList) bVar.f(iconCompat.f508g, 6);
        String string = iconCompat.f510i;
        if (bVar.e(7)) {
            string = ((c) bVar).f1185e.readString();
        }
        iconCompat.f510i = string;
        String string2 = iconCompat.f511j;
        if (bVar.e(8)) {
            string2 = ((c) bVar).f1185e.readString();
        }
        iconCompat.f511j = string2;
        iconCompat.f509h = PorterDuff.Mode.valueOf(iconCompat.f510i);
        switch (iconCompat.f503a) {
            case -1:
                Parcelable parcelable = iconCompat.f505d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f505d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f504c;
                    iconCompat.b = bArr3;
                    iconCompat.f503a = 3;
                    iconCompat.f506e = 0;
                    iconCompat.f507f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f504c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.f503a == 2 && iconCompat.f511j == null) {
                    iconCompat.f511j = str.split(":", -1)[0];
                }
                return iconCompat;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                iconCompat.b = iconCompat.f504c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f510i = iconCompat.f509h.name();
        switch (iconCompat.f503a) {
            case -1:
                iconCompat.f505d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.f505d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.f504c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                iconCompat.f504c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.f504c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f503a;
        if (-1 != i2) {
            bVar.h(1);
            ((c) bVar).f1185e.writeInt(i2);
        }
        byte[] bArr = iconCompat.f504c;
        if (bArr != null) {
            bVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((c) bVar).f1185e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f505d;
        if (parcelable != null) {
            bVar.h(3);
            ((c) bVar).f1185e.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f506e;
        if (i3 != 0) {
            bVar.h(4);
            ((c) bVar).f1185e.writeInt(i3);
        }
        int i4 = iconCompat.f507f;
        if (i4 != 0) {
            bVar.h(5);
            ((c) bVar).f1185e.writeInt(i4);
        }
        ColorStateList colorStateList = iconCompat.f508g;
        if (colorStateList != null) {
            bVar.h(6);
            ((c) bVar).f1185e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f510i;
        if (str != null) {
            bVar.h(7);
            ((c) bVar).f1185e.writeString(str);
        }
        String str2 = iconCompat.f511j;
        if (str2 != null) {
            bVar.h(8);
            ((c) bVar).f1185e.writeString(str2);
        }
    }
}
