package K;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: K.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0009f extends Activity implements androidx.lifecycle.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f212e = View.generateViewId();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f213a = false;
    public C0012i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.n f214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f215d;

    public AbstractActivityC0009f() {
        int i2 = Build.VERSION.SDK_INT;
        this.f215d = i2 < 33 ? null : i2 >= 34 ? new C0008e(this) : new OnBackInvokedCallback() { // from class: K.d
            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                this.f210a.onBackPressed();
            }
        };
        this.f214c = new androidx.lifecycle.n(this);
    }

    @Override // androidx.lifecycle.l
    public final androidx.lifecycle.n a() {
        return this.f214c;
    }

    public final String b() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final int c() {
        if (!getIntent().hasExtra("background_mode")) {
            return 1;
        }
        String stringExtra = getIntent().getStringExtra("background_mode");
        if (stringExtra == null) {
            throw new NullPointerException("Name is null");
        }
        if (stringExtra.equals("opaque")) {
            return 1;
        }
        if (stringExtra.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
    }

    public final String d() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String e() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleG = g();
            String string = bundleG != null ? bundleG.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String f() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleG = g();
            if (bundleG != null) {
                return bundleG.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle g() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final void h(boolean z2) {
        if (z2 && !this.f213a) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f215d);
                this.f213a = true;
                return;
            }
            return;
        }
        if (z2 || !this.f213a || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f215d);
        this.f213a = false;
    }

    public final boolean i() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (d() != null || this.b.f222f) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    public final boolean j() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        return d() == null;
    }

    public final boolean k(String str) {
        C0012i c0012i = this.b;
        if (c0012i == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (c0012i.f225i) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (!k("onActivityResult")) {
            return;
        }
        C0012i c0012i = this.b;
        c0012i.c();
        if (c0012i.b == null) {
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        Objects.toString(intent);
        L.e eVar = c0012i.b.f280d;
        if (!eVar.e()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
            return;
        }
        p004c0.a.b("FlutterEngineConnectionRegistry#onActivityResult");
        try {
            L.d dVar = eVar.f306f;
            dVar.getClass();
            Iterator it = new HashSet((HashSet) dVar.f298d).iterator();
            while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        Trace.endSection();
                        return;
                    }
                    boolean z2 = ((U.m) it.next()).c(i2, i3, intent) || z2;
                }
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (k("onBackPressed")) {
            C0012i c0012i = this.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                cVar.f285i.f371a.g("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0435  */
    /* JADX WARN: Code duplicated, block: B:187:0x043e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0513  */
    /* JADX WARN: Code duplicated, block: B:197:0x0519  */
    /* JADX WARN: Code duplicated, block: B:199:0x051e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0561 A[LOOP:0: B:201:0x0559->B:203:0x0561, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x0577 A[LOOP:1: B:205:0x056f->B:207:0x0577, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x058c A[LOOP:2: B:208:0x0584->B:210:0x058c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:215:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:228:0x0600  */
    /* JADX WARN: Code duplicated, block: B:248:0x056e A[EDGE_INSN: B:248:0x056e->B:204:0x056e BREAK  A[LOOP:0: B:201:0x0559->B:203:0x0561], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0584 A[EDGE_INSN: B:249:0x0584->B:208:0x0584 BREAK  A[LOOP:1: B:205:0x056f->B:207:0x0577], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0597 A[EDGE_INSN: B:250:0x0597->B:211:0x0597 BREAK  A[LOOP:2: B:208:0x0584->B:210:0x058c], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.view.View, io.flutter.embedding.engine.renderer.n] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte[] byteArray;
        io.flutter.embedding.engine.renderer.l lVar;
        C0010g c0010g;
        boolean zIsEnabled;
        io.flutter.plugin.platform.n nVar;
        int i2;
        SparseArray sparseArray;
        int i3;
        SparseArray sparseArray2;
        SparseArray sparseArray3;
        Iterator it;
        boolean z2;
        int i4;
        int i5 = 0;
        try {
            Bundle bundleG = g();
            if (bundleG != null && (i4 = bundleG.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i4);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        if (bundle != null) {
            h(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        C0012i c0012i = new C0012i(this);
        this.b = c0012i;
        c0012i.c();
        if (c0012i.b == null) {
            String strD = c0012i.f218a.d();
            if (strD != null) {
                if (L.i.f315c == null) {
                    L.i.f315c = new L.i(1);
                }
                L.c cVar = (L.c) L.i.f315c.f316a.get(strD);
                c0012i.b = cVar;
                c0012i.f222f = true;
                if (cVar == null) {
                    throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '" + strD + "'");
                }
            } else {
                c0012i.f218a.getClass();
                c0012i.b = null;
                String stringExtra = c0012i.f218a.getIntent().getStringExtra("cached_engine_group_id");
                if (stringExtra != null) {
                    if (L.i.b == null) {
                        synchronized (L.i.class) {
                            try {
                                if (L.i.b == null) {
                                    L.i.b = new L.i(0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    L.h hVar = (L.h) L.i.b.f316a.get(stringExtra);
                    if (hVar == null) {
                        throw new IllegalStateException("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '" + stringExtra + "'");
                    }
                    AbstractActivityC0009f abstractActivityC0009f = c0012i.f218a;
                    abstractActivityC0009f.getClass();
                    L.g gVar = new L.g(abstractActivityC0009f);
                    c0012i.a(gVar);
                    c0012i.b = hVar.a(gVar);
                    c0012i.f222f = false;
                } else {
                    AbstractActivityC0009f abstractActivityC0009f2 = c0012i.f218a;
                    abstractActivityC0009f2.getClass();
                    Intent intent = c0012i.f218a.getIntent();
                    ArrayList arrayList = new ArrayList();
                    if (intent.getBooleanExtra("trace-startup", false)) {
                        arrayList.add("--trace-startup");
                    }
                    if (intent.getBooleanExtra("start-paused", false)) {
                        arrayList.add("--start-paused");
                    }
                    int intExtra = intent.getIntExtra("vm-service-port", 0);
                    if (intExtra > 0) {
                        arrayList.add("--vm-service-port=" + Integer.toString(intExtra));
                    } else {
                        int intExtra2 = intent.getIntExtra("observatory-port", 0);
                        if (intExtra2 > 0) {
                            arrayList.add("--vm-service-port=" + Integer.toString(intExtra2));
                        }
                    }
                    if (intent.getBooleanExtra("disable-service-auth-codes", false)) {
                        arrayList.add("--disable-service-auth-codes");
                    }
                    if (intent.getBooleanExtra("endless-trace-buffer", false)) {
                        arrayList.add("--endless-trace-buffer");
                    }
                    if (intent.getBooleanExtra("use-test-fonts", false)) {
                        arrayList.add("--use-test-fonts");
                    }
                    if (intent.getBooleanExtra("enable-dart-profiling", false)) {
                        arrayList.add("--enable-dart-profiling");
                    }
                    if (intent.getBooleanExtra("enable-software-rendering", false)) {
                        arrayList.add("--enable-software-rendering");
                    }
                    if (intent.getBooleanExtra("skia-deterministic-rendering", false)) {
                        arrayList.add("--skia-deterministic-rendering");
                    }
                    if (intent.getBooleanExtra("trace-skia", false)) {
                        arrayList.add("--trace-skia");
                    }
                    String stringExtra2 = intent.getStringExtra("trace-skia-allowlist");
                    if (stringExtra2 != null) {
                        arrayList.add("--trace-skia-allowlist=".concat(stringExtra2));
                    }
                    if (intent.getBooleanExtra("trace-systrace", false)) {
                        arrayList.add("--trace-systrace");
                    }
                    if (intent.hasExtra("trace-to-file")) {
                        arrayList.add("--trace-to-file=" + intent.getStringExtra("trace-to-file"));
                    }
                    if (intent.hasExtra("enable-impeller")) {
                        if (intent.getBooleanExtra("enable-impeller", false)) {
                            arrayList.add("--enable-impeller=true");
                        } else {
                            arrayList.add("--enable-impeller=false");
                        }
                    }
                    if (intent.getBooleanExtra("enable-vulkan-validation", false)) {
                        arrayList.add("--enable-vulkan-validation");
                    }
                    if (intent.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
                        arrayList.add("--dump-skp-on-shader-compilation");
                    }
                    if (intent.getBooleanExtra("cache-sksl", false)) {
                        arrayList.add("--cache-sksl");
                    }
                    if (intent.getBooleanExtra("purge-persistent-cache", false)) {
                        arrayList.add("--purge-persistent-cache");
                    }
                    if (intent.getBooleanExtra("verbose-logging", false)) {
                        arrayList.add("--verbose-logging");
                    }
                    if (intent.hasExtra("dart-flags")) {
                        arrayList.add("--dart-flags=" + intent.getStringExtra("dart-flags"));
                    }
                    HashSet hashSet = new HashSet(arrayList);
                    L.h hVar2 = new L.h(abstractActivityC0009f2, (String[]) hashSet.toArray(new String[hashSet.size()]));
                    AbstractActivityC0009f abstractActivityC0009f3 = c0012i.f218a;
                    abstractActivityC0009f3.getClass();
                    L.g gVar2 = new L.g(abstractActivityC0009f3);
                    gVar2.f312e = false;
                    gVar2.f313f = c0012i.f218a.j();
                    c0012i.a(gVar2);
                    c0012i.b = hVar2.a(gVar2);
                    c0012i.f222f = false;
                }
            }
        }
        c0012i.f218a.getClass();
        L.e eVar = c0012i.b.f280d;
        androidx.lifecycle.n nVar2 = c0012i.f218a.f214c;
        eVar.getClass();
        p004c0.a.b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            C0012i c0012i2 = eVar.f305e;
            if (c0012i2 != null) {
                c0012i2.b();
            }
            eVar.d();
            eVar.f305e = c0012i;
            AbstractActivityC0009f abstractActivityC0009f4 = c0012i.f218a;
            abstractActivityC0009f4.getClass();
            eVar.b(abstractActivityC0009f4, nVar2);
            Trace.endSection();
            AbstractActivityC0009f abstractActivityC0009f5 = c0012i.f218a;
            abstractActivityC0009f5.getClass();
            c0012i.f220d = new io.flutter.plugin.platform.f(abstractActivityC0009f5, c0012i.b.f288l, abstractActivityC0009f5);
            AbstractActivityC0009f abstractActivityC0009f6 = c0012i.f218a;
            L.c cVar2 = c0012i.b;
            if (!abstractActivityC0009f6.b.f222f) {
                p000a.a.q(cVar2);
            }
            c0012i.f225i = true;
            C0012i c0012i3 = this.b;
            c0012i3.c();
            if (bundle != null) {
                bundle.getBundle("plugins");
                byteArray = bundle.getByteArray("framework");
            } else {
                byteArray = null;
            }
            if (c0012i3.f218a.j()) {
                T.l lVar2 = c0012i3.b.f287k;
                lVar2.f415e = true;
                T.k kVar = lVar2.f414d;
                if (kVar != null) {
                    kVar.c(T.l.a(byteArray));
                    lVar2.f414d = null;
                    lVar2.b = byteArray;
                } else if (lVar2.f416f) {
                    lVar2.f413c.g("push", T.l.a(byteArray), new T.k(i5, lVar2, byteArray));
                } else {
                    lVar2.b = byteArray;
                }
            }
            c0012i3.f218a.getClass();
            L.e eVar2 = c0012i3.b.f280d;
            if (eVar2.e()) {
                p004c0.a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
                try {
                    Iterator it2 = ((HashSet) eVar2.f306f.f301g).iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            }
            this.f214c.d(androidx.lifecycle.f.ON_CREATE);
            if (c() == 2) {
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            C0012i c0012i4 = this.b;
            boolean z3 = (c() == 1 ? (char) 1 : (char) 2) == 1;
            c0012i4.c();
            if (c0012i4.f218a.c() == 1) {
                AbstractActivityC0009f abstractActivityC0009f7 = c0012i4.f218a;
                abstractActivityC0009f7.getClass();
                m mVar = new m(abstractActivityC0009f7, c0012i4.f218a.c() != 1);
                c0012i4.f218a.getClass();
                AbstractActivityC0009f abstractActivityC0009f8 = c0012i4.f218a;
                abstractActivityC0009f8.getClass();
                c0012i4.f219c = new t(abstractActivityC0009f8, mVar);
            } else {
                AbstractActivityC0009f abstractActivityC0009f9 = c0012i4.f218a;
                abstractActivityC0009f9.getClass();
                o oVar = new o(abstractActivityC0009f9, null);
                oVar.f238a = false;
                oVar.b = false;
                oVar.setSurfaceTextureListener(new n(oVar));
                oVar.setOpaque(c0012i4.f218a.c() == 1);
                c0012i4.f218a.getClass();
                AbstractActivityC0009f abstractActivityC0009f10 = c0012i4.f218a;
                abstractActivityC0009f10.getClass();
                c0012i4.f219c = new t(abstractActivityC0009f10, oVar);
            }
            c0012i4.f219c.f248f.add(c0012i4.f227k);
            c0012i4.f218a.getClass();
            t tVar = c0012i4.f219c;
            L.c cVar3 = c0012i4.b;
            tVar.getClass();
            Objects.toString(cVar3);
            if (!tVar.c()) {
                tVar.f250h = cVar3;
                lVar = cVar3.b;
                tVar.f249g = lVar.f767d;
                tVar.f246d.a(lVar);
                c0010g = tVar.f263v;
                lVar.f765a.addIsDisplayingFlutterUiListener(c0010g);
                if (lVar.f767d) {
                    c0010g.a();
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    tVar.f252j = new A.a(tVar, tVar.f250h.f284h);
                }
                L.c cVar4 = tVar.f250h;
                tVar.f253k = new io.flutter.plugin.editing.k(tVar, cVar4.f292q, cVar4.f289m, cVar4.f293r);
                try {
                    TextServicesManager textServicesManager = (TextServicesManager) tVar.getContext().getSystemService("textservices");
                    tVar.f258q = textServicesManager;
                    tVar.f254l = new io.flutter.plugin.editing.g(textServicesManager, tVar.f250h.f291o);
                    while (true) {
                        sparseArray = nVar.f871n;
                        if (i2 < sparseArray.size()) {
                            break;
                        }
                        nVar.f861d.addView((io.flutter.plugin.platform.i) sparseArray.valueAt(i2));
                        i2++;
                    }
                    while (true) {
                        sparseArray2 = nVar.f869l;
                        if (i3 < sparseArray2.size()) {
                            break;
                        }
                        nVar.f861d.addView((P.b) sparseArray2.valueAt(i3));
                        i3++;
                    }
                    while (true) {
                        sparseArray3 = nVar.f868k;
                        if (i5 < sparseArray3.size()) {
                            break;
                        }
                        ((io.flutter.plugin.platform.g) sparseArray3.valueAt(i5)).getClass();
                        i5++;
                    }
                } catch (Exception unused2) {
                    Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
                }
                new A.a(tVar, tVar.f253k.b, tVar.f250h.f289m);
                tVar.f255m = tVar.f250h.f281e;
                E.h hVar3 = new E.h();
                hVar3.b = new HashSet();
                hVar3.f173c = tVar;
                hVar3.f172a = new E[]{new B(tVar.getBinaryMessenger()), new A.a(new T.c(tVar.getBinaryMessenger()))};
                new C0.x(tVar.getBinaryMessenger()).f115c = hVar3;
                tVar.f256n = hVar3;
                tVar.f257o = new C0005b(tVar.f250h.b, false);
                io.flutter.view.k kVar2 = new io.flutter.view.k(tVar, cVar3.f282f, (AccessibilityManager) tVar.getContext().getSystemService("accessibility"), tVar.getContext().getContentResolver(), tVar.f250h.f293r);
                tVar.p = kVar2;
                kVar2.f999s = tVar.f261t;
                zIsEnabled = kVar2.f984c.isEnabled();
                boolean zIsTouchExplorationEnabled = tVar.p.f984c.isTouchExplorationEnabled();
                if (tVar.f250h.b.f765a.getIsSoftwareRenderingEnabled()) {
                    tVar.setWillNotDraw(false);
                } else {
                    if (!zIsEnabled || zIsTouchExplorationEnabled) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tVar.setWillNotDraw(z2);
                }
                L.c cVar5 = tVar.f250h;
                io.flutter.plugin.platform.n nVar3 = cVar5.f293r;
                nVar3.f865h.f832a = tVar.p;
                nVar3.b = new C0005b(cVar5.b, true);
                tVar.f253k.b.restartInput(tVar);
                tVar.d();
                tVar.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, tVar.f262u);
                tVar.e();
                nVar = cVar3.f293r;
                nVar.f861d = tVar;
                i2 = 0;
                i3 = 0;
                it = tVar.f251i.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (tVar.f249g) {
                    c0010g.a();
                }
            } else if (cVar3 != tVar.f250h) {
                tVar.a();
                tVar.f250h = cVar3;
                lVar = cVar3.b;
                tVar.f249g = lVar.f767d;
                tVar.f246d.a(lVar);
                c0010g = tVar.f263v;
                lVar.f765a.addIsDisplayingFlutterUiListener(c0010g);
                if (lVar.f767d) {
                    c0010g.a();
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    tVar.f252j = new A.a(tVar, tVar.f250h.f284h);
                }
                L.c cVar6 = tVar.f250h;
                tVar.f253k = new io.flutter.plugin.editing.k(tVar, cVar6.f292q, cVar6.f289m, cVar6.f293r);
                TextServicesManager textServicesManager2 = (TextServicesManager) tVar.getContext().getSystemService("textservices");
                tVar.f258q = textServicesManager2;
                tVar.f254l = new io.flutter.plugin.editing.g(textServicesManager2, tVar.f250h.f291o);
                new A.a(tVar, tVar.f253k.b, tVar.f250h.f289m);
                tVar.f255m = tVar.f250h.f281e;
                E.h hVar4 = new E.h();
                hVar4.b = new HashSet();
                hVar4.f173c = tVar;
                hVar4.f172a = new E[]{new B(tVar.getBinaryMessenger()), new A.a(new T.c(tVar.getBinaryMessenger()))};
                new C0.x(tVar.getBinaryMessenger()).f115c = hVar4;
                tVar.f256n = hVar4;
                tVar.f257o = new C0005b(tVar.f250h.b, false);
                io.flutter.view.k kVar3 = new io.flutter.view.k(tVar, cVar3.f282f, (AccessibilityManager) tVar.getContext().getSystemService("accessibility"), tVar.getContext().getContentResolver(), tVar.f250h.f293r);
                tVar.p = kVar3;
                kVar3.f999s = tVar.f261t;
                zIsEnabled = kVar3.f984c.isEnabled();
                boolean zIsTouchExplorationEnabled2 = tVar.p.f984c.isTouchExplorationEnabled();
                if (tVar.f250h.b.f765a.getIsSoftwareRenderingEnabled()) {
                    if (zIsEnabled) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    tVar.setWillNotDraw(z2);
                } else {
                    tVar.setWillNotDraw(false);
                }
                L.c cVar7 = tVar.f250h;
                io.flutter.plugin.platform.n nVar4 = cVar7.f293r;
                nVar4.f865h.f832a = tVar.p;
                nVar4.b = new C0005b(cVar7.b, true);
                tVar.f253k.b.restartInput(tVar);
                tVar.d();
                tVar.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, tVar.f262u);
                tVar.e();
                nVar = cVar3.f293r;
                nVar.f861d = tVar;
                i2 = 0;
                while (true) {
                    sparseArray = nVar.f871n;
                    if (i2 < sparseArray.size()) {
                        break;
                        break;
                    } else {
                        nVar.f861d.addView((io.flutter.plugin.platform.i) sparseArray.valueAt(i2));
                        i2++;
                    }
                }
                i3 = 0;
                while (true) {
                    sparseArray2 = nVar.f869l;
                    if (i3 < sparseArray2.size()) {
                        break;
                        break;
                    } else {
                        nVar.f861d.addView((P.b) sparseArray2.valueAt(i3));
                        i3++;
                    }
                }
                while (true) {
                    sparseArray3 = nVar.f868k;
                    if (i5 < sparseArray3.size()) {
                        break;
                        break;
                    } else {
                        ((io.flutter.plugin.platform.g) sparseArray3.valueAt(i5)).getClass();
                        i5++;
                    }
                }
                it = tVar.f251i.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (tVar.f249g) {
                    c0010g.a();
                }
            }
            c0012i4.f219c.setId(f212e);
            if (z3) {
                t tVar2 = c0012i4.f219c;
                if (c0012i4.f218a.c() != 1) {
                    throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
                }
                if (c0012i4.f221e != null) {
                    tVar2.getViewTreeObserver().removeOnPreDrawListener(c0012i4.f221e);
                }
                c0012i4.f221e = new ViewTreeObserverOnPreDrawListenerC0011h(c0012i4, tVar2);
                tVar2.getViewTreeObserver().addOnPreDrawListener(c0012i4.f221e);
            }
            setContentView(c0012i4.f219c);
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(1073741824);
            window.getDecorView().setSystemUiVisibility(1280);
        } catch (Throwable th4) {
            try {
                Trace.endSection();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (k("onDestroy")) {
            this.b.e();
            this.b.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f215d);
            this.f213a = false;
        }
        C0012i c0012i = this.b;
        if (c0012i != null) {
            c0012i.f218a = null;
            c0012i.b = null;
            c0012i.f219c = null;
            c0012i.f220d = null;
            this.b = null;
        }
        this.f214c.d(androidx.lifecycle.f.ON_DESTROY);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (k("onNewIntent")) {
            C0012i c0012i = this.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            L.e eVar = cVar.f280d;
            if (eVar.e()) {
                p004c0.a.b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) eVar.f306f.f299e).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            }
            String strD = c0012i.d(intent);
            if (strD == null || strD.isEmpty()) {
                return;
            }
            T.b bVar = c0012i.b.f285i;
            bVar.getClass();
            HashMap map = new HashMap();
            map.put("location", strD);
            bVar.f371a.g("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (k("onPause")) {
            C0012i c0012i = this.b;
            c0012i.c();
            c0012i.f218a.getClass();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                T.d dVar = cVar.f283g;
                dVar.a(3, dVar.f374c);
            }
        }
        this.f214c.d(androidx.lifecycle.f.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (k("onPostResume")) {
            C0012i c0012i = this.b;
            c0012i.c();
            if (c0012i.b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            io.flutter.plugin.platform.f fVar = c0012i.f220d;
            if (fVar != null) {
                fVar.b();
            }
            c0012i.b.f293r.j();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (!k("onRequestPermissionsResult")) {
            return;
        }
        C0012i c0012i = this.b;
        c0012i.c();
        if (c0012i.b == null) {
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        Arrays.toString(strArr);
        Arrays.toString(iArr);
        L.e eVar = c0012i.b.f280d;
        if (!eVar.e()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
            return;
        }
        p004c0.a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
        try {
            Iterator it = ((HashSet) eVar.f306f.f297c).iterator();
            while (true) {
                boolean z2 = false;
                while (true) {
                    if (!it.hasNext()) {
                        Trace.endSection();
                        return;
                    }
                    Z.g gVar = (Z.g) it.next();
                    gVar.getClass();
                    boolean z3 = iArr.length > 0 && iArr[0] == 0;
                    if (i2 != 2345) {
                        if (i2 != 2355) {
                            if (z2) {
                            }
                        } else if (z3) {
                            gVar.j();
                        }
                        z2 = true;
                    } else if (z3) {
                        gVar.i();
                    }
                    if (!z3 && (i2 == 2345 || i2 == 2355)) {
                        gVar.b("camera_access_denied", "The user did not allow camera access.");
                    }
                    z2 = true;
                }
            }
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f214c.d(androidx.lifecycle.f.ON_RESUME);
        if (k("onResume")) {
            C0012i c0012i = this.b;
            c0012i.c();
            c0012i.f218a.getClass();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                T.d dVar = cVar.f283g;
                dVar.a(2, dVar.f374c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (k("onSaveInstanceState")) {
            C0012i c0012i = this.b;
            c0012i.c();
            if (c0012i.f218a.j()) {
                bundle.putByteArray("framework", c0012i.b.f287k.b);
            }
            c0012i.f218a.getClass();
            Bundle bundle2 = new Bundle();
            L.e eVar = c0012i.b.f280d;
            if (eVar.e()) {
                p004c0.a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) eVar.f306f.f301g).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (c0012i.f218a.d() == null || c0012i.f218a.i()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", c0012i.f218a.f213a);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        String string;
        super.onStart();
        this.f214c.d(androidx.lifecycle.f.ON_START);
        if (k("onStart")) {
            C0012i c0012i = this.b;
            c0012i.c();
            if (c0012i.f218a.d() == null && !c0012i.b.f279c.b) {
                String strF = c0012i.f218a.f();
                if (strF == null) {
                    AbstractActivityC0009f abstractActivityC0009f = c0012i.f218a;
                    abstractActivityC0009f.getClass();
                    strF = c0012i.d(abstractActivityC0009f.getIntent());
                    if (strF == null) {
                        strF = "/";
                    }
                }
                AbstractActivityC0009f abstractActivityC0009f2 = c0012i.f218a;
                abstractActivityC0009f2.getClass();
                try {
                    Bundle bundleG = abstractActivityC0009f2.g();
                    string = bundleG != null ? bundleG.getString("io.flutter.EntrypointUri") : null;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                c0012i.f218a.e();
                c0012i.b.f285i.f371a.g("setInitialRoute", strF, null);
                String strB = c0012i.f218a.b();
                if (strB == null || strB.isEmpty()) {
                    strB = (String) ((O.e) E.h.f().f172a).f355d.f321d;
                }
                c0012i.b.f279c.d(string == null ? new M.a(strB, c0012i.f218a.e()) : new M.a(strB, string, c0012i.f218a.e()), (List) c0012i.f218a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = c0012i.f226j;
            if (num != null) {
                c0012i.f219c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (k("onStop")) {
            C0012i c0012i = this.b;
            c0012i.c();
            c0012i.f218a.getClass();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                T.d dVar = cVar.f283g;
                dVar.a(5, dVar.f374c);
            }
            c0012i.f226j = Integer.valueOf(c0012i.f219c.getVisibility());
            c0012i.f219c.setVisibility(8);
            L.c cVar2 = c0012i.b;
            if (cVar2 != null) {
                cVar2.b.e(40);
            }
        }
        this.f214c.d(androidx.lifecycle.f.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        if (k("onTrimMemory")) {
            C0012i c0012i = this.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                if (c0012i.f224h && i2 >= 10) {
                    FlutterJNI flutterJNI = (FlutterJNI) cVar.f279c.f320c;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    T.c cVar2 = c0012i.b.p;
                    cVar2.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    cVar2.f372a.d(map, null);
                }
                c0012i.b.b.e(i2);
                io.flutter.plugin.platform.n nVar = c0012i.b.f293r;
                if (i2 < 40) {
                    nVar.getClass();
                    return;
                }
                Iterator it = nVar.f866i.values().iterator();
                while (it.hasNext()) {
                    ((io.flutter.plugin.platform.y) it.next()).f901h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (k("onUserLeaveHint")) {
            C0012i c0012i = this.b;
            c0012i.c();
            L.c cVar = c0012i.b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            L.e eVar = cVar.f280d;
            if (!eVar.e()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            p004c0.a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) eVar.f306f.f300f).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (k("onWindowFocusChanged")) {
            C0012i c0012i = this.b;
            c0012i.c();
            c0012i.f218a.getClass();
            L.c cVar = c0012i.b;
            if (cVar != null) {
                T.d dVar = cVar.f283g;
                if (z2) {
                    dVar.a(dVar.f373a, true);
                } else {
                    dVar.a(dVar.f373a, false);
                }
            }
        }
    }
}
