package D;

import B.i;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import f0.m;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p0.l;
import p008e0.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f117a;
    public final p024x.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f118c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f119d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f120e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f121f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, p024x.b bVar) {
        this.f117a = windowLayoutComponent;
        this.b = bVar;
    }

    @Override // C.a
    public final void a(i iVar) {
        ReentrantLock reentrantLock = this.f118c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f120e;
        try {
            Context context = (Context) linkedHashMap.get(iVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f119d;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(iVar);
            linkedHashMap.remove(iVar);
            if (fVar.f127d.isEmpty()) {
                linkedHashMap2.remove(context);
                p025y.d dVar = (p025y.d) this.f121f.remove(fVar);
                if (dVar != null) {
                    dVar.f1276a.invoke(dVar.b, dVar.f1277c);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // C.a
    public final void b(Context context, p019r.e eVar, i iVar) {
        g gVar;
        ReentrantLock reentrantLock = this.f118c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f119d;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f120e;
            if (fVar != null) {
                fVar.b(iVar);
                linkedHashMap2.put(iVar, context);
                gVar = g.f676a;
            } else {
                gVar = null;
            }
            if (gVar == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(iVar, context);
                fVar2.b(iVar);
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(m.b));
                } else {
                    this.f121f.put(fVar2, this.b.a(this.f117a, l.a(WindowLayoutInfo.class), (Activity) context, new b(fVar2)));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
