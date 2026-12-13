package p017o;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f1032a = null;
    public final /* synthetic */ View b;

    public c(View view, b bVar) {
        this.b = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        r rVarA = r.a(windowInsets, view);
        if (Build.VERSION.SDK_INT < 30) {
            d.a(windowInsets, this.b);
            if (rVarA.equals(this.f1032a)) {
                throw null;
            }
        }
        this.f1032a = rVarA;
        throw null;
    }
}
