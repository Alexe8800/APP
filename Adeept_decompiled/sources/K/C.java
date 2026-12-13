package K;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f195a = false;
    public final /* synthetic */ D b;

    public C(D d2) {
        this.b = d2;
    }

    public final void a(boolean z2) {
        if (this.f195a) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f195a = true;
        D d2 = this.b;
        int i2 = d2.b - 1;
        d2.b = i2;
        boolean z3 = z2 | d2.f197c;
        d2.f197c = z3;
        if (i2 != 0 || z3) {
            return;
        }
        d2.f198d.i(d2.f196a);
    }
}
