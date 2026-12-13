package p017o;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class n extends m {
    public n(r rVar, WindowInsets windowInsets) {
        super(rVar, windowInsets);
    }

    @Override // p017o.q
    public r a() {
        return r.a(this.f1048c.consumeDisplayCutout(), null);
    }

    @Override // p017o.q
    public a e() {
        DisplayCutout displayCutout = this.f1048c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new a(displayCutout);
    }

    @Override // p017o.l, p017o.q
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Objects.equals(this.f1048c, nVar.f1048c) && Objects.equals(this.f1050e, nVar.f1050e);
    }

    @Override // p017o.q
    public int hashCode() {
        return this.f1048c.hashCode();
    }
}
