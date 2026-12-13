package P;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.i;
import p002b0.G;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f359a = 0;
    public final /* synthetic */ View.OnFocusChangeListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f360c;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.b = onFocusChangeListener;
        this.f360c = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f359a) {
            case 0:
                b bVar = (b) this.f360c;
                this.b.onFocusChange(bVar, p000a.a.x(bVar, new G(6)));
                break;
            default:
                G g2 = new G(6);
                i iVar = (i) this.f360c;
                this.b.onFocusChange(iVar, p000a.a.x(iVar, g2));
                break;
        }
    }

    public a(i iVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f360c = iVar;
        this.b = onFocusChangeListener;
    }
}
