package Z;

import C0.z;
import K.AbstractActivityC0009f;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class i implements Q.b, R.a {
    public Q.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public L.d f471c;

    @Override // R.a
    public final void a(L.d dVar) {
        d(dVar);
    }

    @Override // R.a
    public final void b() {
        L.d dVar = this.f471c;
        if (dVar != null) {
            L.d dVar2 = (L.d) dVar.f299e;
            if (dVar2 != null) {
                ((HashSet) dVar2.f298d).remove((g) dVar.f297c);
                ((HashSet) ((L.d) dVar.f299e).f297c).remove((g) dVar.f297c);
                dVar.f299e = null;
            }
            androidx.lifecycle.h hVar = (androidx.lifecycle.h) dVar.f301g;
            if (hVar != null) {
                h hVar2 = (h) dVar.f298d;
                androidx.lifecycle.n nVar = (androidx.lifecycle.n) hVar;
                p0.h.e(hVar2, "observer");
                nVar.c("removeObserver");
                p009f.a aVar = nVar.b;
                p009f.c cVar = (p009f.c) aVar.f680f.get(hVar2);
                if (cVar != null) {
                    aVar.f679e--;
                    WeakHashMap weakHashMap = aVar.f678d;
                    if (!weakHashMap.isEmpty()) {
                        Iterator it = weakHashMap.keySet().iterator();
                        while (it.hasNext()) {
                            ((p009f.e) it.next()).a(cVar);
                        }
                    }
                    p009f.c cVar2 = cVar.f685e;
                    if (cVar2 != null) {
                        cVar2.f684d = cVar.f684d;
                    } else {
                        aVar.b = cVar.f684d;
                    }
                    p009f.c cVar3 = cVar.f684d;
                    if (cVar3 != null) {
                        cVar3.f685e = cVar2;
                    } else {
                        aVar.f677c = cVar2;
                    }
                    cVar.f684d = null;
                    cVar.f685e = null;
                }
                aVar.f680f.remove(hVar2);
                dVar.f301g = null;
            }
            z.g((U.f) dVar.f300f, null);
            Application application = (Application) dVar.b;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks((h) dVar.f298d);
                dVar.b = null;
            }
            dVar.f296a = null;
            dVar.f298d = null;
            dVar.f297c = null;
            this.f471c = null;
        }
    }

    public final k c() {
        boolean z2;
        int i2;
        ArrayList arrayList;
        Set<String> stringSet;
        L.d dVar = this.f471c;
        g gVar = (dVar == null || dVar.f296a == null) ? null : (g) dVar.f297c;
        if (gVar == null) {
            throw new m("no_activity", "image_picker plugin requires a foreground activity.");
        }
        a aVar = gVar.f461e;
        aVar.getClass();
        HashMap map = new HashMap();
        AbstractActivityC0009f abstractActivityC0009f = aVar.f450a;
        SharedPreferences sharedPreferences = abstractActivityC0009f.getSharedPreferences("flutter_image_picker_shared_preference", 0);
        boolean z3 = true;
        if (!sharedPreferences.contains("flutter_image_picker_image_path") || (stringSet = sharedPreferences.getStringSet("flutter_image_picker_image_path", null)) == null) {
            z2 = false;
        } else {
            map.put("pathList", new ArrayList(stringSet));
            z2 = true;
        }
        if (sharedPreferences.contains("flutter_image_picker_error_code")) {
            String string = sharedPreferences.getString("flutter_image_picker_error_code", "");
            String string2 = sharedPreferences.contains("flutter_image_picker_error_message") ? sharedPreferences.getString("flutter_image_picker_error_message", "") : null;
            j jVar = new j();
            if (string == null) {
                throw new IllegalStateException("Nonnull field \"code\" is null.");
            }
            jVar.f472a = string;
            jVar.b = string2;
            map.put("error", jVar);
        } else {
            z3 = z2;
        }
        if (z3) {
            if (sharedPreferences.contains("flutter_image_picker_type")) {
                map.put("type", sharedPreferences.getString("flutter_image_picker_type", "").equals("video") ? l.VIDEO : l.IMAGE);
            }
            if (sharedPreferences.contains("flutter_image_picker_max_width")) {
                map.put("maxWidth", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_width", 0L))));
            }
            if (sharedPreferences.contains("flutter_image_picker_max_height")) {
                map.put("maxHeight", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_height", 0L))));
            }
            map.put("imageQuality", Integer.valueOf(sharedPreferences.getInt("flutter_image_picker_image_quality", 100)));
        }
        if (map.isEmpty()) {
            return null;
        }
        l lVar = (l) map.get("type");
        if (lVar == null) {
            lVar = null;
        }
        j jVar2 = (j) map.get("error");
        ArrayList<String> arrayList2 = (ArrayList) map.get("pathList");
        if (arrayList2 != null) {
            arrayList = new ArrayList();
            for (String str : arrayList2) {
                Double d2 = (Double) map.get("maxWidth");
                Double d3 = (Double) map.get("maxHeight");
                Integer num = (Integer) map.get("imageQuality");
                arrayList.add(gVar.f460d.c(str, d2, d3, num == null ? 100 : num.intValue()));
            }
            i2 = 0;
        } else {
            i2 = 0;
            arrayList = null;
        }
        abstractActivityC0009f.getSharedPreferences("flutter_image_picker_shared_preference", i2).edit().clear().apply();
        k kVar = new k();
        if (lVar == null) {
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }
        kVar.f473a = lVar;
        kVar.b = jVar2;
        if (arrayList == null) {
            throw new IllegalStateException("Nonnull field \"paths\" is null.");
        }
        kVar.f474c = arrayList;
        return kVar;
    }

    @Override // R.a
    public final void d(L.d dVar) {
        Q.a aVar = this.b;
        U.f fVar = (U.f) aVar.b;
        Application application = (Application) ((Context) aVar.f368a);
        AbstractActivityC0009f abstractActivityC0009f = dVar.f296a;
        L.d dVar2 = new L.d();
        dVar2.b = application;
        dVar2.f296a = abstractActivityC0009f;
        dVar2.f299e = dVar;
        dVar2.f300f = fVar;
        dVar2.f297c = new g(abstractActivityC0009f, new a(abstractActivityC0009f, new H.a(9)), new a(abstractActivityC0009f));
        z.g(fVar, this);
        dVar2.f298d = new h(this, abstractActivityC0009f);
        ((HashSet) dVar.f298d).add((g) dVar2.f297c);
        ((HashSet) dVar.f297c).add((g) dVar2.f297c);
        androidx.lifecycle.h lifecycle = ((HiddenLifecycleReference) dVar.b).getLifecycle();
        dVar2.f301g = lifecycle;
        lifecycle.a((h) dVar2.f298d);
        this.f471c = dVar2;
    }

    @Override // Q.b
    public final void e(Q.a aVar) {
        this.b = null;
    }

    @Override // R.a
    public final void f() {
        b();
    }

    @Override // Q.b
    public final void g(Q.a aVar) {
        this.b = aVar;
    }
}
