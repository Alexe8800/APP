package p017o;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class v extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsController f1056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Window f1057f;

    public v(Window window) {
        this.f1056e = window.getInsetsController();
        this.f1057f = window;
    }

    @Override // p000a.a
    public final void r(boolean z2) {
        Window window = this.f1057f;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f1056e.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f1056e.setSystemBarsAppearance(0, 16);
    }

    @Override // p000a.a
    public final void s(boolean z2) {
        Window window = this.f1057f;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f1056e.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f1056e.setSystemBarsAppearance(0, 8);
    }
}
