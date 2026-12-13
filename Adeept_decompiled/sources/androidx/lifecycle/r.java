package androidx.lifecycle;

import C0.x;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class r implements l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f531i = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f532a;
    public int b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f535e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f533c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f534d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f536f = new n(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O.b f537g = new O.b(1, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f538h = new x(25, this);

    @Override // androidx.lifecycle.l
    public final n a() {
        return this.f536f;
    }

    public final void b() {
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == 1) {
            if (this.f533c) {
                this.f536f.d(f.ON_RESUME);
                this.f533c = false;
            } else {
                Handler handler = this.f535e;
                p0.h.b(handler);
                handler.removeCallbacks(this.f537g);
            }
        }
    }
}
