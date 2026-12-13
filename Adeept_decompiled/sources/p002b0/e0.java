package p002b0;

import K.t;
import Q.a;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import f0.f;
import io.flutter.plugin.platform.g;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends WebView implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f624d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0028m f625a;
    public WebViewClient b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O f626c;

    public e0(C0028m c0028m) {
        super(c0028m.f641a.f558d);
        this.f625a = c0028m;
        this.b = new WebViewClient();
        this.f626c = new O();
        setWebViewClient(this.b);
        setWebChromeClient(this.f626c);
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f626c;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t tVar;
        super.onAttachedToWindow();
        this.f625a.f641a.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ViewParent parent = this;
            while (true) {
                if (parent.getParent() == null) {
                    tVar = null;
                    break;
                }
                parent = parent.getParent();
                if (parent instanceof t) {
                    tVar = (t) parent;
                    break;
                }
            }
            if (tVar != null) {
                tVar.setImportantForAutofill(1);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i2, final int i3, final int i4, final int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        this.f625a.f641a.c(new Runnable() { // from class: b0.d0
            @Override // java.lang.Runnable
            public final void run() {
                long j2 = i2;
                long j3 = i3;
                long j4 = i4;
                long j5 = i5;
                C0031p c0031p = new C0031p(4);
                e0 e0Var = this.b;
                C0028m c0028m = e0Var.f625a;
                c0028m.getClass();
                K k2 = c0028m.f641a;
                k2.getClass();
                new a(k2.f556a, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", k2.a(), (H.a) null).d(f.C(e0Var, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)), new G(1, c0031p));
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof O)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        O o2 = (O) webChromeClient;
        this.f626c = o2;
        o2.f566a = this.b;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.b = webViewClient;
        this.f626c.f566a = webViewClient;
    }

    @Override // io.flutter.plugin.platform.g
    public View getView() {
        return this;
    }
}
