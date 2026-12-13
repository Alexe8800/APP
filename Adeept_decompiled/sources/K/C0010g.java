package K;

import android.os.Build;
import java.util.Iterator;

/* JADX INFO: renamed from: K.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0010g implements io.flutter.embedding.engine.renderer.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f216a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0010g(int i2, Object obj) {
        this.f216a = i2;
        this.b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        switch (this.f216a) {
            case 0:
                C0012i c0012i = (C0012i) this.b;
                AbstractActivityC0009f abstractActivityC0009f = c0012i.f218a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0009f.reportFullyDrawn();
                } else {
                    abstractActivityC0009f.getClass();
                }
                c0012i.f223g = true;
                c0012i.f224h = true;
                break;
            case 1:
                m mVar = (m) this.b;
                mVar.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.l lVar = mVar.f235c;
                if (lVar != null) {
                    lVar.f765a.removeIsDisplayingFlutterUiListener(this);
                }
                break;
            default:
                t tVar = (t) this.b;
                tVar.f249g = true;
                Iterator it = tVar.f248f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).a();
                }
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        switch (this.f216a) {
            case 0:
                C0012i c0012i = (C0012i) this.b;
                c0012i.f218a.getClass();
                c0012i.f223g = false;
                break;
            case 1:
                break;
            default:
                t tVar = (t) this.b;
                tVar.f249g = false;
                Iterator it = tVar.f248f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.m) it.next()).b();
                }
                break;
        }
    }

    private final void c() {
    }
}
