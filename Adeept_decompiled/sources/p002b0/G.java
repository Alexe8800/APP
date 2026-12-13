package p002b0;

import E0.a;
import U.c;
import android.view.View;
import java.util.List;
import o0.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p0.h;
import p004c0.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements c, b {
    public final /* synthetic */ int b;

    public /* synthetic */ G(int i2) {
        this.b = i2;
    }

    @Override // p004c0.b
    public boolean a(View view) {
        return view.hasFocus();
    }

    @Override // U.c
    public void b(Object obj) {
        switch (this.b) {
            case 0:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance"));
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
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged"));
                    int i2 = e0.f624d;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i3 = e0.f624d;
                    } else {
                        Object obj4 = list2.get(0);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i4 = e0.f624d;
                    }
                }
                break;
            case 2:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance"));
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
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestErrorCompat"));
                    int i5 = Y.f598d;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i6 = Y.f598d;
                    } else {
                        Object obj8 = list4.get(0);
                        h.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        h.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i7 = Y.f598d;
                    }
                }
                break;
            case 4:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError"));
                    int i8 = a0.f605c;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i9 = a0.f605c;
                    } else {
                        Object obj10 = list5.get(0);
                        h.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        a.j(new C0016a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i10 = a0.f605c;
                    }
                }
                break;
            default:
                if (!(obj instanceof List)) {
                    a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance"));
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
        }
    }

    public /* synthetic */ G(int i2, l lVar) {
        this.b = i2;
    }
}
