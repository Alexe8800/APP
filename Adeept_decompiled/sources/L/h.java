package L;

import K.AbstractActivityC0009f;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f314a = new ArrayList();

    public h(AbstractActivityC0009f abstractActivityC0009f, String[] strArr) {
        O.e eVar = (O.e) E.h.f().f172a;
        if (eVar.f353a) {
            return;
        }
        eVar.c(abstractActivityC0009f.getApplicationContext());
        eVar.a(abstractActivityC0009f.getApplicationContext(), strArr);
    }

    public final c a(g gVar) {
        c cVar;
        AbstractActivityC0009f abstractActivityC0009f = gVar.f309a;
        M.a aVar = gVar.b;
        String str = gVar.f310c;
        List<String> list = gVar.f311d;
        n nVar = new n();
        boolean z2 = gVar.f312e;
        boolean z3 = gVar.f313f;
        if (aVar == null) {
            O.e eVar = (O.e) E.h.f().f172a;
            if (!eVar.f353a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new M.a((String) eVar.f355d.f321d, "main");
        }
        M.a aVar2 = aVar;
        ArrayList arrayList = this.f314a;
        if (arrayList.size() == 0) {
            cVar = new c(abstractActivityC0009f, null, nVar, z2, z3);
            if (str != null) {
                cVar.f285i.f371a.g("setInitialRoute", str, null);
            }
            cVar.f279c.d(aVar2, list);
        } else {
            FlutterJNI flutterJNI = ((c) arrayList.get(0)).f278a;
            if (!flutterJNI.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            cVar = new c(abstractActivityC0009f, flutterJNI.spawn(aVar2.f319c, aVar2.b, str, list), nVar, z2, z3);
        }
        arrayList.add(cVar);
        cVar.f294s.add(new f(this, cVar));
        return cVar;
    }
}
