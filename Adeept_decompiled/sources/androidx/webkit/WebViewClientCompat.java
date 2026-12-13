package androidx.webkit;

import A.a;
import android.os.Build;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p002b0.X;
import p002b0.Y;
import p019r.f;
import p023w.b;
import p023w.d;
import p023w.h;
import p023w.k;
import p023w.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f541a = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    public static void a(a aVar) {
        if (!E0.a.o("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            b bVar = k.f1202a;
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        b bVar2 = k.f1203c;
        if (bVar2.a()) {
            if (((SafeBrowsingResponse) aVar.f2c) == null) {
                f fVar = l.f1205a;
                aVar.f2c = d.a(((WebkitToCompatConverterBoundaryInterface) fVar.b).convertSafeBrowsingResponse(Proxy.getInvocationHandler((SafeBrowsingResponseBoundaryInterface) aVar.f3d)));
            }
            ((SafeBrowsingResponse) aVar.f2c).showInterstitial(true);
            return;
        }
        if (!bVar2.b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        if (((SafeBrowsingResponseBoundaryInterface) aVar.f3d) == null) {
            f fVar2 = l.f1205a;
            aVar.f3d = (SafeBrowsingResponseBoundaryInterface) E0.a.d(SafeBrowsingResponseBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) fVar2.b).convertSafeBrowsingResponse((SafeBrowsingResponse) aVar.f2c));
        }
        ((SafeBrowsingResponseBoundaryInterface) aVar.f3d).showInterstitial(true);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f541a;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        h hVar = new h();
        hVar.b = (WebResourceErrorBoundaryInterface) E0.a.d(WebResourceErrorBoundaryInterface.class, invocationHandler);
        Y y2 = (Y) this;
        y2.b.f641a.c(new X(y2, webView, webResourceRequest, hVar, 0));
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i2, InvocationHandler invocationHandler) {
        a aVar = new a(18, false);
        aVar.f3d = (SafeBrowsingResponseBoundaryInterface) E0.a.d(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        a(aVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i2, SafeBrowsingResponse safeBrowsingResponse) {
        a aVar = new a(18, false);
        aVar.f2c = safeBrowsingResponse;
        a(aVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        h hVar = new h();
        hVar.f1200a = webResourceError;
        Y y2 = (Y) this;
        y2.b.f641a.c(new X(y2, webView, webResourceRequest, hVar, 0));
    }
}
