package p002b0;

import E0.a;
import U.c;
import java.util.List;
import o0.l;
import p0.h;
import p008e0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f550c;

    public /* synthetic */ D(L l2, int i2) {
        this.b = i2;
        this.f550c = l2;
    }

    @Override // U.c
    public final void b(Object obj) {
        switch (this.b) {
            case 0:
                boolean z2 = obj instanceof List;
                l lVar = (l) this.f550c.f561d;
                if (!z2) {
                    lVar.h(new M(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt"))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        lVar.h(new M((String) list.get(0)));
                    } else {
                        Object obj2 = list.get(0);
                        h.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        h.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        lVar.h(new M(a.j(new C0016a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                boolean z3 = obj instanceof List;
                l lVar2 = (l) this.f550c.f561d;
                if (!z3) {
                    lVar2.h(new M(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert"))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        lVar2.h(new M(g.f676a));
                    } else {
                        Object obj4 = list2.get(0);
                        h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        h.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        lVar2.h(new M(a.j(new C0016a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            case 2:
                boolean z4 = obj instanceof List;
                l lVar3 = (l) this.f550c.f561d;
                if (!z4) {
                    lVar3.h(new M(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser"))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        h.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        h.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        lVar3.h(new M(a.j(new C0016a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    } else if (list3.get(0) != null) {
                        Object obj8 = list3.get(0);
                        h.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        lVar3.h(new M((List) obj8));
                    } else {
                        lVar3.h(new M(a.j(new C0016a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
            default:
                boolean z5 = obj instanceof List;
                l lVar4 = (l) this.f550c.f561d;
                if (!z5) {
                    lVar4.h(new M(a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm"))));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj9 = list4.get(0);
                        h.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list4.get(1);
                        h.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        lVar4.h(new M(a.j(new C0016a((String) obj9, (String) obj10, (String) list4.get(2)))));
                    } else if (list4.get(0) != null) {
                        Object obj11 = list4.get(0);
                        h.c(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                        lVar4.h(new M((Boolean) obj11));
                    } else {
                        lVar4.h(new M(a.j(new C0016a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
        }
    }
}
