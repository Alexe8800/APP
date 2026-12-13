package X;

import L.d;
import Q.b;
import T.k;
import U.m;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class a implements b, R.a, m {
    public final PackageManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f449e = new HashMap();

    public a(A.a aVar) {
        this.b = (PackageManager) aVar.f2c;
        aVar.f3d = this;
    }

    @Override // R.a
    public final void a(d dVar) {
        this.f447c = dVar;
        ((HashSet) dVar.f298d).add(this);
    }

    @Override // R.a
    public final void b() {
        ((HashSet) this.f447c.f298d).remove(this);
        this.f447c = null;
    }

    @Override // U.m
    public final boolean c(int i2, int i3, Intent intent) {
        HashMap map = this.f449e;
        if (!map.containsKey(Integer.valueOf(i2))) {
            return false;
        }
        ((k) map.remove(Integer.valueOf(i2))).c(i3 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
        return true;
    }

    @Override // R.a
    public final void d(d dVar) {
        this.f447c = dVar;
        ((HashSet) dVar.f298d).add(this);
    }

    @Override // R.a
    public final void f() {
        ((HashSet) this.f447c.f298d).remove(this);
        this.f447c = null;
    }

    public final void h(String str, String str2, boolean z2, k kVar) {
        if (this.f447c == null) {
            kVar.a("error", "Plugin not bound to an Activity", null);
            return;
        }
        if (Build.VERSION.SDK_INT < 23) {
            kVar.a("error", "Android version not supported", null);
            return;
        }
        HashMap map = this.f448d;
        if (map == null) {
            kVar.a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            kVar.a("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = kVar.hashCode();
        this.f449e.put(Integer.valueOf(iHashCode), kVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z2);
        this.f447c.f296a.startActivityForResult(intent, iHashCode);
    }

    public final HashMap i() {
        HashMap map = this.f448d;
        PackageManager packageManager = this.b;
        if (map == null) {
            this.f448d = new HashMap();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 23) {
                Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
                for (ResolveInfo resolveInfo : i2 >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                    String str = resolveInfo.activityInfo.name;
                    resolveInfo.loadLabel(packageManager).toString();
                    this.f448d.put(str, resolveInfo);
                }
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : this.f448d.keySet()) {
            map2.put(str2, ((ResolveInfo) this.f448d.get(str2)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // Q.b
    public final void e(Q.a aVar) {
    }

    @Override // Q.b
    public final void g(Q.a aVar) {
    }
}
