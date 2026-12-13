package K;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import x0.AbstractC0041a;
import x0.AbstractC0059t;
import x0.AbstractC0064y;
import x0.C0057q;
import x0.N;
import x0.Y;

/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout implements W.a, F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f244a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0014k f245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L.c f250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A.a f252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.flutter.plugin.editing.k f253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public io.flutter.plugin.editing.g f254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public V.a f255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E.h f256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0005b f257o;
    public io.flutter.view.k p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextServicesManager f258q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0.x f259r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.k f260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0.x f261t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final r f262u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0010g f263v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public B.i f264w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public v f265x;

    public t(AbstractActivityC0009f abstractActivityC0009f, m mVar) {
        super(abstractActivityC0009f, null);
        this.f248f = new HashSet();
        this.f251i = new HashSet();
        this.f260s = new io.flutter.embedding.engine.renderer.k();
        this.f261t = new C0.x(2, this);
        this.f262u = new r(this, new Handler(Looper.getMainLooper()), 0);
        this.f263v = new C0010g(2, this);
        this.f265x = new v();
        this.f244a = mVar;
        this.f246d = mVar;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [android.view.View, io.flutter.embedding.engine.renderer.n] */
    public final void a() {
        SparseArray sparseArray;
        Objects.toString(this.f250h);
        if (c()) {
            Iterator it = this.f251i.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f262u);
            io.flutter.plugin.platform.n nVar = this.f250h.f293r;
            int i2 = 0;
            while (true) {
                SparseArray sparseArray2 = nVar.f871n;
                if (i2 >= sparseArray2.size()) {
                    break;
                }
                nVar.f861d.removeView((io.flutter.plugin.platform.i) sparseArray2.valueAt(i2));
                i2++;
            }
            int i3 = 0;
            while (true) {
                SparseArray sparseArray3 = nVar.f869l;
                if (i3 >= sparseArray3.size()) {
                    break;
                }
                nVar.f861d.removeView((P.b) sparseArray3.valueAt(i3));
                i3++;
            }
            nVar.c();
            if (nVar.f861d == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i4 = 0;
                while (true) {
                    sparseArray = nVar.f870m;
                    if (i4 >= sparseArray.size()) {
                        break;
                    }
                    nVar.f861d.removeView((View) sparseArray.valueAt(i4));
                    i4++;
                }
                sparseArray.clear();
            }
            nVar.f861d = null;
            nVar.p = false;
            int i5 = 0;
            while (true) {
                SparseArray sparseArray4 = nVar.f868k;
                if (i5 >= sparseArray4.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i5)).getClass();
                i5++;
            }
            this.f250h.f293r.f865h.f832a = null;
            io.flutter.view.k kVar = this.p;
            kVar.f1001u = true;
            kVar.f986e.f865h.f832a = null;
            kVar.f999s = null;
            AccessibilityManager accessibilityManager = kVar.f984c;
            accessibilityManager.removeAccessibilityStateChangeListener(kVar.f1003w);
            accessibilityManager.removeTouchExplorationStateChangeListener(kVar.f1004x);
            kVar.f987f.unregisterContentObserver(kVar.f1005y);
            E.h hVar = kVar.b;
            hVar.f173c = null;
            ((FlutterJNI) hVar.b).setAccessibilityDelegate(null);
            this.p = null;
            this.f253k.b.restartInput(this);
            this.f253k.c();
            int size = ((HashSet) this.f256n.b).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + String.valueOf(size) + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar = this.f254l;
            if (gVar != null) {
                gVar.f805a.f115c = null;
                SpellCheckerSession spellCheckerSession = gVar.f806c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            A.a aVar = this.f252j;
            if (aVar != null) {
                ((C0.x) aVar.f3d).f115c = null;
            }
            io.flutter.embedding.engine.renderer.l lVar = this.f250h.b;
            this.f249g = false;
            lVar.f765a.removeIsDisplayingFlutterUiListener(this.f263v);
            lVar.g();
            lVar.f765a.setSemanticsEnabled(false);
            View view = this.f247e;
            if (view != null && this.f246d == this.f245c) {
                this.f246d = view;
            }
            this.f246d.d();
            C0014k c0014k = this.f245c;
            if (c0014k != null) {
                c0014k.f228a.close();
                removeView(this.f245c);
                this.f245c = null;
            }
            this.f247e = null;
            this.f250h = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        Q.a aVar;
        Q.a aVar2;
        io.flutter.plugin.editing.k kVar = this.f253k;
        if (Build.VERSION.SDK_INT < 26) {
            kVar.getClass();
            return;
        }
        T.o oVar = kVar.f822f;
        if (oVar == null || kVar.f823g == null || (aVar = oVar.f428j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            T.o oVar2 = (T.o) kVar.f823g.get(sparseArray.keyAt(i2));
            if (oVar2 != null && (aVar2 = oVar2.f428j) != null) {
                String string = AbstractC0004a.g(sparseArray.valueAt(i2)).getTextValue().toString();
                T.q qVar = new T.q(string, string.length(), string.length(), -1, -1);
                String str = (String) aVar2.f368a;
                if (str.equals((String) aVar.f368a)) {
                    kVar.f824h.f(qVar);
                } else {
                    map.put(str, qVar);
                }
            }
        }
        int i3 = kVar.f821e.b;
        A.a aVar3 = kVar.f820d;
        aVar3.getClass();
        String.valueOf(map.size());
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            T.q qVar2 = (T.q) entry.getValue();
            map2.put((String) entry.getKey(), A.a.j(qVar2.f433a, qVar2.b, qVar2.f434c, -1, -1));
        }
        ((E.h) aVar3.f2c).g("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i3), map2), null);
    }

    public final void b() {
        m mVar = this.f244a;
        if (mVar != null) {
            addView(mVar);
        } else {
            o oVar = this.b;
            if (oVar != null) {
                addView(oVar);
            } else {
                addView(this.f245c);
            }
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.n] */
    public final boolean c() {
        L.c cVar = this.f250h;
        if (cVar != null) {
            if (cVar.b == this.f246d.getAttachedRenderer()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        L.c cVar = this.f250h;
        if (cVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        io.flutter.plugin.platform.n nVar = cVar.f293r;
        if (view == null) {
            nVar.getClass();
            return false;
        }
        HashMap map = nVar.f867j;
        if (!map.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) map.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    public final void d() {
        boolean z2;
        String str;
        char c2 = (getResources().getConfiguration().uiMode & 48) == 32 ? (char) 2 : (char) 1;
        TextServicesManager textServicesManager = this.f258q;
        if (textServicesManager != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                z2 = this.f258q.isSpellCheckerEnabled() && textServicesManager.getEnabledSpellCheckerInfos().stream().anyMatch(new q());
            }
        }
        Q.a aVar = this.f250h.f290n.f419a;
        HashMap map = new HashMap();
        map.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        map.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z2));
        map.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1));
        map.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        if (c2 == 1) {
            str = "light";
        } else {
            if (c2 != 2) {
                throw null;
            }
            str = "dark";
        }
        map.put("platformBrightness", str);
        Objects.toString(map.get("textScaleFactor"));
        Objects.toString(map.get("alwaysUse24HourFormat"));
        Objects.toString(map.get("platformBrightness"));
        if (!(Build.VERSION.SDK_INT >= 34) || displayMetrics == null) {
            aVar.d(map, null);
            return;
        }
        T.m mVar = new T.m(displayMetrics);
        E.h hVar = T.n.b;
        ((ConcurrentLinkedQueue) hVar.f172a).add(mVar);
        T.m mVar2 = (T.m) hVar.f173c;
        hVar.f173c = mVar;
        A.a aVar2 = mVar2 != null ? new A.a(9, hVar, mVar2) : null;
        map.put("configurationId", Integer.valueOf(mVar.f418a));
        aVar.d(map, aVar2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (c() && this.f256n.e(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.k kVar = this.f260s;
        kVar.f749a = f2;
        kVar.p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.l lVar = this.f250h.b;
        lVar.getClass();
        if (kVar.b <= 0 || kVar.f750c <= 0 || kVar.f749a <= 0.0f) {
            return;
        }
        ArrayList arrayList = kVar.f763q;
        arrayList.size();
        ArrayList arrayList2 = kVar.f764r;
        arrayList2.size();
        int size = arrayList2.size() + arrayList.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            io.flutter.embedding.engine.renderer.c cVar = (io.flutter.embedding.engine.renderer.c) arrayList.get(i2);
            int i3 = i2 * 4;
            Rect rect = cVar.f735a;
            iArr[i3] = rect.left;
            iArr[i3 + 1] = rect.top;
            iArr[i3 + 2] = rect.right;
            iArr[i3 + 3] = rect.bottom;
            iArr2[i2] = p019r.d.a(cVar.b);
            iArr3[i2] = p019r.d.a(cVar.f736c);
        }
        int size2 = arrayList.size() * 4;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            io.flutter.embedding.engine.renderer.c cVar2 = (io.flutter.embedding.engine.renderer.c) arrayList2.get(i4);
            int i5 = (i4 * 4) + size2;
            Rect rect2 = cVar2.f735a;
            iArr[i5] = rect2.left;
            iArr[i5 + 1] = rect2.top;
            iArr[i5 + 2] = rect2.right;
            iArr[i5 + 3] = rect2.bottom;
            iArr2[arrayList.size() + i4] = p019r.d.a(cVar2.b);
            iArr3[arrayList.size() + i4] = p019r.d.a(cVar2.f736c);
        }
        lVar.f765a.setViewportMetrics(kVar.f749a, kVar.b, kVar.f750c, kVar.f751d, kVar.f752e, kVar.f753f, kVar.f754g, kVar.f755h, kVar.f756i, kVar.f757j, kVar.f758k, kVar.f759l, kVar.f760m, kVar.f761n, kVar.f762o, kVar.p, iArr, iArr2, iArr3);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.k kVar = this.p;
        if (kVar == null || !kVar.f984c.isEnabled()) {
            return null;
        }
        return this.p;
    }

    public L.c getAttachedFlutterEngine() {
        return this.f250h;
    }

    public U.f getBinaryMessenger() {
        return this.f250h.f279c;
    }

    public C0014k getCurrentImageSurface() {
        return this.f245c;
    }

    public io.flutter.embedding.engine.renderer.k getViewportMetrics() {
        return this.f260s;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0131  */
    /* JADX WARN: Code duplicated, block: B:33:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x0179  */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        char c2;
        int systemWindowInsetBottom;
        Window window;
        DisplayCutout displayCutout;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.k kVar = this.f260s;
        if (i2 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            kVar.f759l = systemGestureInsets.top;
            kVar.f760m = systemGestureInsets.right;
            kVar.f761n = systemGestureInsets.bottom;
            kVar.f762o = systemGestureInsets.left;
        }
        boolean z2 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z3 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i2 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            kVar.f751d = insets.top;
            kVar.f752e = insets.right;
            kVar.f753f = insets.bottom;
            kVar.f754g = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            kVar.f755h = insets2.top;
            kVar.f756i = insets2.right;
            kVar.f757j = insets2.bottom;
            kVar.f758k = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            kVar.f759l = insets3.top;
            kVar.f760m = insets3.right;
            kVar.f761n = insets3.bottom;
            kVar.f762o = insets3.left;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                Insets waterfallInsets = displayCutout2.getWaterfallInsets();
                kVar.f751d = Math.max(Math.max(kVar.f751d, waterfallInsets.top), displayCutout2.getSafeInsetTop());
                kVar.f752e = Math.max(Math.max(kVar.f752e, waterfallInsets.right), displayCutout2.getSafeInsetRight());
                kVar.f753f = Math.max(Math.max(kVar.f753f, waterfallInsets.bottom), displayCutout2.getSafeInsetBottom());
                kVar.f754g = Math.max(Math.max(kVar.f754g, waterfallInsets.left), displayCutout2.getSafeInsetLeft());
            }
        } else {
            if (z3) {
                c2 = 1;
            } else {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation != 2) {
                    c2 = 1;
                } else {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        c2 = 3;
                    } else if (rotation == 3) {
                        if (i2 >= 23) {
                            c2 = 2;
                        } else {
                            c2 = 3;
                        }
                    } else if (rotation == 0 || rotation == 2) {
                        c2 = 4;
                    } else {
                        c2 = 1;
                    }
                }
            }
            kVar.f751d = z2 ? windowInsets.getSystemWindowInsetTop() : 0;
            kVar.f752e = (c2 == 3 || c2 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
            if (!z3) {
                systemWindowInsetBottom = 0;
            } else if ((((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * 0.18d ? 0 : windowInsets.getSystemWindowInsetBottom()) == 0) {
                systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            } else {
                systemWindowInsetBottom = 0;
            }
            kVar.f753f = systemWindowInsetBottom;
            kVar.f754g = (c2 == 2 || c2 == 4) ? 0 : windowInsets.getSystemWindowInsetLeft();
            kVar.f755h = 0;
            kVar.f756i = 0;
            kVar.f757j = ((double) windowInsets.getSystemWindowInsetBottom()) < ((double) getRootView().getHeight()) * 0.18d ? 0 : windowInsets.getSystemWindowInsetBottom();
            kVar.f758k = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i2 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                rect.toString();
                arrayList.add(new io.flutter.embedding.engine.renderer.c(rect, 4, 1));
            }
        }
        ArrayList arrayList2 = kVar.f764r;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (Build.VERSION.SDK_INT >= 35) {
            v vVar = this.f265x;
            Context context2 = getContext();
            vVar.getClass();
            Activity activityG = p000a.a.g(context2);
            WindowInsets rootWindowInsets = null;
            if (activityG != null && (window = activityG.getWindow()) != null) {
                rootWindowInsets = window.getDecorView().getRootWindowInsets();
            }
            List listEmptyList = rootWindowInsets == null ? Collections.emptyList() : rootWindowInsets.getBoundingRects(WindowInsets.Type.captionBar());
            int iMax = kVar.f751d;
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((Rect) it.next()).bottom);
            }
            kVar.f751d = iMax;
        }
        e();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0.x xVar;
        g0.j jVar = g0.j.b;
        int i2 = 1;
        super.onAttachedToWindow();
        try {
            B.g gVar = B.h.f47a;
            Context context = getContext();
            gVar.getClass();
            xVar = new C0.x(3, new A.a(B.g.a(context)));
        } catch (NoClassDefFoundError unused) {
            xVar = null;
        }
        this.f259r = xVar;
        Activity activityG = p000a.a.g(getContext());
        C0.x xVar2 = this.f259r;
        if (xVar2 == null || activityG == null) {
            return;
        }
        this.f264w = new B.i(i2, this);
        Context context2 = getContext();
        Executor executorA = Build.VERSION.SDK_INT >= 28 ? p012j.a.a(context2) : new p015m.a(new Handler(context2.getMainLooper()));
        B.i iVar = this.f264w;
        A.a aVar = (A.a) xVar2.f115c;
        p0.h.e(executorA, "executor");
        p0.h.e(iVar, "consumer");
        B.b bVar = (B.b) aVar.f2c;
        bVar.getClass();
        A0.b bVar2 = new A0.b(new B.k(bVar, activityG, null), jVar, -2, 1);
        D0.d dVar = AbstractC0064y.f1270a;
        y0.c cVar = C0.p.f106a;
        if (cVar.h(C0057q.f1257c) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + cVar).toString());
        }
        if (!cVar.equals(jVar)) {
            g0.i iVarD = cVar.d(jVar);
            if (!p0.h.a(iVarD, jVar)) {
                bVar2 = new A0.b(bVar2.f11f, iVarD, -2, 1);
            }
        }
        A.a aVar2 = (A.a) aVar.f3d;
        aVar2.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) aVar2.f2c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) aVar2.f3d;
        try {
            if (linkedHashMap.get(iVar) == null) {
                x0.F f2 = new x0.F(executorA);
                C0.e eVar = new C0.e(f2.h(C0057q.f1257c) != null ? f2 : p000a.a.p(f2, new N(null)));
                p026z.a aVar3 = new p026z.a(bVar2, iVar, null);
                AbstractC0041a y2 = new Y(AbstractC0059t.f(eVar, jVar), true);
                y2.M(1, y2, aVar3);
                linkedHashMap.put(iVar, y2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f250h != null) {
            this.f255m.b(configuration);
            d();
            p000a.a.d(getContext(), this.f250h);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i2;
        int i3;
        int i4;
        if (!c()) {
            return super.onCreateInputConnection(editorInfo);
        }
        io.flutter.plugin.editing.k kVar = this.f253k;
        E.h hVar = this.f256n;
        io.flutter.plugin.editing.j jVar = kVar.f821e;
        int i5 = jVar.f817a;
        if (i5 == 1) {
            kVar.f826j = null;
            return null;
        }
        int i6 = 4;
        if (i5 == 4) {
            return null;
        }
        if (i5 == 3) {
            if (kVar.f831o) {
                return kVar.f826j;
            }
            InputConnection inputConnectionOnCreateInputConnection = kVar.f827k.g(jVar.b).onCreateInputConnection(editorInfo);
            kVar.f826j = inputConnectionOnCreateInputConnection;
            return inputConnectionOnCreateInputConnection;
        }
        T.o oVar = kVar.f822f;
        T.p pVar = oVar.f425g;
        int i7 = pVar.f431a;
        if (i7 != 2) {
            if (i7 == 5) {
                int i8 = pVar.b ? 4098 : 2;
                if (pVar.f432c) {
                    i2 = i8 | 8192;
                    i6 = i2;
                } else {
                    i6 = i8;
                }
            } else if (i7 == 6) {
                i6 = 3;
            } else if (i7 == 11) {
                i6 = 0;
            } else {
                if (i7 == 7) {
                    i2 = 131073;
                } else if (i7 == 8 || i7 == 13) {
                    i2 = 33;
                } else if (i7 == 9 || i7 == 12) {
                    i2 = 17;
                } else if (i7 == 10) {
                    i2 = 145;
                } else if (i7 == 3) {
                    i2 = 97;
                } else {
                    i2 = i7 == 4 ? 113 : 1;
                }
                if (oVar.f420a) {
                    i3 = 524416;
                } else {
                    if (oVar.b) {
                        i2 |= 32768;
                    }
                    if (oVar.f421c) {
                        i4 = oVar.f424f;
                        if (i4 == 1) {
                            i2 |= 4096;
                        } else if (i4 == 2) {
                            i2 |= 8192;
                        } else if (i4 == 3) {
                            i2 |= 16384;
                        }
                    } else {
                        i3 = 524432;
                    }
                    i6 = i2;
                }
                i2 |= i3;
                i4 = oVar.f424f;
                if (i4 == 1) {
                    i2 |= 4096;
                } else if (i4 == 2) {
                    i2 |= 8192;
                } else if (i4 == 3) {
                    i2 |= 16384;
                }
                i6 = i2;
            }
        }
        editorInfo.inputType = i6;
        editorInfo.imeOptions = 33554432;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && !oVar.f422d) {
            editorInfo.imeOptions = 50331648;
        }
        int iIntValue = oVar.f426h.intValue();
        T.o oVar2 = kVar.f822f;
        String str = oVar2.f427i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = iIntValue;
        }
        editorInfo.imeOptions = iIntValue | editorInfo.imeOptions;
        String[] strArr = oVar2.f429k;
        if (strArr != null) {
            if (i9 >= 25) {
                editorInfo.contentMimeTypes = strArr;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            }
        }
        if (i9 >= 34) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        io.flutter.plugin.editing.c cVar = new io.flutter.plugin.editing.c(this, kVar.f821e.b, kVar.f820d, hVar, kVar.f824h, editorInfo);
        io.flutter.plugin.editing.f fVar = kVar.f824h;
        fVar.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(fVar);
        io.flutter.plugin.editing.f fVar2 = kVar.f824h;
        fVar2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(fVar2);
        kVar.f826j = cVar;
        return cVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        B.i iVar;
        C0.x xVar = this.f259r;
        if (xVar != null && (iVar = this.f264w) != null) {
            A.a aVar = (A.a) ((A.a) xVar.f115c).f3d;
            aVar.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) aVar.f2c;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) aVar.f3d;
            try {
                x0.K k2 = (x0.K) linkedHashMap.get(iVar);
                if (k2 != null) {
                    k2.a(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f264w = null;
        this.f259r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (c()) {
            C0005b c0005b = this.f257o;
            Context context = getContext();
            c0005b.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z2 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z2) {
                int iB = C0005b.b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0005b.a(motionEvent, motionEvent.getActionIndex(), iB, 0, C0005b.f205f, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0005b.f206a.f765a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !c() ? super.onHoverEvent(motionEvent) : this.p.e(motionEvent, false);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i2);
        io.flutter.plugin.editing.k kVar = this.f253k;
        if (Build.VERSION.SDK_INT < 26) {
            kVar.getClass();
            return;
        }
        if (kVar.f823g != null) {
            String str = (String) kVar.f822f.f428j.f368a;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i3 = 0; i3 < kVar.f823g.size(); i3++) {
                int iKeyAt = kVar.f823g.keyAt(i3);
                Q.a aVar = ((T.o) kVar.f823g.valueAt(i3)).f428j;
                if (aVar != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure viewStructureNewChild = viewStructure.newChild(i3);
                    viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                    String[] strArr = (String[]) aVar.b;
                    if (strArr.length > 0) {
                        viewStructureNewChild.setAutofillHints(strArr);
                    }
                    viewStructureNewChild.setAutofillType(1);
                    viewStructureNewChild.setVisibility(0);
                    String str2 = (String) aVar.f370d;
                    if (str2 != null) {
                        viewStructureNewChild.setHint(str2);
                    }
                    if (str.hashCode() != iKeyAt || (rect = kVar.f828l) == null) {
                        viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(((T.q) aVar.f369c).f433a));
                    } else {
                        viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), kVar.f828l.height());
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(kVar.f824h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        io.flutter.embedding.engine.renderer.k kVar = this.f260s;
        kVar.b = i2;
        kVar.f750c = i3;
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f257o.d(motionEvent, C0005b.f205f);
        return true;
    }

    public void setDelegate(v vVar) {
        this.f265x = vVar;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f246d;
        if (view instanceof m) {
            ((m) view).setVisibility(i2);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(B.l lVar) {
        ?? r8 = lVar.f55a;
        ArrayList arrayList = new ArrayList();
        for (B.c cVar : r8) {
            cVar.f38a.c().toString();
            p025y.b bVar = cVar.f38a;
            int iB = bVar.b();
            B.b bVar2 = B.b.f32e;
            int i2 = 2;
            int i3 = ((iB == 0 || bVar.a() == 0) ? B.b.f31d : bVar2) == bVar2 ? 3 : 2;
            B.b bVar3 = B.b.f33f;
            B.b bVar4 = cVar.f39c;
            if (bVar4 != bVar3) {
                i2 = bVar4 == B.b.f34g ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.c(bVar.c(), i3, i2));
        }
        ArrayList arrayList2 = this.f260s.f763q;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    public t(AbstractActivityC0009f abstractActivityC0009f, o oVar) {
        super(abstractActivityC0009f, null);
        this.f248f = new HashSet();
        this.f251i = new HashSet();
        this.f260s = new io.flutter.embedding.engine.renderer.k();
        this.f261t = new C0.x(2, this);
        this.f262u = new r(this, new Handler(Looper.getMainLooper()), 0);
        this.f263v = new C0010g(2, this);
        this.f265x = new v();
        this.b = oVar;
        this.f246d = oVar;
        b();
    }
}
