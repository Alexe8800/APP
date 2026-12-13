package U;

import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f437a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f438c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f437a = i2;
        this.f438c = obj;
        this.b = obj2;
    }

    @Override // U.e
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f437a) {
            case 0:
                Q.a aVar = (Q.a) this.f438c;
                try {
                    ((c) this.b).b(((j) aVar.f369c).a(byteBuffer));
                } catch (RuntimeException e2) {
                    Log.e("BasicMessageChannel#" + ((String) aVar.f368a), "Failed to handle message reply", e2);
                    return;
                }
                break;
            default:
                E.h hVar = (E.h) this.f438c;
                T.k kVar = (T.k) this.b;
                try {
                    if (byteBuffer == null) {
                        kVar.getClass();
                    } else {
                        try {
                            kVar.c(((l) hVar.f173c).f(byteBuffer));
                        } catch (g e3) {
                            kVar.a(e3.b, e3.getMessage(), e3.f439c);
                        }
                    }
                } catch (RuntimeException e4) {
                    Log.e("MethodChannel#" + ((String) hVar.b), "Failed to handle method call result", e4);
                    return;
                }
                break;
        }
    }
}
