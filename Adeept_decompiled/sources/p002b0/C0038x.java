package p002b0;

import E0.a;
import U.b;
import U.c;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p0.h;

/* JADX INFO: renamed from: b0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0038x implements c, b {
    public final /* synthetic */ int b;

    public /* synthetic */ C0038x(int i2) {
        this.b = i2;
    }

    @Override // U.c
    public void b(Object obj) {
        switch (this.b) {
            case 0:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance"));
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        h.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        h.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj2, (String) obj3, (String) list.get(2)));
                    }
                }
                break;
            case 1:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance"));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() > 1) {
                        Object obj4 = list2.get(0);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj4, (String) obj5, (String) list2.get(2)));
                    }
                }
                break;
            case 2:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance"));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        h.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj6, (String) obj7, (String) list3.get(2)));
                    }
                }
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 8:
            case 12:
            case 13:
            default:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance"));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj8 = list4.get(0);
                        h.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        h.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj8, (String) obj9, (String) list4.get(2)));
                    }
                }
                break;
            case 4:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart"));
                } else {
                    List list5 = (List) obj;
                    if (list5.size() > 1) {
                        Object obj10 = list5.get(0);
                        h.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj10, (String) obj11, (String) list5.get(2)));
                    }
                }
                break;
            case 5:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance"));
                } else {
                    List list6 = (List) obj;
                    if (list6.size() > 1) {
                        Object obj12 = list6.get(0);
                        h.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj12, (String) obj13, (String) list6.get(2)));
                    }
                }
                break;
            case 6:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance"));
                } else {
                    List list7 = (List) obj;
                    if (list7.size() > 1) {
                        Object obj14 = list7.get(0);
                        h.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj14, (String) obj15, (String) list7.get(2)));
                    }
                }
                break;
            case 7:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance"));
                } else {
                    List list8 = (List) obj;
                    if (list8.size() > 1) {
                        Object obj16 = list8.get(0);
                        h.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        h.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj16, (String) obj17, (String) list8.get(2)));
                    }
                }
                break;
            case 9:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance"));
                } else {
                    List list9 = (List) obj;
                    if (list9.size() > 1) {
                        Object obj18 = list9.get(0);
                        h.c(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        h.c(obj19, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj18, (String) obj19, (String) list9.get(2)));
                    }
                }
                break;
            case 10:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage"));
                } else {
                    List list10 = (List) obj;
                    if (list10.size() > 1) {
                        Object obj20 = list10.get(0);
                        h.c(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        h.c(obj21, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj20, (String) obj21, (String) list10.get(2)));
                    }
                }
                break;
            case 11:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance"));
                } else {
                    List list11 = (List) obj;
                    if (list11.size() > 1) {
                        Object obj22 = list11.get(0);
                        h.c(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        h.c(obj23, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj22, (String) obj23, (String) list11.get(2)));
                    }
                }
                break;
            case 14:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance"));
                } else {
                    List list12 = (List) obj;
                    if (list12.size() > 1) {
                        Object obj24 = list12.get(0);
                        h.c(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        h.c(obj25, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj24, (String) obj25, (String) list12.get(2)));
                    }
                }
                break;
            case 15:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_newInstance"));
                } else {
                    List list13 = (List) obj;
                    if (list13.size() > 1) {
                        Object obj26 = list13.get(0);
                        h.c(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        h.c(obj27, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj26, (String) obj27, (String) list13.get(2)));
                    }
                }
                break;
            case 16:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt"));
                    int i2 = S.f571h;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        int i3 = S.f571h;
                    } else {
                        Object obj28 = list14.get(0);
                        h.c(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        h.c(obj29, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i4 = S.f571h;
                    }
                }
                break;
            case 17:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged"));
                    int i5 = S.f571h;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        int i6 = S.f571h;
                    } else {
                        Object obj30 = list15.get(0);
                        h.c(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        h.c(obj31, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i7 = S.f571h;
                    }
                }
                break;
            case 18:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView"));
                    int i8 = S.f571h;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        int i9 = S.f571h;
                    } else {
                        Object obj32 = list16.get(0);
                        h.c(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        h.c(obj33, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj32, (String) obj33, (String) list16.get(2)));
                        int i10 = S.f571h;
                    }
                }
                break;
            case 19:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest"));
                    int i11 = S.f571h;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        int i12 = S.f571h;
                    } else {
                        Object obj34 = list17.get(0);
                        h.c(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        h.c(obj35, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj34, (String) obj35, (String) list17.get(2)));
                        int i13 = S.f571h;
                    }
                }
                break;
            case 20:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView"));
                    int i14 = S.f571h;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        int i15 = S.f571h;
                    } else {
                        Object obj36 = list18.get(0);
                        h.c(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        h.c(obj37, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj36, (String) obj37, (String) list18.get(2)));
                        int i16 = S.f571h;
                    }
                }
                break;
            case 21:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage"));
                    int i17 = S.f571h;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        int i18 = S.f571h;
                    } else {
                        Object obj38 = list19.get(0);
                        h.c(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        h.c(obj39, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj38, (String) obj39, (String) list19.get(2)));
                        int i19 = S.f571h;
                    }
                }
                break;
            case 22:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt"));
                    int i20 = S.f571h;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        int i21 = S.f571h;
                    } else {
                        Object obj40 = list20.get(0);
                        h.c(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        h.c(obj41, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj40, (String) obj41, (String) list20.get(2)));
                        int i22 = S.f571h;
                    }
                }
                break;
            case 23:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance"));
                } else {
                    List list21 = (List) obj;
                    if (list21.size() > 1) {
                        Object obj42 = list21.get(0);
                        h.c(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list21.get(1);
                        h.c(obj43, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj42, (String) obj43, (String) list21.get(2)));
                    }
                }
                break;
            case 24:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance"));
                } else {
                    List list22 = (List) obj;
                    if (list22.size() > 1) {
                        Object obj44 = list22.get(0);
                        h.c(obj44, "null cannot be cast to non-null type kotlin.String");
                        Object obj45 = list22.get(1);
                        h.c(obj45, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj44, (String) obj45, (String) list22.get(2)));
                    }
                }
                break;
            case 25:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance"));
                } else {
                    List list23 = (List) obj;
                    if (list23.size() > 1) {
                        Object obj46 = list23.get(0);
                        h.c(obj46, "null cannot be cast to non-null type kotlin.String");
                        Object obj47 = list23.get(1);
                        h.c(obj47, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj46, (String) obj47, (String) list23.get(2)));
                    }
                }
                break;
            case 26:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance"));
                } else {
                    List list24 = (List) obj;
                    if (list24.size() > 1) {
                        Object obj48 = list24.get(0);
                        h.c(obj48, "null cannot be cast to non-null type kotlin.String");
                        Object obj49 = list24.get(1);
                        h.c(obj49, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj48, (String) obj49, (String) list24.get(2)));
                    }
                }
                break;
            case 27:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance"));
                } else {
                    List list25 = (List) obj;
                    if (list25.size() > 1) {
                        Object obj50 = list25.get(0);
                        h.c(obj50, "null cannot be cast to non-null type kotlin.String");
                        Object obj51 = list25.get(1);
                        h.c(obj51, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj50, (String) obj51, (String) list25.get(2)));
                    }
                }
                break;
        }
    }

    @Override // U.b
    public void e(Object obj, A.a aVar) {
        List listB;
        List listB2;
        List listB3;
        List listB4;
        List listB5;
        switch (this.b) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                h.c(obj2, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj2).onCustomViewHidden();
                    listB = a.p(null);
                } catch (Throwable th) {
                    listB = p000a.a.b(th);
                }
                aVar.b(listB);
                break;
            case 8:
                h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                h.c(obj3, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj3;
                Object obj4 = list.get(1);
                h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj4;
                Object obj5 = list.get(2);
                h.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                Object obj6 = list.get(3);
                h.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, zBooleanValue, ((Boolean) obj6).booleanValue());
                    listB2 = a.p(null);
                } catch (Throwable th2) {
                    listB2 = p000a.a.b(th2);
                }
                aVar.b(listB2);
                break;
            case 12:
                h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj7 = list2.get(0);
                h.c(obj7, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj7;
                Object obj8 = list2.get(1);
                h.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj8).toArray(new String[0]));
                    listB3 = a.p(null);
                } catch (Throwable th3) {
                    listB3 = p000a.a.b(th3);
                }
                aVar.b(listB3);
                break;
            case 13:
                h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj9 = ((List) obj).get(0);
                h.c(obj9, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj9).deny();
                    listB4 = a.p(null);
                } catch (Throwable th4) {
                    listB4 = p000a.a.b(th4);
                }
                aVar.b(listB4);
                break;
            default:
                h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj10 = ((List) obj).get(0);
                h.c(obj10, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj10).deleteAllData();
                    listB5 = a.p(null);
                } catch (Throwable th5) {
                    listB5 = p000a.a.b(th5);
                }
                aVar.b(listB5);
                break;
        }
    }

    public /* synthetic */ C0038x(int i2, Object obj) {
        this.b = i2;
    }
}
