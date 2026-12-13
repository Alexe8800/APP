package p002b0;

import C0.x;
import K.w;
import L.d;
import Q.b;
import R.a;
import U.f;
import U.j;
import android.content.Context;
import android.os.Build;
import android.webkit.WebViewClient;
import io.flutter.plugin.platform.m;
import java.util.HashMap;
import java.util.List;
import p0.h;
import p008e0.e;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements b, a {
    public Q.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K f607c;

    @Override // R.a
    public final void a(d dVar) {
        this.f607c.f558d = dVar.f296a;
    }

    @Override // R.a
    public final void b() {
        this.f607c.f558d = (Context) this.b.f368a;
    }

    @Override // R.a
    public final void d(d dVar) {
        K k2 = this.f607c;
        if (k2 != null) {
            k2.f558d = dVar.f296a;
        }
    }

    @Override // Q.b
    public final void e(Q.a aVar) {
        K k2 = this.f607c;
        if (k2 != null) {
            e eVar = C0022g.b;
            f fVar = k2.f556a;
            E0.a.t(fVar, null);
            p000a.a.t(fVar, null);
            p000a.a.w(fVar, null);
            E0.a.w(fVar, null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", new C0017b(), (H.a) null).e(null);
            C0017b c0017b = new C0017b();
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", c0017b, (H.a) null).e(null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", c0017b, (H.a) null).e(null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", new C0017b(), (H.a) null).e(null);
            p000a.a.v(fVar, null);
            E0.a.u(fVar, null);
            C0017b c0017b2 = new C0017b();
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", c0017b2, (H.a) null).e(null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", c0017b2, (H.a) null).e(null);
            C0017b c0017b3 = new C0017b();
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", c0017b3, (H.a) null).e(null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", c0017b3, (H.a) null).e(null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", new C0017b(), (H.a) null).e(null);
            E0.a.v(fVar, null);
            new Q.a(fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", new C0017b(), (H.a) null).e(null);
            p000a.a.u(fVar, null);
            C0019d c0019d = this.f607c.b;
            c0019d.f615g.removeCallbacks(new RunnableC0018c(c0019d, 1));
            c0019d.f617i = true;
            this.f607c = null;
        }
    }

    @Override // R.a
    public final void f() {
        this.f607c.f558d = (Context) this.b.f368a;
    }

    @Override // Q.b
    public final void g(Q.a aVar) {
        int i2 = 3;
        int i3 = 12;
        int i4 = 8;
        int i5 = 6;
        final int i6 = 1;
        int i7 = 5;
        int i8 = 4;
        final int i9 = 0;
        this.b = aVar;
        f fVar = (f) aVar.b;
        Context context = (Context) aVar.f368a;
        K k2 = new K(fVar, context, new C0033s(context.getAssets(), (x) aVar.f370d));
        this.f607c = k2;
        C0035u c0035u = new C0035u(k2.b);
        HashMap map = (HashMap) ((m) aVar.f369c).f857a;
        if (!map.containsKey("plugins.flutter.io/webview")) {
            map.put("plugins.flutter.io/webview", c0035u);
        }
        K k3 = this.f607c;
        k3.getClass();
        e eVar = C0022g.b;
        C0019d c0019d = k3.b;
        f fVar2 = k3.f556a;
        E0.a.t(fVar2, c0019d);
        p000a.a.t(fVar2, new C0028m(k3, 0));
        p000a.a.w(fVar2, new C0028m(k3, 10));
        E0.a.w(fVar2, new C0028m(k3, 7));
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", k3.a(), (H.a) null).e(new w(i7, new C0028m(k3, 4)));
        final C0028m c0028m = new C0028m(k3, 9);
        j jVarA = k3.a();
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", jVarA, (H.a) null).e(new U.b() { // from class: b0.J
            @Override // U.b
            public final void e(Object obj, A.a aVar2) {
                List listB;
                List listB2;
                switch (i9) {
                    case 0:
                        C0028m c0028m2 = c0028m;
                        h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            c0028m2.f641a.b.a(Build.VERSION.SDK_INT >= 24 ? new a0(c0028m2) : new Y(c0028m2), ((Long) obj2).longValue());
                            listB = E0.a.p(null);
                            break;
                        } catch (Throwable th) {
                            listB = p000a.a.b(th);
                        }
                        aVar2.b(listB);
                        return;
                    default:
                        C0028m c0028m3 = c0028m;
                        h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj3 = list.get(0);
                        h.c(obj3, "null cannot be cast to non-null type android.webkit.WebViewClient");
                        WebViewClient webViewClient = (WebViewClient) obj3;
                        Object obj4 = list.get(1);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        try {
                            if (webViewClient instanceof Y) {
                                ((Y) webViewClient).f599c = zBooleanValue;
                            } else {
                                c0028m3.f641a.getClass();
                                if (!(Build.VERSION.SDK_INT >= 24) || !(webViewClient instanceof a0)) {
                                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                                }
                                ((a0) webViewClient).b = zBooleanValue;
                            }
                            listB2 = E0.a.p(null);
                        } catch (Throwable th2) {
                            listB2 = p000a.a.b(th2);
                        }
                        aVar2.b(listB2);
                        return;
                }
            }
        });
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", jVarA, (H.a) null).e(new U.b() { // from class: b0.J
            @Override // U.b
            public final void e(Object obj, A.a aVar2) {
                List listB;
                List listB2;
                switch (i6) {
                    case 0:
                        C0028m c0028m2 = c0028m;
                        h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj2 = ((List) obj).get(0);
                        h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            c0028m2.f641a.b.a(Build.VERSION.SDK_INT >= 24 ? new a0(c0028m2) : new Y(c0028m2), ((Long) obj2).longValue());
                            listB = E0.a.p(null);
                            break;
                        } catch (Throwable th) {
                            listB = p000a.a.b(th);
                        }
                        aVar2.b(listB);
                        return;
                    default:
                        C0028m c0028m3 = c0028m;
                        h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        Object obj3 = list.get(0);
                        h.c(obj3, "null cannot be cast to non-null type android.webkit.WebViewClient");
                        WebViewClient webViewClient = (WebViewClient) obj3;
                        Object obj4 = list.get(1);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        try {
                            if (webViewClient instanceof Y) {
                                ((Y) webViewClient).f599c = zBooleanValue;
                            } else {
                                c0028m3.f641a.getClass();
                                if (!(Build.VERSION.SDK_INT >= 24) || !(webViewClient instanceof a0)) {
                                    throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
                                }
                                ((a0) webViewClient).b = zBooleanValue;
                            }
                            listB2 = E0.a.p(null);
                        } catch (Throwable th2) {
                            listB2 = p000a.a.b(th2);
                        }
                        aVar2.b(listB2);
                        return;
                }
            }
        });
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", k3.a(), (H.a) null).e(new w(i8, new C0028m(k3, 1)));
        p000a.a.v(fVar2, new C0028m(k3, 6));
        E0.a.u(fVar2, new C0028m(k3, 2));
        C0028m c0028m2 = new C0028m(k3, 8);
        j jVarA2 = k3.a();
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", jVarA2, (H.a) null).e(new w(i5, c0028m2));
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", jVarA2, (H.a) null).e(new C0038x(29, c0028m2));
        H.a aVar2 = new H.a(15);
        j jVarA3 = k3.a();
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", jVarA3, (H.a) null).e(new C0038x(i3, aVar2));
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", jVarA3, (H.a) null).e(new C0038x(13, aVar2));
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", k3.a(), (H.a) null).e(new C0038x(i2, new H.a(12)));
        E0.a.v(fVar2, new C0028m(k3, 5));
        new Q.a(fVar2, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", k3.a(), (H.a) null).e(new C0038x(i4, new H.a(14)));
        p000a.a.u(fVar2, new C0028m(k3, 3));
    }
}
