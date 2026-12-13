package D;

import B.i;
import B.l;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p016n.a, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f125a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f126c;
    public final ReentrantLock b = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f127d = new LinkedHashSet();

    public f(Context context) {
        this.f125a = context;
    }

    @Override // p016n.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        h.e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.f126c = e.c(this.f125a, windowLayoutInfo);
            Iterator it = this.f127d.iterator();
            while (it.hasNext()) {
                ((p016n.a) it.next()).accept(this.f126c);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void b(i iVar) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            l lVar = this.f126c;
            if (lVar != null) {
                iVar.accept(lVar);
            }
            this.f127d.add(iVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c() {
        return this.f127d.isEmpty();
    }

    public final void d(i iVar) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.f127d.remove(iVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
