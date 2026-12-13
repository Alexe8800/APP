package p017o;

import android.view.WindowInsets;
import p013k.b;

/* JADX INFO: loaded from: classes.dex */
public class m extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f1051k;

    public m(r rVar, WindowInsets windowInsets) {
        super(rVar, windowInsets);
        this.f1051k = null;
    }

    @Override // p017o.q
    public r b() {
        return r.a(this.f1048c.consumeStableInsets(), null);
    }

    @Override // p017o.q
    public r c() {
        return r.a(this.f1048c.consumeSystemWindowInsets(), null);
    }

    @Override // p017o.q
    public final b f() {
        if (this.f1051k == null) {
            WindowInsets windowInsets = this.f1048c;
            this.f1051k = b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f1051k;
    }

    @Override // p017o.q
    public boolean h() {
        return this.f1048c.isConsumed();
    }

    @Override // p017o.q
    public void l(b bVar) {
        this.f1051k = bVar;
    }
}
