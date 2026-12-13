package p002b0;

import android.hardware.display.DisplayManager;
import io.flutter.view.s;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: b0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029n implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f642a;
    public final DisplayManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f643c;

    public /* synthetic */ C0029n(Object obj, DisplayManager displayManager, int i2) {
        this.f642a = i2;
        this.f643c = obj;
        this.b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
        switch (this.f642a) {
            case 0:
                Iterator it = ((ArrayList) this.f643c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i2);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        switch (this.f642a) {
            case 0:
                if (this.b.getDisplay(i2) != null) {
                    Iterator it = ((ArrayList) this.f643c).iterator();
                    while (it.hasNext()) {
                        ((DisplayManager.DisplayListener) it.next()).onDisplayChanged(i2);
                    }
                    break;
                }
                break;
            default:
                if (i2 == 0) {
                    float refreshRate = this.b.getDisplay(0).getRefreshRate();
                    s sVar = (s) this.f643c;
                    sVar.f1015a = (long) (1.0E9d / ((double) refreshRate));
                    sVar.b.setRefreshRateFPS(refreshRate);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
        switch (this.f642a) {
            case 0:
                Iterator it = ((ArrayList) this.f643c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i2);
                }
                break;
        }
    }

    private final void a(int i2) {
    }

    private final void b(int i2) {
    }
}
