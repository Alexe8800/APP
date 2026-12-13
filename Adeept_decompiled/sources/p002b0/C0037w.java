package p002b0;

import android.webkit.JavascriptInterface;

/* JADX INFO: renamed from: b0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0037w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f661a;
    public final C0028m b;

    public C0037w(String str, C0028m c0028m) {
        this.f661a = str;
        this.b = c0028m;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        C0028m c0028m = this.b;
        c0028m.f641a.c(new RunnableC0036v(0, this, str));
    }
}
