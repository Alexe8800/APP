package p006d0;

import E.h;
import Q.b;
import U.f;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    public h b;

    @Override // Q.b
    public final void e(Q.a aVar) {
        p0.h.e(aVar, "p0");
        h hVar = this.b;
        if (hVar != null) {
            hVar.k(null);
        }
        this.b = null;
    }

    @Override // Q.b
    public final void g(Q.a aVar) {
        p0.h.e(aVar, "binding");
        f fVar = (f) aVar.b;
        p0.h.d(fVar, "getBinaryMessenger(...)");
        Context context = (Context) aVar.f368a;
        p0.h.d(context, "getApplicationContext(...)");
        h hVar = new h(fVar, "PonnamKarthik/fluttertoast");
        this.b = hVar;
        A.a aVar2 = new A.a(16, false);
        aVar2.f2c = context;
        hVar.k(aVar2);
    }
}
