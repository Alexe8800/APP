package io.flutter.plugin.platform;

import K.C0005b;
import K.C0014k;
import K.L;
import android.app.Activity;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import p002b0.C0034t;
import p002b0.C0035u;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Class[] f858w = {SurfaceView.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f859a;
    public C0005b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public K.t f861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.flutter.plugin.editing.k f863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A.a f864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SparseArray f868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SparseArray f869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseArray f870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f871n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashSet f874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashSet f875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.a f876t;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f872o = 0;
    public boolean p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f873q = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f877u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final m f878v = new m(this);

    public n() {
        m mVar = new m();
        mVar.f857a = new HashMap();
        this.f859a = mVar;
        this.f866i = new HashMap();
        this.f865h = new a();
        this.f867j = new HashMap();
        this.f870m = new SparseArray();
        this.f874r = new HashSet();
        this.f875s = new HashSet();
        this.f871n = new SparseArray();
        this.f868k = new SparseArray();
        this.f869l = new SparseArray();
        if (A.a.f0e == null) {
            A.a.f0e = new A.a(3);
        }
        this.f876t = A.a.f0e;
    }

    public static void a(n nVar, T.h hVar) {
        nVar.getClass();
        int i2 = hVar.f391g;
        if (i2 == 0 || i2 == 1) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + i2 + "(view id: " + hVar.f386a + ")");
    }

    public static void d(int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= i2) {
            return;
        }
        throw new IllegalStateException("Trying to use platform views with API " + i3 + ", required API level is: " + i2);
    }

    public static h i(io.flutter.embedding.engine.renderer.l lVar) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29) {
            return i2 >= 29 ? new c(lVar.b()) : new u(lVar.d());
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerC = lVar.c();
        m mVar = new m();
        mVar.f857a = textureRegistry$SurfaceProducerC;
        return mVar;
    }

    public final g b(T.h hVar, boolean z2) {
        g c0034t;
        HashMap map = (HashMap) this.f859a.f857a;
        String str = hVar.b;
        C0035u c0035u = (C0035u) map.get(str);
        if (c0035u == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = hVar.f393i;
        Object objA = byteBuffer != null ? c0035u.f658a.a(byteBuffer) : null;
        if (z2) {
            new MutableContextWrapper(this.f860c);
        }
        Integer num = (Integer) objA;
        if (num == null) {
            throw new IllegalStateException("An identifier is required to retrieve a View instance.");
        }
        Object objE = c0035u.b.e(num.intValue());
        if (objE instanceof g) {
            c0034t = (g) objE;
        } else {
            if (!(objE instanceof View)) {
                throw new IllegalStateException("Unable to find a PlatformView or View instance: " + objA + ", " + objE);
            }
            c0034t = new C0034t((View) objE);
        }
        View view = c0034t.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(hVar.f391g);
        this.f868k.put(hVar.f386a, c0034t);
        return c0034t;
    }

    public final void c() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f870m;
            if (i2 >= sparseArray.size()) {
                return;
            }
            d dVar = (d) sparseArray.valueAt(i2);
            dVar.d();
            dVar.f228a.close();
            i2++;
        }
    }

    public final void e(boolean z2) {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f870m;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            d dVar = (d) sparseArray.valueAt(i2);
            if (this.f874r.contains(Integer.valueOf(iKeyAt))) {
                L.c cVar = this.f861d.f250h;
                if (cVar != null) {
                    dVar.a(cVar.b);
                }
                z2 &= dVar.e();
            } else {
                if (!this.p) {
                    dVar.d();
                }
                dVar.setVisibility(8);
                this.f861d.removeView(dVar);
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f869l;
            if (i3 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i3);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f875s.contains(Integer.valueOf(iKeyAt2)) || (!z2 && this.f873q)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i3++;
        }
    }

    public final float f() {
        return this.f860c.getResources().getDisplayMetrics().density;
    }

    public final View g(int i2) {
        if (m(i2)) {
            return ((y) this.f866i.get(Integer.valueOf(i2))).a();
        }
        g gVar = (g) this.f868k.get(i2);
        if (gVar == null) {
            return null;
        }
        return gVar.getView();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.n] */
    public final void h() {
        if (!this.f873q || this.p) {
            return;
        }
        K.t tVar = this.f861d;
        tVar.f246d.c();
        C0014k c0014k = tVar.f245c;
        if (c0014k == null) {
            C0014k c0014k2 = new C0014k(tVar.getContext(), tVar.getWidth(), tVar.getHeight(), 1);
            tVar.f245c = c0014k2;
            tVar.addView(c0014k2);
        } else {
            c0014k.g(tVar.getWidth(), tVar.getHeight());
        }
        tVar.f247e = tVar.f246d;
        C0014k c0014k3 = tVar.f245c;
        tVar.f246d = c0014k3;
        L.c cVar = tVar.f250h;
        if (cVar != null) {
            c0014k3.a(cVar.b);
        }
        this.p = true;
    }

    public final void j() {
        for (y yVar : this.f866i.values()) {
            int width = yVar.f899f.getWidth();
            h hVar = yVar.f899f;
            int height = hVar.getHeight();
            boolean zIsFocused = yVar.a().isFocused();
            s sVarDetachState = yVar.f895a.detachState();
            yVar.f901h.setSurface(null);
            yVar.f901h.release();
            yVar.f901h = ((DisplayManager) yVar.b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + yVar.f898e, width, height, yVar.f897d, hVar.getSurface(), 0, y.f894i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(yVar.b, yVar.f901h.getDisplay(), yVar.f896c, sVarDetachState, yVar.f900g, zIsFocused);
            singleViewPresentation.show();
            yVar.f895a.cancel();
            yVar.f895a = singleViewPresentation;
        }
    }

    public final MotionEvent k(float f2, T.j jVar, boolean z2) {
        PriorityQueue priorityQueue;
        LongSparseArray longSparseArray;
        long j2;
        L l2 = new L(jVar.p);
        while (true) {
            A.a aVar = this.f876t;
            priorityQueue = (PriorityQueue) aVar.f3d;
            boolean zIsEmpty = priorityQueue.isEmpty();
            longSparseArray = (LongSparseArray) aVar.f2c;
            j2 = l2.f204a;
            if (zIsEmpty || ((Long) priorityQueue.peek()).longValue() >= j2) {
                break;
            }
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j2) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j2);
        longSparseArray.remove(j2);
        List<List> list = (List) jVar.f401g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d2 = f2;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d2);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d2);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d2);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d2);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d2);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d2);
            arrayList.add(pointerCoords);
        }
        int i2 = jVar.f399e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i2]);
        if (!z2 && motionEvent != null) {
            if (pointerCoordsArr.length >= 1) {
                motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
            }
            return motionEvent;
        }
        List<List> list3 = (List) jVar.f400f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        return MotionEvent.obtain(jVar.b.longValue(), jVar.f397c.longValue(), jVar.f398d, jVar.f399e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i2]), pointerCoordsArr, jVar.f402h, jVar.f403i, jVar.f404j, jVar.f405k, jVar.f406l, jVar.f407m, jVar.f408n, jVar.f409o);
    }

    public final int l(double d2) {
        return (int) Math.round(d2 * ((double) f()));
    }

    public final boolean m(int i2) {
        return this.f866i.containsKey(Integer.valueOf(i2));
    }
}
