package p002b0;

import A.a;
import android.webkit.ValueCallback;
import p0.i;
import p0.n;
import p008e0.d;

/* JADX INFO: renamed from: b0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0027l implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f640a;
    public final /* synthetic */ i b;

    public /* synthetic */ C0027l(i iVar, int i2) {
        this.f640a = i2;
        this.b = iVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f640a) {
            case 0:
                Boolean bool = (Boolean) obj;
                C0040z c0040z = (C0040z) this.b;
                n.a(1, c0040z);
                Throwable thA = d.a(bool);
                a aVar = c0040z.f664d;
                if (thA == null) {
                    aVar.b(E0.a.p(bool));
                } else {
                    aVar.b(p000a.a.b(thA));
                }
                break;
            default:
                String str = (String) obj;
                C0040z c0040z2 = (C0040z) this.b;
                n.a(1, c0040z2);
                Throwable thA2 = d.a(str);
                a aVar2 = c0040z2.f664d;
                if (thA2 == null) {
                    aVar2.b(E0.a.p(str));
                } else {
                    aVar2.b(p000a.a.b(thA2));
                }
                break;
        }
    }
}
