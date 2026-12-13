package K;

import android.util.Log;
import android.view.View;
import android.webkit.WebStorage;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p002b0.C0016a;
import p002b0.C0024i;
import p002b0.C0028m;
import p002b0.C0032q;
import p002b0.C0037w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements U.c, U.b, p004c0.b {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f266c;

    public /* synthetic */ w(int i2, Object obj) {
        this.b = i2;
        this.f266c = obj;
    }

    @Override // p004c0.b
    public boolean a(View view) {
        int i2 = 0;
        while (true) {
            Class[] clsArr = (Class[]) this.f266c;
            if (i2 >= clsArr.length) {
                return false;
            }
            if (clsArr[i2].isInstance(view)) {
                return true;
            }
            i2++;
        }
    }

    @Override // U.c
    public void b(Object obj) {
        switch (this.b) {
            case 1:
                boolean z2 = false;
                if (obj != null) {
                    try {
                        z2 = ((JSONObject) obj).getBoolean("handled");
                    } catch (JSONException e2) {
                        Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e2);
                    }
                }
                ((C) ((w) this.f266c).f266c).a(z2);
                break;
            default:
                boolean z3 = obj instanceof List;
                long j2 = ((C0024i) this.f266c).f630c;
                if (!z3) {
                    E0.a.j(p000a.a.a("dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference"));
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j2);
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        p0.h.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        p0.h.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        E0.a.j(new C0016a((String) obj2, (String) obj3, (String) list.get(2)));
                        Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j2);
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
        switch (this.b) {
            case 4:
                C0028m c0028m = (C0028m) this.f266c;
                p0.h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                p0.h.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    c0028m.f641a.b.a(new C0032q(c0028m), ((Long) obj2).longValue());
                    listB = E0.a.p(null);
                } catch (Throwable th) {
                    listB = p000a.a.b(th);
                }
                aVar.b(listB);
                break;
            case 5:
                C0028m c0028m2 = (C0028m) this.f266c;
                p0.h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                p0.h.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj3).longValue();
                Object obj4 = list.get(1);
                p0.h.c(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    c0028m2.f641a.b.a(new C0037w((String) obj4, c0028m2), jLongValue);
                    listB2 = E0.a.p(null);
                } catch (Throwable th2) {
                    listB2 = p000a.a.b(th2);
                }
                aVar.b(listB2);
                break;
            default:
                C0028m c0028m3 = (C0028m) this.f266c;
                p0.h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj5 = ((List) obj).get(0);
                p0.h.c(obj5, "null cannot be cast to non-null type kotlin.Long");
                try {
                    c0028m3.f641a.b.a(WebStorage.getInstance(), ((Long) obj5).longValue());
                    listB3 = E0.a.p(null);
                } catch (Throwable th3) {
                    listB3 = p000a.a.b(th3);
                }
                aVar.b(listB3);
                break;
        }
    }
}
