package p017o;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f1031a;

    public a(DisplayCutout displayCutout) {
        this.f1031a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1031a, ((a) obj).f1031a);
    }

    public final int hashCode() {
        return this.f1031a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1031a + "}";
    }
}
