package L;

import C0.x;
import K.AbstractActivityC0009f;
import K.C0012i;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.n;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q.a f303c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0012i f305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f306f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f302a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f304d = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f307g = false;

    public e(Context context, c cVar, O.e eVar) {
        new HashMap();
        new HashMap();
        new HashMap();
        this.b = cVar;
        this.f303c = new Q.a(context, cVar.f279c, cVar.f293r.f859a, new x(4, eVar));
    }

    public final void a(Q.b bVar) {
        p004c0.a.b("FlutterEngineConnectionRegistry#add ".concat(bVar.getClass().getSimpleName()));
        try {
            Class<?> cls = bVar.getClass();
            HashMap map = this.f302a;
            if (map.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + bVar + ") but it was already registered with this FlutterEngine (" + this.b + ").");
                Trace.endSection();
                return;
            }
            bVar.toString();
            map.put(bVar.getClass(), bVar);
            bVar.g(this.f303c);
            if (bVar instanceof R.a) {
                R.a aVar = (R.a) bVar;
                this.f304d.put(bVar.getClass(), aVar);
                if (e()) {
                    aVar.d(this.f306f);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(AbstractActivityC0009f abstractActivityC0009f, n nVar) {
        d dVar = new d();
        dVar.f297c = new HashSet();
        dVar.f298d = new HashSet();
        dVar.f299e = new HashSet();
        dVar.f300f = new HashSet();
        new HashSet();
        dVar.f301g = new HashSet();
        dVar.f296a = abstractActivityC0009f;
        dVar.b = new HiddenLifecycleReference(nVar);
        this.f306f = dVar;
        boolean booleanExtra = abstractActivityC0009f.getIntent() != null ? abstractActivityC0009f.getIntent().getBooleanExtra("enable-software-rendering", false) : false;
        c cVar = this.b;
        io.flutter.plugin.platform.n nVar2 = cVar.f293r;
        nVar2.f877u = booleanExtra;
        if (nVar2.f860c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        nVar2.f860c = abstractActivityC0009f;
        nVar2.f862e = cVar.b;
        A.a aVar = new A.a(cVar.f279c, 7);
        nVar2.f864g = aVar;
        aVar.f3d = nVar2.f878v;
        for (R.a aVar2 : this.f304d.values()) {
            if (this.f307g) {
                aVar2.a(this.f306f);
            } else {
                aVar2.d(this.f306f);
            }
        }
        this.f307g = false;
    }

    public final void c() {
        if (!e()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        p004c0.a.b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = this.f304d.values().iterator();
            while (it.hasNext()) {
                ((R.a) it.next()).b();
            }
            io.flutter.plugin.platform.n nVar = this.b.f293r;
            A.a aVar = nVar.f864g;
            if (aVar != null) {
                aVar.f3d = null;
            }
            nVar.c();
            nVar.f864g = null;
            nVar.f860c = null;
            nVar.f862e = null;
            this.f305e = null;
            this.f306f = null;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void d() {
        if (e()) {
            c();
        }
    }

    public final boolean e() {
        return this.f305e != null;
    }
}
