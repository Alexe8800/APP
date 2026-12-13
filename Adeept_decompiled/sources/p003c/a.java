package p003c;

import C0.x;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends E0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f665a;

    public a(int i2) {
        this.f665a = i2;
        if (i2 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    public final Intent C(Activity activity, x xVar) {
        h.e(activity, "context");
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = i2 >= 33 || (i2 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2);
        int i3 = this.f665a;
        if (z2) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(p000a.a.k((e) xVar.f115c));
            if (i3 > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", i3);
            return intent;
        }
        if (p000a.a.j(activity) != null) {
            ResolveInfo resolveInfoJ = p000a.a.j(activity);
            if (resolveInfoJ == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = resolveInfoJ.activityInfo;
            Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent2.setType(p000a.a.k((e) xVar.f115c));
            intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", i3);
            return intent2;
        }
        if (p000a.a.h(activity) != null) {
            ResolveInfo resolveInfoH = p000a.a.h(activity);
            if (resolveInfoH == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo2 = resolveInfoH.activityInfo;
            Intent intent3 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
            intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
            intent3.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", i3);
            return intent3;
        }
        Intent intent4 = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent4.setType(p000a.a.k((e) xVar.f115c));
        intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        if (intent4.getType() != null) {
            return intent4;
        }
        intent4.setType("*/*");
        intent4.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        return intent4;
    }
}
