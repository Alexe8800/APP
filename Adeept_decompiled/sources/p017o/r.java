package p017o;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1054a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i2 = p.f1052l;
        } else {
            int i3 = q.b;
        }
    }

    public r(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f1054a = new p(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.f1054a = new o(this, windowInsets);
        } else if (i2 >= 28) {
            this.f1054a = new n(this, windowInsets);
        } else {
            this.f1054a = new m(this, windowInsets);
        }
    }

    public static r a(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        r rVar = new r(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i2 = f.f1033a;
            r rVarA = Build.VERSION.SDK_INT >= 23 ? e.a(view) : d.j(view);
            q qVar = rVar.f1054a;
            qVar.k(rVarA);
            qVar.d(view.getRootView());
        }
        return rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        return Objects.equals(this.f1054a, ((r) obj).f1054a);
    }

    public final int hashCode() {
        q qVar = this.f1054a;
        if (qVar == null) {
            return 0;
        }
        return qVar.hashCode();
    }

    public r() {
        this.f1054a = new q(this);
    }
}
