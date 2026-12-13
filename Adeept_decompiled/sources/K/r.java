package K;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f241a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, Handler handler, int i2) {
        super(handler);
        this.f241a = i2;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f241a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2, Uri uri) {
        switch (this.f241a) {
            case 1:
                io.flutter.view.k kVar = (io.flutter.view.k) this.b;
                if (!kVar.f1001u) {
                    if (Settings.Global.getFloat(kVar.f987f, "transition_animation_scale", 1.0f) == 0.0f) {
                        kVar.f993l |= 4;
                    } else {
                        kVar.f993l &= -5;
                    }
                    ((FlutterJNI) kVar.b.b).setAccessibilityFeatures(kVar.f993l);
                    break;
                }
                break;
            default:
                super.onChange(z2, uri);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        switch (this.f241a) {
            case 0:
                super.onChange(z2);
                t tVar = (t) this.b;
                if (tVar.f250h != null) {
                    tVar.d();
                    break;
                }
                break;
            default:
                onChange(z2, null);
                break;
        }
    }
}
