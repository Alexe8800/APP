package p002b0;

import Q.a;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import f0.f;
import java.util.Random;
import p0.h;
import p019r.i;
import p019r.m;

/* JADX INFO: renamed from: b0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0036v implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f660d;

    public /* synthetic */ RunnableC0036v(int i2, Object obj, Object obj2) {
        this.b = i2;
        this.f659c = obj;
        this.f660d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f660d;
        Object obj2 = this.f659c;
        switch (this.b) {
            case 0:
                C0031p c0031p = new C0031p(0);
                C0037w c0037w = (C0037w) obj2;
                C0028m c0028m = c0037w.b;
                String str = (String) obj;
                h.e(str, "messageArg");
                K k2 = c0028m.f641a;
                k2.getClass();
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", k2.a(), (H.a) null).d(f.C(c0037w, str), new C0038x(10, c0031p));
                break;
            default:
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? m.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new i((Context) obj, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }
}
