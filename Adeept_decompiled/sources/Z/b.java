package Z;

import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f453e;

    public /* synthetic */ b(Object obj, int i2, Object obj2, int i3) {
        this.b = i3;
        this.f451c = obj;
        this.f452d = i2;
        this.f453e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        switch (this.b) {
            case 0:
                g gVar = (g) this.f451c;
                gVar.getClass();
                if (this.f452d == -1 && (intent = (Intent) this.f453e) != null) {
                    ArrayList arrayListF = gVar.f(intent, false);
                    if (arrayListF != null) {
                        gVar.h(arrayListF);
                    } else {
                        gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                    }
                } else {
                    gVar.e(null);
                }
                break;
            case 1:
                g gVar2 = (g) this.f451c;
                gVar2.getClass();
                if (this.f452d == -1 && (intent2 = (Intent) this.f453e) != null) {
                    ArrayList arrayListF2 = gVar2.f(intent2, false);
                    if (arrayListF2 != null) {
                        gVar2.h(arrayListF2);
                    } else {
                        gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                    }
                } else {
                    gVar2.e(null);
                }
                break;
            case 2:
                g gVar3 = (g) this.f451c;
                gVar3.getClass();
                if (this.f452d == -1 && (intent3 = (Intent) this.f453e) != null) {
                    ArrayList arrayListF3 = gVar3.f(intent3, true);
                    if (arrayListF3 != null) {
                        gVar3.h(arrayListF3);
                    } else {
                        gVar3.b("no_valid_media_uri", "Cannot find the selected media.");
                    }
                } else {
                    gVar3.e(null);
                }
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                g gVar4 = (g) this.f451c;
                gVar4.getClass();
                if (this.f452d == -1 && (intent4 = (Intent) this.f453e) != null) {
                    ArrayList arrayListF4 = gVar4.f(intent4, false);
                    if (arrayListF4 != null && arrayListF4.size() >= 1) {
                        gVar4.e(((f) arrayListF4.get(0)).f458a);
                    } else {
                        gVar4.b("no_valid_video_uri", "Cannot find the selected video.");
                    }
                } else {
                    gVar4.e(null);
                }
                break;
            default:
                ((p019r.b) this.f451c).b.a(this.f452d, (Serializable) this.f453e);
                break;
        }
    }
}
