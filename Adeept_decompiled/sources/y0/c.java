package y0;

import C0.p;
import android.os.Handler;
import android.os.Looper;
import g0.i;
import java.util.concurrent.CancellationException;
import p0.h;
import x0.AbstractC0056p;
import x0.AbstractC0064y;
import x0.C0057q;
import x0.InterfaceC0062w;
import x0.K;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0056p implements InterfaceC0062w {
    private volatile c _immediate;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f1291g;

    public c(Handler handler, String str, boolean z2) {
        this.f1288d = handler;
        this.f1289e = str;
        this.f1290f = z2;
        this._immediate = z2 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f1291g = cVar;
    }

    @Override // x0.AbstractC0056p
    public final void c(i iVar, Runnable runnable) {
        if (this.f1288d.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        K k2 = (K) iVar.h(C0057q.f1257c);
        if (k2 != null) {
            k2.a(cancellationException);
        }
        AbstractC0064y.b.c(iVar, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f1288d == this.f1288d;
    }

    @Override // x0.AbstractC0056p
    public final boolean g() {
        return (this.f1290f && h.a(Looper.myLooper(), this.f1288d.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1288d);
    }

    @Override // x0.AbstractC0056p
    public final String toString() {
        c cVar;
        String str;
        D0.d dVar = AbstractC0064y.f1270a;
        c cVar2 = p.f106a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f1291g;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f1289e;
        if (string == null) {
            string = this.f1288d.toString();
        }
        if (!this.f1290f) {
            return string;
        }
        return string + ".immediate";
    }

    public c(Handler handler) {
        this(handler, null, false);
    }
}
