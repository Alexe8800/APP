package p002b0;

import E0.a;
import U.c;
import java.util.List;
import o0.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p0.h;
import p008e0.d;
import p008e0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f554c;

    public /* synthetic */ I(int i2, l lVar) {
        this.b = i2;
        this.f554c = lVar;
    }

    @Override // U.c
    public final void b(Object obj) {
        switch (this.b) {
            case 0:
                l lVar = this.f554c;
                if (!(obj instanceof List)) {
                    lVar.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted"))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        lVar.h(new d(g.f676a));
                    } else {
                        Object obj2 = list.get(0);
                        h.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        h.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        lVar.h(new d(a.j(new C0016a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                l lVar2 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar2.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading"))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        lVar2.h(new d(g.f676a));
                    } else {
                        Object obj4 = list2.get(0);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        lVar2.h(new d(a.j(new C0016a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            case 2:
                l lVar3 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar3.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished"))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        lVar3.h(new d(g.f676a));
                    } else {
                        Object obj6 = list3.get(0);
                        h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        h.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        lVar3.h(new d(a.j(new C0016a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    }
                }
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                l lVar4 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar4.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedError"))));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        lVar4.h(new d(g.f676a));
                    } else {
                        Object obj8 = list4.get(0);
                        h.c(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        h.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        lVar4.h(new d(a.j(new C0016a((String) obj8, (String) obj9, (String) list4.get(2)))));
                    }
                }
                break;
            case 4:
                l lVar5 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar5.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest"))));
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        lVar5.h(new d(g.f676a));
                    } else {
                        Object obj10 = list5.get(0);
                        h.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        h.c(obj11, "null cannot be cast to non-null type kotlin.String");
                        lVar5.h(new d(a.j(new C0016a((String) obj10, (String) obj11, (String) list5.get(2)))));
                    }
                }
                break;
            case 5:
                l lVar6 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar6.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.urlLoading"))));
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        lVar6.h(new d(g.f676a));
                    } else {
                        Object obj12 = list6.get(0);
                        h.c(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        h.c(obj13, "null cannot be cast to non-null type kotlin.String");
                        lVar6.h(new d(a.j(new C0016a((String) obj12, (String) obj13, (String) list6.get(2)))));
                    }
                }
                break;
            case 6:
                l lVar7 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar7.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory"))));
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        lVar7.h(new d(g.f676a));
                    } else {
                        Object obj14 = list7.get(0);
                        h.c(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        h.c(obj15, "null cannot be cast to non-null type kotlin.String");
                        lVar7.h(new d(a.j(new C0016a((String) obj14, (String) obj15, (String) list7.get(2)))));
                    }
                }
                break;
            default:
                l lVar8 = this.f554c;
                if (!(obj instanceof List)) {
                    lVar8.h(new d(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError"))));
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        lVar8.h(new d(g.f676a));
                    } else {
                        Object obj16 = list8.get(0);
                        h.c(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        h.c(obj17, "null cannot be cast to non-null type kotlin.String");
                        lVar8.h(new d(a.j(new C0016a((String) obj16, (String) obj17, (String) list8.get(2)))));
                    }
                }
                break;
        }
    }
}
