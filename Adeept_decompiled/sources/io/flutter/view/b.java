package io.flutter.view;

import C0.z;
import android.app.Activity;
import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements L.k, L.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f903a;

    public /* synthetic */ b(Object obj) {
        this.f903a = obj;
    }

    public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        io.flutter.plugin.platform.n nVar;
        ArrayList arrayList;
        int i2;
        h hVar;
        int i3;
        int i4;
        h hVar2;
        String str;
        String str2;
        float f2;
        float f3;
        View viewG;
        Integer num;
        boolean z2;
        WindowInsets rootWindowInsets;
        Activity activityG;
        int i5;
        k kVar;
        View viewG2;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        k kVar2 = (k) this.f903a;
        kVar2.getClass();
        ArrayList<h> arrayList2 = new ArrayList();
        while (true) {
            boolean zHasRemaining = byteBuffer.hasRemaining();
            nVar = kVar2.f986e;
            if (!zHasRemaining) {
                break;
            }
            h hVarC = kVar2.c(byteBuffer.getInt());
            hVarC.f934B = true;
            hVarC.f939H = hVarC.f971r;
            hVarC.f940I = hVarC.p;
            hVarC.f935C = hVarC.f957c;
            hVarC.f936D = hVarC.f958d;
            hVarC.f937E = hVarC.f961g;
            hVarC.f938F = hVarC.f962h;
            hVarC.G = hVarC.f966l;
            hVarC.f957c = byteBuffer.getInt();
            hVarC.f958d = byteBuffer.getInt();
            hVarC.f959e = byteBuffer.getInt();
            hVarC.f960f = byteBuffer.getInt();
            hVarC.f961g = byteBuffer.getInt();
            hVarC.f962h = byteBuffer.getInt();
            hVarC.f963i = byteBuffer.getInt();
            hVarC.f964j = byteBuffer.getInt();
            hVarC.f965k = byteBuffer.getInt();
            hVarC.f966l = byteBuffer.getFloat();
            hVarC.f967m = byteBuffer.getFloat();
            hVarC.f968n = byteBuffer.getFloat();
            int i6 = byteBuffer.getInt();
            hVarC.f969o = i6 == -1 ? null : strArr[i6];
            int i7 = byteBuffer.getInt();
            hVarC.p = i7 == -1 ? null : strArr[i7];
            hVarC.f970q = h.g(byteBuffer, byteBufferArr);
            int i8 = byteBuffer.getInt();
            hVarC.f971r = i8 == -1 ? null : strArr[i8];
            hVarC.f972s = h.g(byteBuffer, byteBufferArr);
            int i9 = byteBuffer.getInt();
            hVarC.f973t = i9 == -1 ? null : strArr[i9];
            hVarC.f974u = h.g(byteBuffer, byteBufferArr);
            int i10 = byteBuffer.getInt();
            hVarC.f975v = i10 == -1 ? null : strArr[i10];
            hVarC.f976w = h.g(byteBuffer, byteBufferArr);
            int i11 = byteBuffer.getInt();
            hVarC.f977x = i11 == -1 ? null : strArr[i11];
            hVarC.f978y = h.g(byteBuffer, byteBufferArr);
            int i12 = byteBuffer.getInt();
            hVarC.f979z = i12 == -1 ? null : strArr[i12];
            byteBuffer.getInt();
            hVarC.f941J = byteBuffer.getFloat();
            hVarC.f942K = byteBuffer.getFloat();
            hVarC.f943L = byteBuffer.getFloat();
            hVarC.f944M = byteBuffer.getFloat();
            if (hVarC.f945N == null) {
                hVarC.f945N = new float[16];
            }
            for (int i13 = 0; i13 < 16; i13++) {
                hVarC.f945N[i13] = byteBuffer.getFloat();
            }
            hVarC.f951U = true;
            hVarC.f953W = true;
            int i14 = byteBuffer.getInt();
            ArrayList arrayList3 = hVarC.f947P;
            arrayList3.clear();
            ArrayList arrayList4 = hVarC.f948Q;
            arrayList4.clear();
            int i15 = 0;
            while (true) {
                kVar = hVarC.f956a;
                if (i15 >= i14) {
                    break;
                }
                h hVarC2 = kVar.c(byteBuffer.getInt());
                hVarC2.f946O = hVarC;
                arrayList3.add(hVarC2);
                i15++;
            }
            for (int i16 = 0; i16 < i14; i16++) {
                h hVarC3 = kVar.c(byteBuffer.getInt());
                hVarC3.f946O = hVarC;
                arrayList4.add(hVarC3);
            }
            int i17 = byteBuffer.getInt();
            if (i17 == 0) {
                hVarC.f949R = null;
            } else {
                ArrayList arrayList5 = hVarC.f949R;
                if (arrayList5 == null) {
                    hVarC.f949R = new ArrayList(i17);
                } else {
                    arrayList5.clear();
                }
                for (int i18 = 0; i18 < i17; i18++) {
                    f fVarB = kVar.b(byteBuffer.getInt());
                    int i19 = fVarB.f929c;
                    if (i19 == 1) {
                        hVarC.S = fVarB;
                    } else if (i19 == 2) {
                        hVarC.f950T = fVarB;
                    } else {
                        hVarC.f949R.add(fVarB);
                    }
                    hVarC.f949R.add(fVarB);
                }
            }
            if (!hVarC.h(14)) {
                if (hVarC.h(6)) {
                    kVar2.f994m = hVarC;
                }
                if (hVarC.f934B) {
                    arrayList2.add(hVarC);
                }
                int i20 = hVarC.f963i;
                if (i20 != -1 && !nVar.m(i20) && (viewG2 = nVar.g(hVarC.f963i)) != null) {
                    viewG2.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap map = kVar2.f988g;
        h hVar3 = (h) map.get(0);
        ArrayList arrayList6 = new ArrayList();
        View view = kVar2.f983a;
        if (hVar3 != null) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            int i21 = Build.VERSION.SDK_INT;
            if (i21 < 23 || ((i21 >= 28 && ((activityG = p000a.a.g(view.getContext())) == null || activityG.getWindow() == null || !((i5 = activityG.getWindow().getAttributes().layoutInDisplayCutoutMode) == 2 || i5 == 0))) || (rootWindowInsets = view.getRootWindowInsets()) == null)) {
                z2 = false;
            } else {
                if (!kVar2.f998r.equals(Integer.valueOf(rootWindowInsets.getSystemWindowInsetLeft()))) {
                    hVar3.f953W = true;
                    hVar3.f951U = true;
                }
                int systemWindowInsetLeft = rootWindowInsets.getSystemWindowInsetLeft();
                kVar2.f998r = Integer.valueOf(systemWindowInsetLeft);
                z2 = false;
                Matrix.translateM(fArr, 0, systemWindowInsetLeft, 0.0f, 0.0f);
            }
            hVar3.l(fArr, hashSet, z2);
            hVar3.d(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        h hVar4 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = kVar2.p;
            if (!zHasNext) {
                break;
            }
            h hVar5 = (h) it.next();
            if (!arrayList.contains(Integer.valueOf(hVar5.b))) {
                hVar4 = hVar5;
            }
        }
        if (hVar4 == null && arrayList6.size() > 0) {
            hVar4 = (h) arrayList6.get(arrayList6.size() - 1);
        }
        if (hVar4 != null && (hVar4.b != kVar2.f997q || arrayList6.size() != arrayList.size())) {
            kVar2.f997q = hVar4.b;
            String strF = hVar4.f();
            if (strF == null) {
                strF = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(strF);
            } else {
                AccessibilityEvent accessibilityEventD = kVar2.d(hVar4.b, 32);
                accessibilityEventD.getText().add(strF);
                kVar2.h(accessibilityEventD);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((h) it2.next()).b));
        }
        Iterator it3 = map.entrySet().iterator();
        while (true) {
            i2 = 4;
            if (!it3.hasNext()) {
                break;
            }
            h hVar6 = (h) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(hVar6)) {
                hVar6.f946O = null;
                if (hVar6.f963i != -1 && (num = kVar2.f991j) != null && kVar2.f985d.platformViewOfNode(num.intValue()) == nVar.g(hVar6.f963i)) {
                    kVar2.g(kVar2.f991j.intValue(), 65536);
                    kVar2.f991j = null;
                }
                int i22 = hVar6.f963i;
                if (i22 != -1 && (viewG = nVar.g(i22)) != null) {
                    viewG.setImportantForAccessibility(4);
                }
                h hVar7 = kVar2.f990i;
                if (hVar7 == hVar6) {
                    kVar2.g(hVar7.b, 65536);
                    kVar2.f990i = null;
                }
                if (kVar2.f994m == hVar6) {
                    kVar2.f994m = null;
                }
                if (kVar2.f996o == hVar6) {
                    kVar2.f996o = null;
                }
                it3.remove();
            }
        }
        int i23 = 2048;
        AccessibilityEvent accessibilityEventD2 = kVar2.d(0, 2048);
        accessibilityEventD2.setContentChangeTypes(1);
        kVar2.h(accessibilityEventD2);
        for (h hVar8 : arrayList2) {
            if (!Float.isNaN(hVar8.f966l) && !Float.isNaN(hVar8.G) && hVar8.G != hVar8.f966l) {
                AccessibilityEvent accessibilityEventD3 = kVar2.d(hVar8.b, 4096);
                float f4 = hVar8.f966l;
                float f5 = hVar8.f967m;
                if (Float.isInfinite(f5)) {
                    if (f4 > 70000.0f) {
                        f4 = 70000.0f;
                    }
                    f5 = 100000.0f;
                }
                if (Float.isInfinite(hVar8.f968n)) {
                    f2 = f5 + 100000.0f;
                    if (f4 < -70000.0f) {
                        f4 = -70000.0f;
                    }
                    f3 = f4 + 100000.0f;
                } else {
                    float f6 = hVar8.f968n;
                    f2 = f5 - f6;
                    f3 = f4 - f6;
                }
                if (h.c(hVar8, e.SCROLL_UP) || h.c(hVar8, e.SCROLL_DOWN)) {
                    accessibilityEventD3.setScrollY((int) f3);
                    accessibilityEventD3.setMaxScrollY((int) f2);
                } else if (h.c(hVar8, e.SCROLL_LEFT) || h.c(hVar8, e.SCROLL_RIGHT)) {
                    accessibilityEventD3.setScrollX((int) f3);
                    accessibilityEventD3.setMaxScrollX((int) f2);
                }
                int i24 = hVar8.f964j;
                if (i24 > 0) {
                    accessibilityEventD3.setItemCount(i24);
                    accessibilityEventD3.setFromIndex(hVar8.f965k);
                    Iterator it4 = hVar8.f948Q.iterator();
                    int i25 = 0;
                    while (it4.hasNext()) {
                        if (!((h) it4.next()).h(14)) {
                            i25++;
                        }
                    }
                    accessibilityEventD3.setToIndex((hVar8.f965k + i25) - 1);
                }
                kVar2.h(accessibilityEventD3);
            }
            if (hVar8.h(16) && (((str = hVar8.p) != null || hVar8.f940I != null) && (str == null || (str2 = hVar8.f940I) == null || !str.equals(str2)))) {
                AccessibilityEvent accessibilityEventD4 = kVar2.d(hVar8.b, i23);
                accessibilityEventD4.setContentChangeTypes(1);
                kVar2.h(accessibilityEventD4);
            }
            h hVar9 = kVar2.f990i;
            if (hVar9 != null && hVar9.b == hVar8.b && (hVar8.f935C & z.d(3)) == 0 && hVar8.h(3)) {
                AccessibilityEvent accessibilityEventD5 = kVar2.d(hVar8.b, i2);
                accessibilityEventD5.getText().add(hVar8.p);
                kVar2.h(accessibilityEventD5);
            }
            h hVar10 = kVar2.f994m;
            if (hVar10 != null && (i3 = hVar10.b) == (i4 = hVar8.b) && ((hVar2 = kVar2.f995n) == null || hVar2.b != i3)) {
                kVar2.f995n = hVar10;
                kVar2.h(kVar2.d(i4, 8));
            } else if (hVar10 == null) {
                kVar2.f995n = null;
            }
            h hVar11 = kVar2.f994m;
            if (hVar11 != null && hVar11.b == hVar8.b && (hVar8.f935C & z.d(5)) != 0 && hVar8.h(5) && ((hVar = kVar2.f990i) == null || hVar.b == kVar2.f994m.b)) {
                String str3 = hVar8.f939H;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = hVar8.f971r;
                String str5 = str4 != null ? str4 : "";
                AccessibilityEvent accessibilityEventD6 = kVar2.d(hVar8.b, 16);
                accessibilityEventD6.setBeforeText(str3);
                accessibilityEventD6.getText().add(str5);
                int i26 = 0;
                while (i26 < str3.length() && i26 < str5.length() && str3.charAt(i26) == str5.charAt(i26)) {
                    i26++;
                }
                if (i26 < str3.length() || i26 < str5.length()) {
                    accessibilityEventD6.setFromIndex(i26);
                    int length = str3.length() - 1;
                    int length2 = str5.length() - 1;
                    while (length >= i26 && length2 >= i26 && str3.charAt(length) == str5.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    accessibilityEventD6.setRemovedCount((length - i26) + 1);
                    accessibilityEventD6.setAddedCount((length2 - i26) + 1);
                } else {
                    accessibilityEventD6 = null;
                }
                if (accessibilityEventD6 != null) {
                    kVar2.h(accessibilityEventD6);
                }
                if (hVar8.f937E != hVar8.f961g || hVar8.f938F != hVar8.f962h) {
                    AccessibilityEvent accessibilityEventD7 = kVar2.d(hVar8.b, 8192);
                    accessibilityEventD7.getText().add(str5);
                    accessibilityEventD7.setFromIndex(hVar8.f961g);
                    accessibilityEventD7.setToIndex(hVar8.f962h);
                    accessibilityEventD7.setItemCount(str5.length());
                    kVar2.h(accessibilityEventD7);
                }
            }
            i23 = 2048;
            i2 = 4;
        }
    }
}
