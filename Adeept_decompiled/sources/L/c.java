package L;

import C0.x;
import K.AbstractActivityC0009f;
import T.n;
import U.o;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f278a;
    public final io.flutter.embedding.engine.renderer.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M.b f279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V.a f281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E.h f282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T.d f283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final T.b f285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final T.b f286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final T.l f287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.a f288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final x f289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f291o;
    public final T.c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final A.a f292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final io.flutter.plugin.platform.n f293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashSet f294s = new HashSet();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f295t = new a(this);

    public c(AbstractActivityC0009f abstractActivityC0009f, FlutterJNI flutterJNI, io.flutter.plugin.platform.n nVar, boolean z2, boolean z3) {
        AssetManager assets;
        try {
            assets = abstractActivityC0009f.createPackageContext(abstractActivityC0009f.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = abstractActivityC0009f.getAssets();
        }
        E.h hVarF = E.h.f();
        if (flutterJNI == null) {
            Object obj = hVarF.b;
            flutterJNI = new FlutterJNI();
        }
        this.f278a = flutterJNI;
        M.b bVar = new M.b(flutterJNI, assets);
        this.f279c = bVar;
        flutterJNI.setPlatformMessageHandler((M.j) bVar.f322e);
        E.h.f().getClass();
        E.h hVar = new E.h();
        x xVar = new x(8, hVar);
        Q.a aVar = new Q.a(bVar, "flutter/accessibility", o.f442a, (H.a) null);
        hVar.f172a = aVar;
        aVar.e(xVar);
        hVar.b = flutterJNI;
        this.f282f = hVar;
        new H.a(bVar);
        this.f283g = new T.d(bVar);
        A.a aVar2 = new A.a(bVar, 5);
        this.f284h = new x(bVar, 13);
        this.f285i = new T.b(bVar, 1);
        this.f286j = new T.b(bVar, 0);
        this.f288l = new A.a(bVar, 6);
        A.a aVar3 = new A.a(bVar, abstractActivityC0009f.getPackageManager());
        this.f287k = new T.l(bVar, z3);
        this.f289m = new x(bVar, 19);
        this.f290n = new n(bVar);
        this.f291o = new x(bVar, 21);
        this.p = new T.c(bVar);
        this.f292q = new A.a(bVar, 10);
        V.a aVar4 = new V.a(abstractActivityC0009f, aVar2);
        this.f281e = aVar4;
        O.e eVar = (O.e) hVarF.f172a;
        if (!flutterJNI.isAttached()) {
            eVar.c(abstractActivityC0009f.getApplicationContext());
            eVar.a(abstractActivityC0009f, null);
        }
        flutterJNI.addEngineLifecycleListener(this.f295t);
        flutterJNI.setPlatformViewsController(nVar);
        flutterJNI.setLocalizationPlugin(aVar4);
        hVarF.getClass();
        flutterJNI.setDeferredComponentManager(null);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.b = new io.flutter.embedding.engine.renderer.l(flutterJNI);
        this.f293r = nVar;
        e eVar2 = new e(abstractActivityC0009f.getApplicationContext(), this, eVar);
        this.f280d = eVar2;
        aVar4.b(abstractActivityC0009f.getResources().getConfiguration());
        if (z2 && eVar.f355d.b) {
            p000a.a.q(this);
        }
        p000a.a.d(abstractActivityC0009f, this);
        eVar2.a(new X.a(aVar3));
    }
}
