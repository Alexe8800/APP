package p000a;

import A.a;
import B.n;
import B.o;
import B.q;
import C0.D;
import F.d;
import L.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import f0.f;
import g0.g;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p0.h;
import p002b0.C0016a;
import p002b0.C0017b;
import p002b0.C0028m;
import p002b0.K;
import p003c.b;
import p003c.e;
import p017o.i;
import p017o.j;
import p017o.k;
import p017o.r;
import x0.AbstractC0056p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f491a;
    public static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f493d;

    public static final C0016a a(String str) {
        return new C0016a("channel-error", "Unable to establish connection on channel: '" + str + "'.", "");
    }

    public static final List b(Throwable th) {
        if (th instanceof C0016a) {
            C0016a c0016a = (C0016a) th;
            return f.C(c0016a.b, ((C0016a) th).f603c, c0016a.f604d);
        }
        return f.C(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public static void c(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        h.e(th, "<this>");
        h.e(th2, "exception");
        if (th != th2) {
            Integer num = k0.a.f1029a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = j0.a.f1024a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void d(Context context, c cVar) {
        Rect rect;
        k iVar;
        r rVarB;
        Activity activityG = g(context);
        if (activityG != null) {
            int i2 = n.f57a;
            o.f58a.getClass();
            int i3 = q.b;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                rect = ((WindowManager) activityG.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                h.d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityG.getSystemService("window");
                h.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                h.d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i4 < 30) {
                if (i4 >= 30) {
                    iVar = new j();
                } else {
                    iVar = i4 >= 29 ? new i() : new p017o.h();
                }
                rVarB = iVar.b();
                h.d(rVarB, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i4 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                rVarB = d.f185a.a(activityG);
            }
            int i5 = rect.left;
            int i6 = rect.top;
            int i7 = rect.right;
            int i8 = rect.bottom;
            if (i5 > i7) {
                throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i5 + ", right: " + i7).toString());
            }
            if (i6 <= i8) {
                h.e(rVarB, "_windowInsetsCompat");
                cVar.f278a.updateDisplayMetrics(0, new Rect(i5, i6, i7, i8).width(), new Rect(i5, i6, i7, i8).height(), context.getResources().getDisplayMetrics().density);
            } else {
                throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i6 + ", bottom: " + i8).toString());
            }
        }
    }

    public static void e(float f2, String str) {
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException(str.concat(" must not be NaN"));
        }
        if (Float.isInfinite(f2)) {
            throw new IllegalArgumentException(str.concat(" must not be infinite"));
        }
    }

    public static g f(g gVar, g0.h hVar) {
        h.e(hVar, "key");
        if (h.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static Activity g(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return g(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static ResolveInfo h(Activity activity) {
        h.e(activity, "context");
        return activity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
    }

    public static int i(Z.n nVar) {
        Long l2 = nVar.f479c;
        int i2 = Build.VERSION.SDK_INT;
        int pickImagesMaxLimit = (i2 < 33 && (i2 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : MediaStore.getPickImagesMaxLimit();
        if (l2 == null || l2.longValue() >= pickImagesMaxLimit) {
            return pickImagesMaxLimit;
        }
        long jLongValue = l2.longValue();
        int i3 = (int) jLongValue;
        if (jLongValue == i3) {
            return i3;
        }
        throw new ArithmeticException();
    }

    public static ResolveInfo j(Activity activity) {
        h.e(activity, "context");
        return activity.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String k(e eVar) {
        h.e(eVar, "input");
        if (eVar instanceof p003c.c) {
            return "image/*";
        }
        if (eVar instanceof p003c.d) {
            return "video/*";
        }
        if (eVar instanceof b) {
            return null;
        }
        throw new D();
    }

    public static void l(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static g0.d m(g0.d dVar) {
        h.e(dVar, "<this>");
        i0.b bVar = dVar instanceof i0.b ? (i0.b) dVar : null;
        if (bVar == null) {
            return dVar;
        }
        g0.d dVar2 = bVar.f730d;
        if (dVar2 != null) {
            return dVar2;
        }
        g0.i iVar = bVar.f729c;
        h.b(iVar);
        g0.f fVar = (g0.f) iVar.h(g0.e.b);
        g0.d hVar = fVar != null ? new C0.h((AbstractC0056p) fVar, bVar) : bVar;
        bVar.f730d = hVar;
        return hVar;
    }

    public static int n(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static g0.i o(g gVar, g0.h hVar) {
        h.e(hVar, "key");
        return h.a(gVar.getKey(), hVar) ? g0.j.b : gVar;
    }

    public static g0.i p(g gVar, g0.i iVar) {
        h.e(iVar, "context");
        return E0.a.q(gVar, iVar);
    }

    public static void q(c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", c.class).invoke(null, cVar);
        } catch (Exception e2) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e2);
        }
    }

    public static void t(U.f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.y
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
                            try {
                                c0028m2.f641a.b.a(CookieManager.getInstance(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0028m3.getClass();
                                cookieManager.setCookie(str, str2);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        case 2:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0040z c0040z = new C0040z(aVar2, 0);
                            c0028m.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0027l(c0040z, 0));
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            h.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            h.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0028m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listB3 = E0.a.p(null);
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
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.y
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
                            try {
                                c0028m2.f641a.b.a(CookieManager.getInstance(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0028m3.getClass();
                                cookieManager.setCookie(str, str2);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        case 2:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0040z c0040z = new C0040z(aVar3, 0);
                            c0028m.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0027l(c0040z, 0));
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            h.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            h.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0028m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listB3 = E0.a.p(null);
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
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: b0.y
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
                            try {
                                c0028m2.f641a.b.a(CookieManager.getInstance(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0028m3.getClass();
                                cookieManager.setCookie(str, str2);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        case 2:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0040z c0040z = new C0040z(aVar4, 0);
                            c0028m.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0027l(c0040z, 0));
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            h.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            h.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0028m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar4.e(null);
        } else {
            final int i5 = 3;
            aVar4.e(new U.b() { // from class: b0.y
                @Override // U.b
                public final void e(Object obj, a aVar5) {
                    List listB;
                    List listB2;
                    List listB3;
                    switch (i5) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(CookieManager.getInstance(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar5.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0028m3.getClass();
                                cookieManager.setCookie(str, str2);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar5.b(listB2);
                            break;
                        case 2:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0040z c0040z = new C0040z(aVar5, 0);
                            c0028m.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0027l(c0040z, 0));
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            h.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            h.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0028m4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar5.b(listB3);
                            break;
                    }
                }
            });
        }
    }

    public static void u(U.f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.B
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
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0028m2.getClass();
                                listB = E0.a.p(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0028m3.getClass();
                                httpAuthHandler2.cancel();
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listB3 = E0.a.p(null);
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
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.B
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
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0028m2.getClass();
                                listB = E0.a.p(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0028m3.getClass();
                                httpAuthHandler2.cancel();
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listB3 = E0.a.p(null);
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
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar3.e(null);
        } else {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: b0.B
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
                            h.c(obj2, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj2;
                            try {
                                c0028m2.getClass();
                                listB = E0.a.p(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj3;
                            try {
                                c0028m3.getClass();
                                httpAuthHandler2.cancel();
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        default:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj4 = list.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj4;
                            Object obj5 = list.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0028m4.getClass();
                                httpAuthHandler3.proceed(str, str2);
                                listB3 = E0.a.p(null);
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

    public static void v(U.f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_defaultConstructor", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar2) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i2) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar2.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar2.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar2.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar2.b(listB6);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnShowFileChooser", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar3) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i3) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar3.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar3.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar3.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar3.b(listB6);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnConsoleMessage", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar4) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i4) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar4.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar4.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar4.b(listB6);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsAlert", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i5 = 3;
            aVar4.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar5) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i5) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar5.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar5.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar5.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar5.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar5.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar5.b(listB6);
                            break;
                    }
                }
            });
        } else {
            aVar4.e(null);
        }
        Q.a aVar5 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsConfirm", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i6 = 4;
            aVar5.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar6) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i6) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar6.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar6.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar6.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar6.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar6.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar6.b(listB6);
                            break;
                    }
                }
            });
        } else {
            aVar5.e(null);
        }
        Q.a aVar6 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsPrompt", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar6.e(null);
        } else {
            final int i7 = 5;
            aVar6.e(new U.b() { // from class: b0.E
                @Override // U.b
                public final void e(Object obj, a aVar7) {
                    List listB;
                    List listB2;
                    List listB3;
                    List listB4;
                    List listB5;
                    List listB6;
                    switch (i7) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(new S(c0028m2), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar7.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s2 = (S) obj3;
                            Object obj4 = list.get(1);
                            h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0028m3.getClass();
                                s2.f572c = zBooleanValue;
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar7.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            h.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s3 = (S) obj5;
                            Object obj6 = list2.get(1);
                            h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0028m4.getClass();
                                s3.f573d = zBooleanValue2;
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar7.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            h.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s4 = (S) obj7;
                            Object obj8 = list3.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0028m5.getClass();
                                s4.f574e = zBooleanValue3;
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar7.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            h.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s5 = (S) obj9;
                            Object obj10 = list4.get(1);
                            h.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0028m6.getClass();
                                s5.f575f = zBooleanValue4;
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar7.b(listB5);
                            break;
                        default:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            h.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            S s6 = (S) obj11;
                            Object obj12 = list5.get(1);
                            h.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0028m7.getClass();
                                s6.f576g = zBooleanValue5;
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar7.b(listB6);
                            break;
                    }
                }
            });
        }
    }

    public static void w(U.f fVar, final C0028m c0028m) {
        K k2;
        h.e(fVar, "binaryMessenger");
        U.j c0017b = (c0028m == null || (k2 = c0028m.f641a) == null) ? new C0017b() : k2.a();
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i2) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar2.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar2.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar2.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar2.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar2.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar2.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar2.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar2.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar2.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar2.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar2.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar2.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar2.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar2.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar2.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar2.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar2.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar2, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar2.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar2.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar2.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar2.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar2.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i3 = 2;
            aVar2.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i3) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar3.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar3.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar3.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar3.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar3.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar3.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar3.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar3.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar3.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar3.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar3.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar3.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar3.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar3.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar3.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar3.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar3.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar3, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar3.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar3.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar3.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar3.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar3.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i4 = 6;
            aVar3.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i4) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar4.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar4.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar4.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar4.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar4.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar4.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar4.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar4.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar4.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar4.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar4.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar4.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar4.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar4.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar4.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar4.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar4.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar4, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar4.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar4.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar4.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar4.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar4.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i5 = 7;
            aVar4.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i5) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar5.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar5.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar5.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar5.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar5.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar5.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar5.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar5.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar5.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar5.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar5.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar5.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar5.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar5.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar5.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar5.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar5.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar5, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar5.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar5.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar5.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar5.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar5.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar4.e(null);
        }
        Q.a aVar5 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i6 = 8;
            aVar5.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i6) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar6.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar6.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar6.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar6.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar6.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar6.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar6.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar6.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar6.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar6.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar6.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar6.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar6.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar6.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar6.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar6.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar6.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar6, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar6.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar6.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar6.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar6.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar6.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar5.e(null);
        }
        Q.a aVar6 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i7 = 9;
            aVar6.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i7) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar7.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar7.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar7.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar7.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar7.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar7.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar7.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar7.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar7.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar7.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar7.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar7.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar7.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar7.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar7.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar7.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar7.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar7, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar7.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar7.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar7.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar7.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar7.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar6.e(null);
        }
        Q.a aVar7 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i8 = 10;
            aVar7.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i8) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar8.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar8.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar8.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar8.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar8.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar8.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar8.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar8.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar8.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar8.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar8.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar8.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar8.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar8.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar8.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar8.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar8.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar8, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar8.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar8.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar8.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar8.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar8.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar7.e(null);
        }
        Q.a aVar8 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i9 = 12;
            aVar8.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i9) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar9.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar9.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar9.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar9.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar9.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar9.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar9.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar9.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar9.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar9.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar9.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar9.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar9.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar9.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar9.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar9.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar9.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar9, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar9.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar9.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar9.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar9.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar9.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar8.e(null);
        }
        Q.a aVar9 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i10 = 13;
            aVar9.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i10) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar10.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar10.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar10.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar10.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar10.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar10.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar10.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar10.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar10.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar10.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar10.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar10.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar10.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar10.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar10.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar10.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar10.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar10, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar10.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar10.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar10.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar10.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar10.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar9.e(null);
        }
        Q.a aVar10 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i11 = 14;
            aVar10.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i11) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar11.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar11.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar11.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar11.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar11.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar11.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar11.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar11.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar11.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar11.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar11.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar11.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar11.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar11.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar11.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar11.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar11.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar11, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar11.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar11.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar11.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar11.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar11.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar10.e(null);
        }
        Q.a aVar11 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i12 = 11;
            aVar11.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i12) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar12.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar12.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar12.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar12.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar12.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar12.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar12.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar12.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar12.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar12.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar12.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar12.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar12.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar12.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar12.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar12.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar12.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar12, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar12.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar12.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar12.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar12.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar12.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar11.e(null);
        }
        Q.a aVar12 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i13 = 15;
            aVar12.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i13) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar13.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar13.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar13.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar13.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar13.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar13.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar13.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar13.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar13.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar13.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar13.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar13.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar13.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar13.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar13.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar13.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar13.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar13, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar13.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar13.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar13.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar13.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar13.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar12.e(null);
        }
        Q.a aVar13 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i14 = 16;
            aVar13.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i14) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar14.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar14.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar14.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar14.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar14.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar14.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar14.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar14.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar14.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar14.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar14.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar14.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar14.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar14.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar14.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar14.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar14.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar14, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar14.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar14.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar14.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar14.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar14.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar13.e(null);
        }
        Q.a aVar14 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i15 = 17;
            aVar14.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i15) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar15.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar15.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar15.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar15.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar15.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar15.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar15.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar15.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar15.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar15.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar15.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar15.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar15.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar15.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar15.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar15.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar15.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar15, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar15.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar15.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar15.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar15.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar15.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar14.e(null);
        }
        Q.a aVar15 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i16 = 18;
            aVar15.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i16) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar16.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar16.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar16.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar16.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar16.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar16.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar16.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar16.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar16.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar16.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar16.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar16.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar16.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar16.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar16.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar16.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar16.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar16, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar16.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar16.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar16.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar16.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar16.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar15.e(null);
        }
        Q.a aVar16 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i17 = 19;
            aVar16.e(new U.b() { // from class: b0.H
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i17) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar17.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar17.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar17.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar17.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar17.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar17.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar17.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar17.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar17.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar17.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar17.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar17.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar17.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar17.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar17.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar17.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar17.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar17, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar17.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar17.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar17.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar17.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar17.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar16.e(null);
        }
        Q.a aVar17 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i18 = 20;
            aVar17.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar18) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i18) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar18.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar18.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar18.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar18.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar18.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar18.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar18.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar18.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar18.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar18.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar18.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar18.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar18.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar18.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar18.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar18.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar18.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar18, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar18.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar18.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar18.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar18.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar18.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar17.e(null);
        }
        Q.a aVar18 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i19 = 21;
            aVar18.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar19) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i19) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar19.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar19.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar19.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar19.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar19.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar19.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar19.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar19.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar19.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar19.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar19.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar19.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar19.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar19.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar19.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar19.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar19.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar19, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar19.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar19.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar19.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar19.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar19.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar18.e(null);
        }
        Q.a aVar19 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i20 = 22;
            aVar19.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar110) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i20) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar110.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar110.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar110.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar110.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar110.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar110.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar110.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar110.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar110.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar110.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar110.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar110.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar110.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar110.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar110.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar110.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar110.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar110, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar110.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar110.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar110.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar110.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar110.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar19.e(null);
        }
        Q.a aVar20 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i21 = 1;
            aVar20.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar110) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i21) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar110.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar110.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar110.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar110.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar110.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar110.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar110.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar110.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar110.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar110.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar110.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar110.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar110.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar110.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar110.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar110.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar110.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar110, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar110.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar110.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar110.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar110.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar110.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar20.e(null);
        }
        Q.a aVar21 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i22 = 3;
            aVar21.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar110) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i22) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar110.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar110.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar110.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar110.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar110.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar110.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar110.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar110.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar110.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar110.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar110.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar110.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar110.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar110.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar110.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar110.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar110.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar110, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar110.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar110.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar110.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar110.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar110.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar21.e(null);
        }
        Q.a aVar22 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", c0017b, (H.a) null);
        if (c0028m != null) {
            final int i23 = 4;
            aVar22.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar110) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i23) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar110.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar110.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar110.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar110.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar110.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar110.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar110.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar110.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar110.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar110.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar110.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar110.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar110.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar110.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar110.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar110.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar110.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar110, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar110.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar110.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar110.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar110.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar110.b(listB22);
                            break;
                    }
                }
            });
        } else {
            aVar22.e(null);
        }
        Q.a aVar23 = new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", c0017b, (H.a) null);
        if (c0028m == null) {
            aVar23.e(null);
        } else {
            final int i24 = 5;
            aVar23.e(new U.b() { // from class: b0.H
                @Override // U.b
                public final void e(Object obj, a aVar110) {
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
                    List listB17;
                    List listB18;
                    List listB19;
                    List listB20;
                    List listB21;
                    List listB22;
                    switch (i24) {
                        case 0:
                            C0028m c0028m2 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m2.f641a.b.a(c0028m2.g(), ((Long) obj2).longValue());
                                listB = E0.a.p(null);
                            } catch (Throwable th) {
                                listB = p000a.a.b(th);
                            }
                            aVar110.b(listB);
                            break;
                        case 1:
                            C0028m c0028m3 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            h.c(obj3, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj3;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                c0028m3.getClass();
                                webView.setDownloadListener(downloadListener);
                                listB2 = E0.a.p(null);
                            } catch (Throwable th2) {
                                listB2 = p000a.a.b(th2);
                            }
                            aVar110.b(listB2);
                            break;
                        case 2:
                            C0028m c0028m4 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            h.c(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj4;
                            Object obj5 = list2.get(1);
                            h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c0028m4.f641a.b.a(webView2.getSettings(), ((Long) obj5).longValue());
                                listB3 = E0.a.p(null);
                            } catch (Throwable th3) {
                                listB3 = p000a.a.b(th3);
                            }
                            aVar110.b(listB3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            C0028m c0028m5 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            h.c(obj6, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj6;
                            S s2 = (S) list3.get(1);
                            try {
                                c0028m5.getClass();
                                webView3.setWebChromeClient(s2);
                                listB4 = E0.a.p(null);
                            } catch (Throwable th4) {
                                listB4 = p000a.a.b(th4);
                            }
                            aVar110.b(listB4);
                            break;
                        case 4:
                            C0028m c0028m6 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            h.c(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj7;
                            Object obj8 = list4.get(1);
                            h.c(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj8).longValue();
                            try {
                                c0028m6.getClass();
                                webView4.setBackgroundColor((int) jLongValue);
                                listB5 = E0.a.p(null);
                            } catch (Throwable th5) {
                                listB5 = p000a.a.b(th5);
                            }
                            aVar110.b(listB5);
                            break;
                        case 5:
                            C0028m c0028m7 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj).get(0);
                            h.c(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj9;
                            try {
                                c0028m7.getClass();
                                webView5.destroy();
                                listB6 = E0.a.p(null);
                            } catch (Throwable th6) {
                                listB6 = p000a.a.b(th6);
                            }
                            aVar110.b(listB6);
                            break;
                        case 6:
                            C0028m c0028m8 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            h.c(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj10;
                            Object obj11 = list5.get(1);
                            h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj11;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                c0028m8.getClass();
                                webView6.loadData(str, str2, str3);
                                listB7 = E0.a.p(null);
                            } catch (Throwable th7) {
                                listB7 = p000a.a.b(th7);
                            }
                            aVar110.b(listB7);
                            break;
                        case 7:
                            C0028m c0028m9 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            h.c(obj12, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj12;
                            String str4 = (String) list6.get(1);
                            Object obj13 = list6.get(2);
                            h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj13;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                c0028m9.getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                listB8 = E0.a.p(null);
                            } catch (Throwable th8) {
                                listB8 = p000a.a.b(th8);
                            }
                            aVar110.b(listB8);
                            break;
                        case 8:
                            C0028m c0028m10 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            h.c(obj14, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj14;
                            Object obj15 = list7.get(1);
                            h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            Object obj16 = list7.get(2);
                            h.c(obj16, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj16;
                            try {
                                c0028m10.getClass();
                                webView8.loadUrl(str9, map);
                                listB9 = E0.a.p(null);
                            } catch (Throwable th9) {
                                listB9 = p000a.a.b(th9);
                            }
                            aVar110.b(listB9);
                            break;
                        case 9:
                            C0028m c0028m11 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj17 = list8.get(0);
                            h.c(obj17, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj17;
                            Object obj18 = list8.get(1);
                            h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj18;
                            Object obj19 = list8.get(2);
                            h.c(obj19, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj19;
                            try {
                                c0028m11.getClass();
                                webView9.postUrl(str10, bArr);
                                listB10 = E0.a.p(null);
                            } catch (Throwable th10) {
                                listB10 = p000a.a.b(th10);
                            }
                            aVar110.b(listB10);
                            break;
                        case 10:
                            C0028m c0028m12 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj20 = ((List) obj).get(0);
                            h.c(obj20, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj20;
                            try {
                                c0028m12.getClass();
                                listB11 = E0.a.p(webView10.getUrl());
                            } catch (Throwable th11) {
                                listB11 = p000a.a.b(th11);
                            }
                            aVar110.b(listB11);
                            break;
                        case 11:
                            C0028m c0028m13 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj).get(0);
                            h.c(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj21;
                            try {
                                c0028m13.getClass();
                                webView11.goForward();
                                listB12 = E0.a.p(null);
                            } catch (Throwable th12) {
                                listB12 = p000a.a.b(th12);
                            }
                            aVar110.b(listB12);
                            break;
                        case 12:
                            C0028m c0028m14 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj).get(0);
                            h.c(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj22;
                            try {
                                c0028m14.getClass();
                                listB13 = E0.a.p(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th13) {
                                listB13 = p000a.a.b(th13);
                            }
                            aVar110.b(listB13);
                            break;
                        case 13:
                            C0028m c0028m15 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj).get(0);
                            h.c(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj23;
                            try {
                                c0028m15.getClass();
                                listB14 = E0.a.p(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th14) {
                                listB14 = p000a.a.b(th14);
                            }
                            aVar110.b(listB14);
                            break;
                        case 14:
                            C0028m c0028m16 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj).get(0);
                            h.c(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj24;
                            try {
                                c0028m16.getClass();
                                webView14.goBack();
                                listB15 = E0.a.p(null);
                            } catch (Throwable th15) {
                                listB15 = p000a.a.b(th15);
                            }
                            aVar110.b(listB15);
                            break;
                        case 15:
                            C0028m c0028m17 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj).get(0);
                            h.c(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj25;
                            try {
                                c0028m17.getClass();
                                webView15.reload();
                                listB16 = E0.a.p(null);
                            } catch (Throwable th16) {
                                listB16 = p000a.a.b(th16);
                            }
                            aVar110.b(listB16);
                            break;
                        case 16:
                            C0028m c0028m18 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj26 = list9.get(0);
                            h.c(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj26;
                            Object obj27 = list9.get(1);
                            h.c(obj27, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
                            try {
                                c0028m18.getClass();
                                webView16.clearCache(zBooleanValue);
                                listB17 = E0.a.p(null);
                            } catch (Throwable th17) {
                                listB17 = p000a.a.b(th17);
                            }
                            aVar110.b(listB17);
                            break;
                        case 17:
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj28 = list10.get(0);
                            h.c(obj28, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj29 = list10.get(1);
                            h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                            C0040z c0040z = new C0040z(aVar110, 1);
                            c0028m.getClass();
                            ((WebView) obj28).evaluateJavascript((String) obj29, new C0027l(c0040z, 1));
                            break;
                        case 18:
                            C0028m c0028m19 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj).get(0);
                            h.c(obj30, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj30;
                            try {
                                c0028m19.getClass();
                                listB18 = E0.a.p(webView17.getTitle());
                            } catch (Throwable th18) {
                                listB18 = p000a.a.b(th18);
                            }
                            aVar110.b(listB18);
                            break;
                        case 19:
                            C0028m c0028m20 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj).get(0);
                            h.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj31).booleanValue();
                            try {
                                c0028m20.getClass();
                                WebView.setWebContentsDebuggingEnabled(zBooleanValue2);
                                listB19 = E0.a.p(null);
                            } catch (Throwable th19) {
                                listB19 = p000a.a.b(th19);
                            }
                            aVar110.b(listB19);
                            break;
                        case 20:
                            C0028m c0028m21 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj32 = list11.get(0);
                            h.c(obj32, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj32;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                c0028m21.getClass();
                                webView18.setWebViewClient(webViewClient);
                                listB20 = E0.a.p(null);
                            } catch (Throwable th20) {
                                listB20 = p000a.a.b(th20);
                            }
                            aVar110.b(listB20);
                            break;
                        case 21:
                            C0028m c0028m22 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj33 = list12.get(0);
                            h.c(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj33;
                            Object obj34 = list12.get(1);
                            h.c(obj34, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C0037w c0037w = (C0037w) obj34;
                            try {
                                c0028m22.getClass();
                                webView19.addJavascriptInterface(c0037w, c0037w.f661a);
                                listB21 = E0.a.p(null);
                            } catch (Throwable th21) {
                                listB21 = p000a.a.b(th21);
                            }
                            aVar110.b(listB21);
                            break;
                        default:
                            C0028m c0028m23 = c0028m;
                            h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj35 = list13.get(0);
                            h.c(obj35, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj35;
                            Object obj36 = list13.get(1);
                            h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj36;
                            try {
                                c0028m23.getClass();
                                webView20.removeJavascriptInterface(str11);
                                listB22 = E0.a.p(null);
                            } catch (Throwable th22) {
                                listB22 = p000a.a.b(th22);
                            }
                            aVar110.b(listB22);
                            break;
                    }
                }
            });
        }
    }

    public static boolean x(View view, p004c0.b bVar) {
        if (view == null) {
            return false;
        }
        if (bVar.a(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                if (x(viewGroup.getChildAt(i2), bVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String y(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static ArrayList z(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public void r(boolean z2) {
    }

    public void s(boolean z2) {
    }
}
