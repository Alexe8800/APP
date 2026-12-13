package K;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: K.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0012i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractActivityC0009f f218a;
    public L.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.platform.f f220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0011h f221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f223g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0010g f227k = new C0010g(0, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f224h = false;

    public C0012i(AbstractActivityC0009f abstractActivityC0009f) {
        this.f218a = abstractActivityC0009f;
    }

    public final void a(L.g gVar) {
        String strB = this.f218a.b();
        if (strB == null || strB.isEmpty()) {
            strB = (String) ((O.e) E.h.f().f172a).f355d.f321d;
        }
        M.a aVar = new M.a(strB, this.f218a.e());
        String strF = this.f218a.f();
        if (strF == null) {
            AbstractActivityC0009f abstractActivityC0009f = this.f218a;
            abstractActivityC0009f.getClass();
            strF = d(abstractActivityC0009f.getIntent());
            if (strF == null) {
                strF = "/";
            }
        }
        gVar.b = aVar;
        gVar.f310c = strF;
        gVar.f311d = (List) this.f218a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (this.f218a.i()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f218a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        AbstractActivityC0009f abstractActivityC0009f = this.f218a;
        abstractActivityC0009f.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0009f + " connection to the engine " + abstractActivityC0009f.b.b + " evicted by another attaching activity");
        C0012i c0012i = abstractActivityC0009f.b;
        if (c0012i != null) {
            c0012i.e();
            abstractActivityC0009f.b.f();
        }
    }

    public final void c() {
        if (this.f218a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        boolean z2;
        Uri data;
        AbstractActivityC0009f abstractActivityC0009f = this.f218a;
        abstractActivityC0009f.getClass();
        try {
            Bundle bundleG = abstractActivityC0009f.g();
            z2 = (bundleG == null || !bundleG.containsKey("flutter_deeplinking_enabled")) ? true : bundleG.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z2 = false;
        }
        if (!z2 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public final void e() {
        c();
        if (this.f221e != null) {
            this.f219c.getViewTreeObserver().removeOnPreDrawListener(this.f221e);
            this.f221e = null;
        }
        t tVar = this.f219c;
        if (tVar != null) {
            tVar.a();
            t tVar2 = this.f219c;
            tVar2.f248f.remove(this.f227k);
        }
    }

    public final void f() {
        if (this.f225i) {
            c();
            this.f218a.getClass();
            this.f218a.getClass();
            AbstractActivityC0009f abstractActivityC0009f = this.f218a;
            abstractActivityC0009f.getClass();
            if (abstractActivityC0009f.isChangingConfigurations()) {
                L.e eVar = this.b.f280d;
                if (eVar.e()) {
                    p004c0.a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        eVar.f307g = true;
                        Iterator it = eVar.f304d.values().iterator();
                        while (it.hasNext()) {
                            ((R.a) it.next()).f();
                        }
                        io.flutter.plugin.platform.n nVar = eVar.b.f293r;
                        A.a aVar = nVar.f864g;
                        if (aVar != null) {
                            aVar.f3d = null;
                        }
                        nVar.c();
                        nVar.f864g = null;
                        nVar.f860c = null;
                        nVar.f862e = null;
                        eVar.f305e = null;
                        eVar.f306f = null;
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.b.f280d.c();
            }
            io.flutter.plugin.platform.f fVar = this.f220d;
            if (fVar != null) {
                fVar.b.f3d = null;
                this.f220d = null;
            }
            this.f218a.getClass();
            L.c cVar = this.b;
            if (cVar != null) {
                T.d dVar = cVar.f283g;
                dVar.a(1, dVar.f374c);
            }
            if (this.f218a.i()) {
                L.c cVar2 = this.b;
                Iterator it2 = cVar2.f294s.iterator();
                while (it2.hasNext()) {
                    ((L.b) it2.next()).b();
                }
                L.e eVar2 = cVar2.f280d;
                eVar2.d();
                HashMap map = eVar2.f302a;
                for (Class cls : new HashSet(map.keySet())) {
                    Q.b bVar = (Q.b) map.get(cls);
                    if (bVar != null) {
                        p004c0.a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (bVar instanceof R.a) {
                                if (eVar2.e()) {
                                    ((R.a) bVar).b();
                                }
                                eVar2.f304d.remove(cls);
                            }
                            bVar.e(eVar2.f303c);
                            map.remove(cls);
                            Trace.endSection();
                        } catch (Throwable th3) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                map.clear();
                while (true) {
                    io.flutter.plugin.platform.n nVar2 = cVar2.f293r;
                    SparseArray sparseArray = nVar2.f868k;
                    if (sparseArray.size() <= 0) {
                        break;
                    }
                    nVar2.f878v.e(sparseArray.keyAt(0));
                }
                ((FlutterJNI) cVar2.f279c.f320c).setPlatformMessageHandler(null);
                FlutterJNI flutterJNI = cVar2.f278a;
                flutterJNI.removeEngineLifecycleListener(cVar2.f295t);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                E.h.f().getClass();
                if (this.f218a.d() != null) {
                    if (L.i.f315c == null) {
                        L.i.f315c = new L.i(1);
                    }
                    L.i iVar = L.i.f315c;
                    iVar.f316a.remove(this.f218a.d());
                }
                this.b = null;
            }
            this.f225i = false;
        }
    }
}
