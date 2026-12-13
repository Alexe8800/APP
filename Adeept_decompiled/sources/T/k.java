package T;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f410a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f411c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f410a = i2;
        this.f411c = obj;
        this.b = obj2;
    }

    public final void a(String str, String str2, Object obj) {
        switch (this.f410a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((M.g) this.b).a(((U.l) ((E.h) ((A.a) this.f411c).f3d).f173c).c(str, str2, obj));
                break;
        }
    }

    public void b() {
        ((M.g) this.b).a(null);
    }

    public final void c(Object obj) {
        switch (this.f410a) {
            case 0:
                ((l) this.f411c).b = (byte[]) this.b;
                break;
            default:
                ((M.g) this.b).a(((U.l) ((E.h) ((A.a) this.f411c).f3d).f173c).d(obj));
                break;
        }
    }
}
