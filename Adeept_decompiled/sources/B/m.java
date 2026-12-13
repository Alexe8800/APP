package B;

import android.graphics.Rect;
import p017o.r;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p025y.b f56a;
    public final r b;

    public m(p025y.b bVar, r rVar) {
        p0.h.e(rVar, "_windowInsetsCompat");
        this.f56a = bVar;
        this.b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        p0.h.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        m mVar = (m) obj;
        return p0.h.a(this.f56a, mVar.f56a) && p0.h.a(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f56a + ", windowInsetsCompat=" + this.b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(Rect rect, r rVar) {
        this(new p025y.b(rect), rVar);
        p0.h.e(rVar, "insets");
    }
}
