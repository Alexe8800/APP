package p003c;

import C0.x;
import E0.a;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.ext.SdkExtensions;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    public final Intent C(Activity activity, x xVar) {
        Intent intent;
        h.e(activity, "context");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (i2 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
            intent2.setType(p000a.a.k((e) xVar.f115c));
            return intent2;
        }
        if (p000a.a.j(activity) != null) {
            ResolveInfo resolveInfoJ = p000a.a.j(activity);
            if (resolveInfoJ == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo = resolveInfoJ.activityInfo;
            intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
            intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent.setType(p000a.a.k((e) xVar.f115c));
        } else {
            if (p000a.a.h(activity) == null) {
                Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent3.setType(p000a.a.k((e) xVar.f115c));
                if (intent3.getType() != null) {
                    return intent3;
                }
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                return intent3;
            }
            ResolveInfo resolveInfoH = p000a.a.h(activity);
            if (resolveInfoH == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ActivityInfo activityInfo2 = resolveInfoH.activityInfo;
            intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
            intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
            intent.setType(p000a.a.k((e) xVar.f115c));
        }
        return intent;
    }
}
