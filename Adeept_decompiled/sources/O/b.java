package O;

import android.widget.Toast;
import androidx.lifecycle.f;
import androidx.lifecycle.n;
import androidx.lifecycle.r;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f350c;

    public /* synthetic */ b(int i2, Object obj) {
        this.b = i2;
        this.f350c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((c) this.f350c).b.f356e.prefetchDefaultFontManager();
                break;
            case 1:
                r rVar = (r) this.f350c;
                h.e(rVar, "this$0");
                int i2 = rVar.b;
                n nVar = rVar.f536f;
                if (i2 == 0) {
                    rVar.f533c = true;
                    nVar.d(f.ON_PAUSE);
                }
                if (rVar.f532a == 0 && rVar.f533c) {
                    nVar.d(f.ON_STOP);
                    rVar.f534d = true;
                    break;
                }
                break;
            case 2:
                A.a aVar = (A.a) this.f350c;
                h.e(aVar, "this$0");
                Toast toast = (Toast) aVar.f3d;
                if (toast != null) {
                    toast.show();
                }
                break;
            default:
                ((io.flutter.plugin.platform.n) this.f350c).e(false);
                break;
        }
    }
}
