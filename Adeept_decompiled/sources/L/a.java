package L;

import android.util.SparseArray;
import io.flutter.plugin.platform.n;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f277a;

    public a(c cVar) {
        this.f277a = cVar;
    }

    @Override // L.b
    public final void a() {
        c cVar = this.f277a;
        Iterator it = cVar.f294s.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        while (true) {
            n nVar = cVar.f293r;
            SparseArray sparseArray = nVar.f868k;
            if (sparseArray.size() <= 0) {
                cVar.f287k.b = null;
                return;
            } else {
                nVar.f878v.e(sparseArray.keyAt(0));
            }
        }
    }

    @Override // L.b
    public final void b() {
    }
}
