package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p014l.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f502k = PorterDuff.Mode.SRC_IN;
    public Object b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f511j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f503a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f504c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f505d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f506e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f507f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f508g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f509h = f502k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f510i = null;

    public final String toString() {
        String str;
        int iIntValue;
        int i2;
        if (this.f503a == -1) {
            return String.valueOf(this.b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f503a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f503a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f511j);
                sb.append(" id=");
                int i3 = this.f503a;
                if (i3 == -1 && (i2 = Build.VERSION.SDK_INT) >= 23) {
                    Object obj = this.b;
                    if (i2 >= 28) {
                        iIntValue = a.a(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException e2) {
                            Log.e("IconCompat", "Unable to get icon resource", e2);
                            iIntValue = 0;
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon resource", e3);
                            iIntValue = 0;
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon resource", e4);
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f506e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                sb.append(" len=");
                sb.append(this.f506e);
                if (this.f507f != 0) {
                    sb.append(" off=");
                    sb.append(this.f507f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.b);
                break;
        }
        if (this.f508g != null) {
            sb.append(" tint=");
            sb.append(this.f508g);
        }
        if (this.f509h != f502k) {
            sb.append(" mode=");
            sb.append(this.f509h);
        }
        sb.append(")");
        return sb.toString();
    }
}
