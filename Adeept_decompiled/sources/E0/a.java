package E0;

import A.a;
import U.f;
import Z.m;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import g0.i;
import g0.j;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONObject;
import p0.d;
import p0.e;
import p0.h;
import p002b0.C0017b;
import p002b0.C0019d;
import p002b0.C0022g;
import p002b0.C0028m;
import p002b0.K;
import p010h.g;
import p018q.b;
import p018q.c;
import p023w.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static ArrayList A(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof m) {
            m mVar = (m) th;
            arrayList.add(mVar.b);
            arrayList.add(mVar.getMessage());
            arrayList.add(null);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public static ArrayList B(DisplayManager displayManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new ArrayList();
        }
        try {
            Field declaredField = DisplayManager.class.getDeclaredField("mGlobal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(displayManager);
            Field declaredField2 = obj.getClass().getDeclaredField("mDisplayListeners");
            declaredField2.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField2.get(obj);
            ArrayList arrayList2 = new ArrayList();
            Field field = null;
            for (Object obj2 : arrayList) {
                if (field == null) {
                    field = obj2.getClass().getField("mListener");
                    field.setAccessible(true);
                }
                arrayList2.add((DisplayManager.DisplayListener) field.get(obj2));
            }
            return arrayList2;
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e);
            return new ArrayList();
        } catch (NoSuchFieldException e3) {
            e = e3;
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e);
            return new ArrayList();
        }
    }

    public static Object d(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final void e(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            p000a.a.c(th, th2);
        }
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] g(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static void h(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static void i(b bVar, c cVar, int i2) throws IOException {
        byte[] bArr = new byte[8192];
        while (i2 > 0) {
            int iMin = Math.min(i2, 8192);
            int i3 = bVar.read(bArr, 0, iMin);
            if (i3 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i2 -= i3;
            cVar.write(bArr, 0, i3);
        }
    }

    public static final p008e0.c j(Throwable th) {
        h.e(th, "exception");
        return new p008e0.c(th);
    }

    public static boolean k(Method method, e eVar) {
        Class clsA = eVar.a();
        h.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(clsA);
    }

    public static InvocationHandler l() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static String m(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.getDataDir().getPath() : context.getApplicationInfo().dataDir;
    }

    public static final Class n(u0.b bVar) {
        h.e(bVar, "<this>");
        Class clsA = ((d) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static boolean o(String str) {
        p023w.b bVar = k.f1202a;
        Set<p023w.e> setUnmodifiableSet = Collections.unmodifiableSet(p023w.c.f1197c);
        HashSet hashSet = new HashSet();
        for (p023w.e eVar : setUnmodifiableSet) {
            if (((p023w.c) eVar).f1198a.equals(str)) {
                hashSet.add(eVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            p023w.c cVar = (p023w.c) ((p023w.e) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static List p(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        h.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static i q(i iVar, i iVar2) {
        h.e(iVar2, "context");
        return iVar2 == j.b ? iVar : (i) iVar2.e(iVar, g0.b.f709e);
    }

    public static void t(f fVar, final C0019d c0019d) {
        h.e(fVar, "binaryMessenger");
        p008e0.e eVar = C0022g.b;
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (U.j) eVar.a(), (H.a) null);
        if (c0019d != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.e
                @Override // U.b
                public final void e(Object obj, a aVar2) {
                    List listB;
                    List listB2;
                    switch (i2) {
                        case 0:
                            C0019d c0019d2 = c0019d;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l2 = (Long) obj2;
                            long jLongValue = l2.longValue();
                            try {
                                c0019d2.f();
                                Object objE = c0019d2.e(jLongValue);
                                if (objE instanceof e0) {
                                    ((e0) objE).destroy();
                                }
                                c0019d2.f612d.remove(l2);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        default:
                            C0019d c0019d3 = c0019d;
                            try {
                                c0019d3.b.clear();
                                c0019d3.f611c.clear();
                                c0019d3.f612d.clear();
                                c0019d3.f614f.clear();
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", (U.j) eVar.a(), (H.a) null);
        if (c0019d == null) {
            aVar2.e(null);
        } else {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.e
                @Override // U.b
                public final void e(Object obj, a aVar3) {
                    List listB;
                    List listB2;
                    switch (i3) {
                        case 0:
                            C0019d c0019d2 = c0019d;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            Long l2 = (Long) obj2;
                            long jLongValue = l2.longValue();
                            try {
                                c0019d2.f();
                                Object objE = c0019d2.e(jLongValue);
                                if (objE instanceof e0) {
                                    ((e0) objE).destroy();
                                }
                                c0019d2.f612d.remove(l2);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        default:
                            C0019d c0019d3 = c0019d;
                            try {
                                c0019d3.b.clear();
                                c0019d3.f611c.clear();
                                c0019d3.f612d.clear();
                                c0019d3.f614f.clear();
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                    }
                }
            });
        }
    }

    public static void u(f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.A
                @Override // U.b
                public final void e(Object obj, a aVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i2) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                K k3 = c0028m2.f641a;
                                k3.b.a(k3.f559e, jLongValue);
                                listB = E0.a.p(null);
                                break;
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            return;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s = (C0033s) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0028m3.getClass();
                                try {
                                    String[] list2 = c0033s.f656a.list(str);
                                    listB2 = E0.a.p(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2.getMessage());
                                }
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            return;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s2 = (C0033s) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(((O.e) c0033s2.b.f115c).b(str2));
                                break;
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar2.b(listB3);
                            return;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.A
                @Override // U.b
                public final void e(Object obj, a aVar3) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i3) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                K k3 = c0028m2.f641a;
                                k3.b.a(k3.f559e, jLongValue);
                                listB = E0.a.p(null);
                                break;
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            return;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s = (C0033s) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0028m3.getClass();
                                try {
                                    String[] list2 = c0033s.f656a.list(str);
                                    listB2 = E0.a.p(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2.getMessage());
                                }
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            return;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s2 = (C0033s) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(((O.e) c0033s2.b.f115c).b(str2));
                                break;
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar3.b(listB3);
                            return;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar3.e(null);
        } else {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: b0.A
                @Override // U.b
                public final void e(Object obj, a aVar4) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i4) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                K k3 = c0028m2.f641a;
                                k3.b.a(k3.f559e, jLongValue);
                                listB = E0.a.p(null);
                                break;
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            return;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s = (C0033s) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0028m3.getClass();
                                try {
                                    String[] list2 = c0033s.f656a.list(str);
                                    listB2 = E0.a.p(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2.getMessage());
                                }
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            return;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0033s c0033s2 = (C0033s) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(((O.e) c0033s2.b.f115c).b(str2));
                                break;
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            return;
                    }
                }
            });
        }
    }

    public static void v(f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.C
                @Override // U.b
                public final void e(Object obj, a aVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i2) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0028m2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            h.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0028m3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            h.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(new c0(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar2.b(listB3);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.C
                @Override // U.b
                public final void e(Object obj, a aVar3) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i3) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0028m2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            h.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0028m3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            h.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(new c0(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar3.b(listB3);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar3.e(null);
        } else {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: b0.C
                @Override // U.b
                public final void e(Object obj, a aVar4) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i4) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(2);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue2 = ((Long) obj4).longValue();
                            try {
                                c0028m2.getClass();
                                view.scrollTo((int) jLongValue, (int) jLongValue2);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue3 = ((Long) obj6).longValue();
                            Object obj7 = list2.get(2);
                            h.c(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue4 = ((Long) obj7).longValue();
                            try {
                                c0028m3.getClass();
                                view2.scrollBy((int) jLongValue3, (int) jLongValue4);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj).get(0);
                            h.c(obj8, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj8;
                            try {
                                c0028m4.getClass();
                                listB3 = E0.a.p(new c0(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            break;
                    }
                }
            });
        }
    }

    public static void w(f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i2) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar2.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar2.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar2.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar2.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar2.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar2.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar2.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar2.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar2.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar2.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar2.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar2.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar2.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar2.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 13;
            aVar2.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar3) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i3) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar3.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar3.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar3.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar3.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar3.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar3.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar3.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar3.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar3.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar3.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar3.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar3.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar3.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar3.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i4 = 14;
            aVar3.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar4) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i4) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar4.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar4.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar4.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar4.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar4.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar4.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar4.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar4.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar4.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar4.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar4.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar4.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar4.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i5 = 15;
            aVar4.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar5) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i5) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar5.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar5.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar5.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar5.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar5.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar5.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar5.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar5.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar5.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar5.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar5.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar5.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar5.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar5.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar5.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar5.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar4.e(null);
        }
        Q.a aVar5 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i6 = 1;
            aVar5.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar6) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i6) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar6.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar6.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar6.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar6.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar6.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar6.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar6.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar6.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar6.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar6.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar6.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar6.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar6.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar6.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar6.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar6.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar5.e(null);
        }
        Q.a aVar6 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i7 = 2;
            aVar6.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar7) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i7) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar7.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar7.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar7.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar7.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar7.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar7.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar7.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar7.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar7.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar7.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar7.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar7.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar7.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar7.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar7.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar7.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar6.e(null);
        }
        Q.a aVar7 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i8 = 3;
            aVar7.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar8) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i8) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar8.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar8.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar8.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar8.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar8.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar8.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar8.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar8.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar8.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar8.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar8.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar8.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar8.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar8.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar8.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar8.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar7.e(null);
        }
        Q.a aVar8 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i9 = 4;
            aVar8.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar9) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i9) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar9.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar9.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar9.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar9.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar9.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar9.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar9.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar9.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar9.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar9.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar9.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar9.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar9.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar9.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar9.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar9.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar8.e(null);
        }
        Q.a aVar9 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i10 = 5;
            aVar9.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar10) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i10) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar10.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar10.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar10.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar10.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar10.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar10.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar10.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar10.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar10.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar10.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar10.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar10.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar10.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar10.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar10.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar10.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar9.e(null);
        }
        Q.a aVar10 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i11 = 6;
            aVar10.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar11) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i11) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar11.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar11.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar11.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar11.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar11.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar11.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar11.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar11.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar11.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar11.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar11.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar11.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar11.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar11.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar11.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar11.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar10.e(null);
        }
        Q.a aVar11 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i12 = 7;
            aVar11.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar12) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i12) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar12.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar12.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar12.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar12.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar12.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar12.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar12.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar12.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar12.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar12.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar12.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar12.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar12.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar12.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar12.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar12.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar11.e(null);
        }
        Q.a aVar12 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i13 = 8;
            aVar12.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar13) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i13) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar13.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar13.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar13.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar13.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar13.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar13.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar13.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar13.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar13.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar13.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar13.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar13.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar13.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar13.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar13.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar13.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar12.e(null);
        }
        Q.a aVar13 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i14 = 9;
            aVar13.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar14) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i14) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar14.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar14.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar14.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar14.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar14.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar14.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar14.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar14.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar14.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar14.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar14.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar14.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar14.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar14.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar14.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar14.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar13.e(null);
        }
        Q.a aVar14 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i15 = 10;
            aVar14.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar15) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i15) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar15.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar15.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar15.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar15.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar15.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar15.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar15.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar15.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar15.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar15.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar15.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar15.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar15.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar15.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar15.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar15.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar14.e(null);
        }
        Q.a aVar15 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i16 = 11;
            aVar15.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar16) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i16) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar16.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar16.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar16.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar16.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar16.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar16.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar16.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar16.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar16.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar16.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar16.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar16.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar16.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar16.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar16.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar16.b(listB16);
                            break;
                    }
                }
            });
        } else {
            aVar15.e(null);
        }
        Q.a aVar16 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar16.e(null);
        } else {
            final int i17 = 12;
            aVar16.e(new U.b() { // from class: b0.F
                @Override // U.b
                public final void e(Object obj, a aVar17) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    List listB7;
                    List listB8;
                    List listB9;
                    List listB10;
                    List listB11;
                    List listB12;
                    List listB13;
                    List listB14;
                    List listB15;
                    List listB16;
                    switch (i17) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            h.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0028m2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar17.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            String str = (String) list2.get(1);
                            try {
                                c0028m3.getClass();
                                webSettings2.setUserAgentString(str);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar17.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            h.c(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj5;
                            Object obj6 = list3.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                webSettings3.setMediaPlaybackRequiresUserGesture(zBooleanValue2);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar17.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                webSettings4.setSupportZoom(zBooleanValue3);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar17.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                webSettings5.setLoadWithOverviewMode(zBooleanValue4);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar17.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            h.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                webSettings6.setUseWideViewPort(zBooleanValue5);
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar17.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            h.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            h.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0028m8.getClass();
                                webSettings7.setDisplayZoomControls(zBooleanValue6);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar17.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            h.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0028m9.getClass();
                                webSettings8.setBuiltInZoomControls(zBooleanValue7);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar17.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0028m10.getClass();
                                webSettings9.setAllowFileAccess(zBooleanValue8);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar17.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            h.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            h.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0028m11.getClass();
                                webSettings10.setAllowContentAccess(zBooleanValue9);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar17.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            h.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0028m12.getClass();
                                webSettings11.setGeolocationEnabled(zBooleanValue10);
                                listB11 = E0.a.p(null);
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar17.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            h.c(obj24, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj24).longValue();
                            try {
                                c0028m13.getClass();
                                webSettings12.setTextZoom((int) jLongValue);
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar17.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(webSettings13.getUserAgentString());
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar17.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj26 = list13.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m15.getClass();
                                webSettings14.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue11);
                                listB14 = E0.a.p(null);
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar17.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj29).booleanValue();
                            try {
                                c0028m16.getClass();
                                webSettings15.setSupportMultipleWindows(zBooleanValue12);
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar17.b(listB15);
                            break;
                        default:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m17.getClass();
                                webSettings16.setJavaScriptEnabled(zBooleanValue13);
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar17.b(listB16);
                            break;
                    }
                }
            });
        }
    }

    public static final void x(Object obj) throws Throwable {
        if (obj instanceof p008e0.c) {
            throw ((p008e0.c) obj).b;
        }
    }

    public static final boolean y(String str, o0.a aVar) {
        try {
            boolean zBooleanValue = ((Boolean) aVar.a()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static Object z(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(z(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                JSONArray jSONArray2 = new JSONArray();
                int length = Array.getLength(obj);
                for (int i2 = 0; i2 < length; i2++) {
                    jSONArray2.put(z(Array.get(obj, i2)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.put((String) entry.getKey(), z(entry.getValue()));
                }
                return jSONObject;
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                if (obj.getClass().getPackage().getName().startsWith("java.")) {
                    return obj.toString();
                }
                return null;
            }
            return obj;
        } catch (Exception unused) {
        }
    }

    public abstract boolean a(g gVar, p010h.c cVar);

    public abstract boolean b(g gVar, Object obj, Object obj2);

    public abstract boolean c(g gVar, p010h.f fVar, p010h.f fVar2);

    public abstract void r(p010h.f fVar, p010h.f fVar2);

    public abstract void s(p010h.f fVar, Thread thread);
}
