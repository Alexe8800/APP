package p002b0;

import C0.x;
import K.w;
import U.j;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import p0.h;
import p0.n;
import q0.a;

/* JADX INFO: renamed from: b0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0019d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f610a;
    public final WeakHashMap b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f611c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f612d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReferenceQueue f613e = new ReferenceQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f614f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f618j;

    public C0019d(x xVar) {
        this.f610a = xVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f615g = handler;
        this.f616h = 65536L;
        this.f618j = 3000L;
        handler.postDelayed(new RunnableC0018c(this, 0), 3000L);
    }

    public final void a(Object obj, long j2) {
        h.e(obj, "instance");
        f();
        c(obj, j2);
    }

    public final long b(Object obj) {
        h.e(obj, "instance");
        f();
        if (!d(obj)) {
            long j2 = this.f616h;
            this.f616h = 1 + j2;
            c(obj, j2);
            return j2;
        }
        throw new IllegalArgumentException(("Instance of " + obj.getClass() + " has already been added.").toString());
    }

    public final void c(Object obj, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException(("Identifier must be >= 0: " + j2).toString());
        }
        HashMap map = this.f611c;
        if (map.containsKey(Long.valueOf(j2))) {
            throw new IllegalArgumentException(("Identifier has already been added: " + j2).toString());
        }
        WeakReference weakReference = new WeakReference(obj, this.f613e);
        this.b.put(obj, Long.valueOf(j2));
        map.put(Long.valueOf(j2), weakReference);
        this.f614f.put(weakReference, Long.valueOf(j2));
        this.f612d.put(Long.valueOf(j2), obj);
    }

    public final boolean d(Object obj) {
        f();
        return this.b.containsKey(obj);
    }

    public final Object e(long j2) {
        f();
        WeakReference weakReference = (WeakReference) this.f611c.get(Long.valueOf(j2));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void f() {
        if (this.f617i) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }

    public final void g() {
        if (this.f617i) {
            return;
        }
        while (true) {
            WeakReference weakReference = (WeakReference) this.f613e.poll();
            if (weakReference == null) {
                this.f615g.postDelayed(new RunnableC0018c(this, 2), this.f618j);
                return;
            }
            HashMap map = this.f614f;
            if (map instanceof a) {
                n.c(map, "kotlin.collections.MutableMap");
                throw null;
            }
            Long l2 = (Long) map.remove(weakReference);
            if (l2 != null) {
                this.f611c.remove(l2);
                this.f612d.remove(l2);
                long jLongValue = l2.longValue();
                x xVar = this.f610a;
                C0024i c0024i = new C0024i(jLongValue);
                C0022g c0022g = (C0022g) xVar.f115c;
                new Q.a(c0022g.f628a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (j) C0022g.b.a(), (H.a) null).d(E0.a.p(l2), new w(3, c0024i));
            }
        }
    }
}
