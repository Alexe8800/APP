package T;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f373a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q.a f375d;

    public d(M.b bVar) {
        Q.a aVar = new Q.a(bVar, "flutter/lifecycle", U.q.b, (H.a) null);
        this.f373a = 0;
        this.b = 0;
        this.f374c = true;
        this.f375d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029  */
    public final void a(int i2, boolean z2) {
        int i3;
        String str;
        int i4 = this.f373a;
        if (i4 == i2 && z2 == this.f374c) {
            return;
        }
        if (i2 == 0 && i4 == 0) {
            this.f374c = z2;
            return;
        }
        int iA = p019r.d.a(i2);
        if (iA != 0) {
            if (iA == 1) {
                i3 = z2 ? 2 : 3;
            } else if (iA == 2 || iA == 3 || iA == 4) {
                i3 = i2;
            } else {
                i3 = 0;
            }
        } else {
            i3 = i2;
        }
        this.f373a = i2;
        this.f374c = z2;
        if (i3 == this.b) {
            return;
        }
        StringBuilder sb = new StringBuilder("AppLifecycleState.");
        if (i3 == 1) {
            str = "DETACHED";
        } else if (i3 == 2) {
            str = "RESUMED";
        } else if (i3 == 3) {
            str = "INACTIVE";
        } else if (i3 == 4) {
            str = "HIDDEN";
        } else {
            if (i3 != 5) {
                throw null;
            }
            str = "PAUSED";
        }
        sb.append(str.toLowerCase(Locale.ROOT));
        this.f375d.d(sb.toString(), null);
        this.b = i3;
    }
}
