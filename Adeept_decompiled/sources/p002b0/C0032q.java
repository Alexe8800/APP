package p002b0;

import Q.a;
import android.webkit.DownloadListener;
import f0.f;
import p0.h;

/* JADX INFO: renamed from: b0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0032q implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0028m f649a;

    public C0032q(C0028m c0028m) {
        this.f649a = c0028m;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j2) {
        C0028m c0028m = this.f649a;
        c0028m.f641a.c(new Runnable() { // from class: b0.o
            @Override // java.lang.Runnable
            public final void run() {
                C0031p c0031p = new C0031p(0);
                C0032q c0032q = this.b;
                C0028m c0028m2 = c0032q.f649a;
                String str5 = str;
                h.e(str5, "urlArg");
                String str6 = str2;
                h.e(str6, "userAgentArg");
                String str7 = str3;
                h.e(str7, "contentDispositionArg");
                String str8 = str4;
                h.e(str8, "mimetypeArg");
                K k2 = c0028m2.f641a;
                k2.getClass();
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", k2.a(), (H.a) null).d(f.C(c0032q, str5, str6, str7, str8, Long.valueOf(j2)), new C0038x(4, c0031p));
            }
        });
    }
}
