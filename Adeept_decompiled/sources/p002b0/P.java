package p002b0;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import java.util.Objects;
import o0.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements l {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S f567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsResult f568d;

    public /* synthetic */ P(S s2, JsResult jsResult, int i2) {
        this.b = i2;
        this.f567c = s2;
        this.f568d = jsResult;
    }

    @Override // o0.l
    public final Object h(Object obj) {
        M m2 = (M) obj;
        switch (this.b) {
            case 0:
                S s2 = this.f567c;
                s2.getClass();
                if (!m2.f564d) {
                    boolean zEquals = Boolean.TRUE.equals(m2.b);
                    JsResult jsResult = this.f568d;
                    if (!zEquals) {
                        jsResult.cancel();
                    } else {
                        jsResult.confirm();
                    }
                } else {
                    K k2 = s2.b.f641a;
                    Throwable th = m2.f563c;
                    Objects.requireNonNull(th);
                    k2.getClass();
                    K.b(th);
                }
                break;
            case 1:
                S s3 = this.f567c;
                s3.getClass();
                if (!m2.f564d) {
                    this.f568d.confirm();
                } else {
                    K k3 = s3.b.f641a;
                    Throwable th2 = m2.f563c;
                    Objects.requireNonNull(th2);
                    k3.getClass();
                    K.b(th2);
                }
                break;
            default:
                S s4 = this.f567c;
                s4.getClass();
                if (!m2.f564d) {
                    String str = (String) m2.b;
                    JsPromptResult jsPromptResult = (JsPromptResult) this.f568d;
                    if (str == null) {
                        jsPromptResult.cancel();
                    } else {
                        jsPromptResult.confirm(str);
                    }
                } else {
                    K k4 = s4.b.f641a;
                    Throwable th3 = m2.f563c;
                    Objects.requireNonNull(th3);
                    k4.getClass();
                    K.b(th3);
                }
                break;
        }
        return null;
    }
}
