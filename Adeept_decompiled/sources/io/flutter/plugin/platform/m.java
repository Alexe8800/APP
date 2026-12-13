package io.flutter.plugin.platform;

import K.AbstractActivityC0009f;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f857a;

    public /* synthetic */ m(Object obj) {
        this.f857a = obj;
    }

    @Override // io.flutter.plugin.platform.h
    public long a() {
        return ((TextureRegistry$SurfaceProducer) this.f857a).id();
    }

    @Override // io.flutter.plugin.platform.h
    public void b(int i2, int i3) {
        ((TextureRegistry$SurfaceProducer) this.f857a).setSize(i2, i3);
    }

    public void c(int i2) {
        View view;
        n nVar = (n) this.f857a;
        if (nVar.m(i2)) {
            view = ((y) nVar.f866i.get(Integer.valueOf(i2))).a();
        } else {
            g gVar = (g) nVar.f868k.get(i2);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i2);
                return;
            }
            view = gVar.getView();
        }
        if (view != null) {
            view.clearFocus();
            return;
        }
        Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00df, please report this as an issue */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.flutter.plugin.platform.k] */
    public long d(final T.h hVar) {
        h hVarI;
        int iL;
        int iL2;
        Activity activity;
        ?? r14;
        y yVar;
        int i2;
        VirtualDisplay virtualDisplayCreateVirtualDisplay;
        i iVar;
        long j2;
        final int i3 = 1;
        final n nVar = (n) this.f857a;
        n.a(nVar, hVar);
        SparseArray sparseArray = nVar.f871n;
        int i4 = hVar.f386a;
        if (sparseArray.get(i4) != null) {
            throw new IllegalStateException("Trying to create an already created platform view, view id: " + i4);
        }
        if (nVar.f862e == null) {
            throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + i4);
        }
        if (nVar.f861d == null) {
            throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: " + i4);
        }
        g gVarB = nVar.b(hVar, true);
        View view = gVarB.getView();
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        int i5 = Build.VERSION.SDK_INT;
        double d2 = hVar.f388d;
        double d3 = hVar.f387c;
        if (i5 >= 23) {
            if (p000a.a.x(view, new K.w(7, n.f858w))) {
                if (hVar.f392h == 2) {
                    n.d(19);
                    return -2L;
                }
                if (!nVar.f877u) {
                    n.d(20);
                    hVarI = n.i(nVar.f862e);
                    iL = nVar.l(d3);
                    iL2 = nVar.l(d2);
                    activity = nVar.f860c;
                    r14 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view2, boolean z2) {
                            switch (i3) {
                                case 0:
                                    T.h hVar2 = hVar;
                                    n nVar2 = nVar;
                                    int i6 = hVar2.f386a;
                                    if (!z2) {
                                        io.flutter.plugin.editing.k kVar = nVar2.f863f;
                                        if (kVar != null) {
                                            kVar.b(i6);
                                        }
                                        break;
                                    } else {
                                        E.h hVar3 = (E.h) nVar2.f864g.f2c;
                                        if (hVar3 != null) {
                                            hVar3.g("viewFocused", Integer.valueOf(i6), null);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    n nVar3 = nVar;
                                    if (!z2) {
                                        nVar3.getClass();
                                        break;
                                    } else {
                                        A.a aVar = nVar3.f864g;
                                        T.h hVar4 = hVar;
                                        E.h hVar5 = (E.h) aVar.f2c;
                                        if (hVar5 != null) {
                                            hVar5.g("viewFocused", Integer.valueOf(hVar4.f386a), null);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    };
                    v vVar = y.f894i;
                    yVar = null;
                    if (iL != 0 && iL2 != 0) {
                        DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
                        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                        hVarI.b(iL, iL2);
                        StringBuilder sb = new StringBuilder("flutter-vd#");
                        i2 = hVar.f386a;
                        sb.append(i2);
                        virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay(sb.toString(), iL, iL2, displayMetrics.densityDpi, hVarI.getSurface(), 0, y.f894i, null);
                        if (virtualDisplayCreateVirtualDisplay != null) {
                            yVar = new y(activity, nVar.f865h, virtualDisplayCreateVirtualDisplay, gVarB, hVarI, r14, i2);
                        }
                    }
                    if (yVar != null) {
                        nVar.f866i.put(Integer.valueOf(i4), yVar);
                        View view2 = gVarB.getView();
                        nVar.f867j.put(view2.getContext(), view2);
                        return hVarI.a();
                    }
                    throw new IllegalStateException("Failed creating virtual display for a " + hVar.b + " with id: " + i4);
                }
            }
        } else {
            if (hVar.f392h == 2) {
                n.d(19);
                return -2L;
            }
            if (!nVar.f877u) {
                n.d(20);
                hVarI = n.i(nVar.f862e);
                iL = nVar.l(d3);
                iL2 = nVar.l(d2);
                activity = nVar.f860c;
                r14 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view3, boolean z2) {
                        switch (i3) {
                            case 0:
                                T.h hVar2 = hVar;
                                n nVar2 = nVar;
                                int i6 = hVar2.f386a;
                                if (!z2) {
                                    io.flutter.plugin.editing.k kVar = nVar2.f863f;
                                    if (kVar != null) {
                                        kVar.b(i6);
                                    }
                                    break;
                                } else {
                                    E.h hVar3 = (E.h) nVar2.f864g.f2c;
                                    if (hVar3 != null) {
                                        hVar3.g("viewFocused", Integer.valueOf(i6), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                n nVar3 = nVar;
                                if (!z2) {
                                    nVar3.getClass();
                                    break;
                                } else {
                                    A.a aVar = nVar3.f864g;
                                    T.h hVar4 = hVar;
                                    E.h hVar5 = (E.h) aVar.f2c;
                                    if (hVar5 != null) {
                                        hVar5.g("viewFocused", Integer.valueOf(hVar4.f386a), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                v vVar2 = y.f894i;
                yVar = null;
                if (iL != 0) {
                    DisplayManager displayManager2 = (DisplayManager) activity.getSystemService("display");
                    DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
                    hVarI.b(iL, iL2);
                    StringBuilder sb2 = new StringBuilder("flutter-vd#");
                    i2 = hVar.f386a;
                    sb2.append(i2);
                    virtualDisplayCreateVirtualDisplay = displayManager2.createVirtualDisplay(sb2.toString(), iL, iL2, displayMetrics2.densityDpi, hVarI.getSurface(), 0, y.f894i, null);
                    if (virtualDisplayCreateVirtualDisplay != null) {
                        yVar = new y(activity, nVar.f865h, virtualDisplayCreateVirtualDisplay, gVarB, hVarI, r14, i2);
                    }
                }
                if (yVar != null) {
                    nVar.f866i.put(Integer.valueOf(i4), yVar);
                    View view3 = gVarB.getView();
                    nVar.f867j.put(view3.getContext(), view3);
                    return hVarI.a();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + hVar.b + " with id: " + i4);
            }
        }
        n.d(23);
        int iL3 = nVar.l(d3);
        int iL4 = nVar.l(d2);
        if (nVar.f877u) {
            iVar = new i(nVar.f860c);
            j2 = -1;
        } else {
            h hVarI2 = n.i(nVar.f862e);
            i iVar2 = new i(nVar.f860c);
            iVar2.f849f = hVarI2;
            Surface surface = hVarI2.getSurface();
            if (surface != null) {
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    throw th;
                }
            }
            long jA = hVarI2.a();
            iVar = iVar2;
            j2 = jA;
        }
        iVar.setTouchProcessor(nVar.b);
        h hVar2 = iVar.f849f;
        if (hVar2 != null) {
            hVar2.b(iL3, iL4);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iL3, iL4);
        int iL5 = nVar.l(hVar.f389e);
        int iL6 = nVar.l(hVar.f390f);
        layoutParams.topMargin = iL5;
        layoutParams.leftMargin = iL6;
        iVar.setLayoutParams(layoutParams);
        View view4 = gVarB.getView();
        view4.setLayoutParams(new FrameLayout.LayoutParams(iL3, iL4));
        view4.setImportantForAccessibility(4);
        iVar.addView(view4);
        final int i6 = 0;
        iVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z2) {
                switch (i6) {
                    case 0:
                        T.h hVar3 = hVar;
                        n nVar2 = nVar;
                        int i7 = hVar3.f386a;
                        if (!z2) {
                            io.flutter.plugin.editing.k kVar = nVar2.f863f;
                            if (kVar != null) {
                                kVar.b(i7);
                            }
                            break;
                        } else {
                            E.h hVar4 = (E.h) nVar2.f864g.f2c;
                            if (hVar4 != null) {
                                hVar4.g("viewFocused", Integer.valueOf(i7), null);
                                break;
                            }
                        }
                        break;
                    default:
                        n nVar3 = nVar;
                        if (!z2) {
                            nVar3.getClass();
                            break;
                        } else {
                            A.a aVar = nVar3.f864g;
                            T.h hVar5 = hVar;
                            E.h hVar6 = (E.h) aVar.f2c;
                            if (hVar6 != null) {
                                hVar6.g("viewFocused", Integer.valueOf(hVar5.f386a), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        nVar.f861d.addView(iVar);
        sparseArray.append(i4, iVar);
        return j2;
    }

    public void e(int i2) {
        P.a aVar;
        P.a aVar2;
        n nVar = (n) this.f857a;
        g gVar = (g) nVar.f868k.get(i2);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i2);
            return;
        }
        if (gVar.getView() != null) {
            View view = gVar.getView();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        nVar.f868k.remove(i2);
        if (nVar.m(i2)) {
            HashMap map = nVar.f866i;
            y yVar = (y) map.get(Integer.valueOf(i2));
            View viewA = yVar.a();
            if (viewA != null) {
                nVar.f867j.remove(viewA.getContext());
            }
            yVar.f895a.cancel();
            yVar.f895a.detachState();
            yVar.f901h.release();
            yVar.f899f.release();
            map.remove(Integer.valueOf(i2));
            return;
        }
        SparseArray sparseArray = nVar.f871n;
        i iVar = (i) sparseArray.get(i2);
        if (iVar != null) {
            iVar.removeAllViews();
            h hVar = iVar.f849f;
            if (hVar != null) {
                hVar.release();
                iVar.f849f = null;
            }
            ViewTreeObserver viewTreeObserver = iVar.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (aVar2 = iVar.f850g) != null) {
                iVar.f850g = null;
                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar2);
            }
            ViewGroup viewGroup2 = (ViewGroup) iVar.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(iVar);
            }
            sparseArray.remove(i2);
            return;
        }
        SparseArray sparseArray2 = nVar.f869l;
        P.b bVar = (P.b) sparseArray2.get(i2);
        if (bVar != null) {
            bVar.removeAllViews();
            ViewTreeObserver viewTreeObserver2 = bVar.getViewTreeObserver();
            if (viewTreeObserver2.isAlive() && (aVar = bVar.f367h) != null) {
                bVar.f367h = null;
                viewTreeObserver2.removeOnGlobalFocusChangeListener(aVar);
            }
            ViewGroup viewGroup3 = (ViewGroup) bVar.getParent();
            if (viewGroup3 != null) {
                viewGroup3.removeView(bVar);
            }
            sparseArray2.remove(i2);
        }
    }

    public CharSequence f(T.e eVar) {
        AbstractActivityC0009f abstractActivityC0009f = ((f) this.f857a).f841a;
        ClipboardManager clipboardManager = (ClipboardManager) abstractActivityC0009f.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (!clipboardManager.hasPrimaryClip()) {
            return null;
        }
        try {
            try {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null) {
                    return null;
                }
                if (eVar != null && eVar != T.e.b) {
                    return null;
                }
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt.getText();
                if (text != null) {
                    return text;
                }
                try {
                    Uri uri = itemAt.getUri();
                    if (uri == null) {
                        Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                    } else {
                        String scheme = uri.getScheme();
                        if (scheme.equals("content")) {
                            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = abstractActivityC0009f.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(abstractActivityC0009f);
                            if (assetFileDescriptorOpenTypedAssetFileDescriptor != null) {
                                try {
                                    assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                                } catch (IOException e2) {
                                    charSequence = charSequenceCoerceToText;
                                    e = e2;
                                }
                            }
                            charSequence = charSequenceCoerceToText;
                        } else {
                            Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                        }
                    }
                    return charSequence;
                } catch (IOException e3) {
                    e = e3;
                    charSequence = text;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (FileNotFoundException unused) {
            Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
            return null;
        } catch (SecurityException e5) {
            Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e5);
            return null;
        }
        Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
        return charSequence;
    }

    public void g(int i2, double d2, double d3) {
        n nVar = (n) this.f857a;
        if (nVar.m(i2)) {
            return;
        }
        i iVar = (i) nVar.f871n.get(i2);
        if (iVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i2);
        } else {
            int iL = nVar.l(d2);
            int iL2 = nVar.l(d3);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iVar.getLayoutParams();
            layoutParams.topMargin = iL;
            layoutParams.leftMargin = iL2;
            iVar.setLayoutParams(layoutParams);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f857a).getHeight();
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f857a).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f857a).getWidth();
    }

    public void h(T.j jVar) {
        n nVar = (n) this.f857a;
        float f2 = nVar.f860c.getResources().getDisplayMetrics().density;
        int i2 = jVar.f396a;
        if (nVar.m(i2)) {
            y yVar = (y) nVar.f866i.get(Integer.valueOf(i2));
            MotionEvent motionEventK = nVar.k(f2, jVar, true);
            SingleViewPresentation singleViewPresentation = yVar.f895a;
            if (singleViewPresentation == null) {
                return;
            }
            singleViewPresentation.dispatchTouchEvent(motionEventK);
            return;
        }
        g gVar = (g) nVar.f868k.get(i2);
        if (gVar == null) {
            Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i2);
            return;
        }
        View view = gVar.getView();
        if (view != null) {
            view.dispatchTouchEvent(nVar.k(f2, jVar, false));
            return;
        }
        Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [io.flutter.plugin.platform.l, java.lang.Runnable] */
    public void i(T.i iVar, final K.w wVar) {
        h hVar;
        n nVar = (n) this.f857a;
        int iL = nVar.l(iVar.b);
        int iL2 = nVar.l(iVar.f395c);
        int i2 = iVar.f394a;
        if (!nVar.m(i2)) {
            g gVar = (g) nVar.f868k.get(i2);
            i iVar2 = (i) nVar.f871n.get(i2);
            if (gVar == null || iVar2 == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i2);
                return;
            }
            if ((iL > iVar2.getRenderTargetWidth() || iL2 > iVar2.getRenderTargetHeight()) && (hVar = iVar2.f849f) != null) {
                hVar.b(iL, iL2);
            }
            ViewGroup.LayoutParams layoutParams = iVar2.getLayoutParams();
            layoutParams.width = iL;
            layoutParams.height = iL2;
            iVar2.setLayoutParams(layoutParams);
            View view = gVar.getView();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                layoutParams2.width = iL;
                layoutParams2.height = iL2;
                view.setLayoutParams(layoutParams2);
            }
            int iRound = (int) Math.round(((double) iVar2.getRenderTargetWidth()) / ((double) nVar.f()));
            int iRound2 = (int) Math.round(((double) iVar2.getRenderTargetHeight()) / ((double) nVar.f()));
            T.k kVar = (T.k) wVar.f266c;
            HashMap map = new HashMap();
            map.put("width", Double.valueOf(iRound));
            map.put("height", Double.valueOf(iRound2));
            kVar.c(map);
            return;
        }
        final float f2 = nVar.f();
        final y yVar = (y) nVar.f866i.get(Integer.valueOf(i2));
        io.flutter.plugin.editing.k kVar2 = nVar.f863f;
        if (kVar2 != null) {
            if (kVar2.f821e.f817a == 3) {
                kVar2.f831o = true;
            }
            SingleViewPresentation singleViewPresentation = yVar.f895a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                yVar.f895a.getView().getClass();
            }
        }
        ?? r3 = new Runnable() { // from class: io.flutter.plugin.platform.l
            @Override // java.lang.Runnable
            public final void run() {
                n nVar2 = (n) this.b.f857a;
                io.flutter.plugin.editing.k kVar3 = nVar2.f863f;
                y yVar2 = yVar;
                if (kVar3 != null) {
                    if (kVar3.f821e.f817a == 3) {
                        kVar3.f831o = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = yVar2.f895a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        yVar2.f895a.getView().getClass();
                    }
                }
                double dF = nVar2.f860c == null ? f2 : nVar2.f();
                int iRound3 = (int) Math.round(((double) yVar2.f899f.getWidth()) / dF);
                int iRound4 = (int) Math.round(((double) yVar2.f899f.getHeight()) / dF);
                T.k kVar4 = (T.k) wVar.f266c;
                HashMap map2 = new HashMap();
                map2.put("width", Double.valueOf(iRound3));
                map2.put("height", Double.valueOf(iRound4));
                kVar4.c(map2);
            }
        };
        int width = yVar.f899f.getWidth();
        h hVar2 = yVar.f899f;
        if (iL == width && iL2 == hVar2.getHeight()) {
            yVar.a().postDelayed(r3, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            View viewA = yVar.a();
            hVar2.b(iL, iL2);
            yVar.f901h.resize(iL, iL2, yVar.f897d);
            yVar.f901h.setSurface(hVar2.getSurface());
            viewA.postDelayed(r3, 0L);
            return;
        }
        boolean zIsFocused = yVar.a().isFocused();
        s sVarDetachState = yVar.f895a.detachState();
        yVar.f901h.setSurface(null);
        yVar.f901h.release();
        DisplayManager displayManager = (DisplayManager) yVar.b.getSystemService("display");
        hVar2.b(iL, iL2);
        yVar.f901h = displayManager.createVirtualDisplay("flutter-vd#" + yVar.f898e, iL, iL2, yVar.f897d, hVar2.getSurface(), 0, y.f894i, null);
        View viewA2 = yVar.a();
        viewA2.addOnAttachStateChangeListener(new E.i(viewA2, (l) r3));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(yVar.b, yVar.f901h.getDisplay(), yVar.f896c, sVarDetachState, yVar.f900g, zIsFocused);
        singleViewPresentation2.show();
        yVar.f895a.cancel();
        yVar.f895a = singleViewPresentation2;
    }

    public void j(int i2, int i3) {
        View view;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalStateException("Trying to set unknown direction value: " + i3 + "(view id: " + i2 + ")");
        }
        n nVar = (n) this.f857a;
        if (nVar.m(i2)) {
            view = ((y) nVar.f866i.get(Integer.valueOf(i2))).a();
        } else {
            g gVar = (g) nVar.f868k.get(i2);
            if (gVar == null) {
                Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i2);
                return;
            }
            view = gVar.getView();
        }
        if (view != null) {
            view.setLayoutDirection(i3);
            return;
        }
        Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i2);
    }

    public void k(ArrayList arrayList) {
        f fVar = (f) this.f857a;
        fVar.getClass();
        int i2 = arrayList.size() == 0 ? 5894 : 1798;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            int iOrdinal = ((T.g) arrayList.get(i3)).ordinal();
            if (iOrdinal == 0) {
                i2 &= -5;
            } else if (iOrdinal == 1) {
                i2 &= -515;
            }
        }
        fVar.f844e = i2;
        fVar.b();
    }

    public void l(int i2) {
        View decorView = ((f) this.f857a).f841a.getWindow().getDecorView();
        int iA = p019r.d.a(i2);
        if (iA == 0) {
            decorView.performHapticFeedback(0);
            return;
        }
        if (iA == 1) {
            decorView.performHapticFeedback(1);
            return;
        }
        if (iA == 2) {
            decorView.performHapticFeedback(3);
            return;
        }
        if (iA != 3) {
            if (iA != 4) {
                return;
            }
            decorView.performHapticFeedback(4);
        } else if (Build.VERSION.SDK_INT >= 23) {
            decorView.performHapticFeedback(6);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f857a).release();
        this.f857a = null;
    }

    @Override // io.flutter.plugin.platform.h
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f857a).scheduleFrame();
    }
}
