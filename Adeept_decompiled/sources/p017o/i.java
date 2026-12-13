package p017o;

import K.AbstractC0013j;
import android.view.WindowInsets;
import p013k.b;

/* JADX INFO: loaded from: classes.dex */
public class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f1042a = AbstractC0013j.f();

    @Override // p017o.k
    public r b() {
        a();
        r rVarA = r.a(this.f1042a.build(), null);
        rVarA.f1054a.j(null);
        return rVarA;
    }

    @Override // p017o.k
    public void c(b bVar) {
        this.f1042a.setStableInsets(bVar.b());
    }

    @Override // p017o.k
    public void d(b bVar) {
        this.f1042a.setSystemWindowInsets(bVar.b());
    }
}
