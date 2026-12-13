package D0;

import C0.AbstractC0000a;
import C0.y;
import java.util.concurrent.Executor;
import x0.AbstractC0056p;
import x0.E;

/* JADX INFO: loaded from: classes.dex */
public final class c extends E implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f146d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AbstractC0056p f147e;

    static {
        l lVar = l.f161d;
        int i2 = y.f116a;
        if (64 >= i2) {
            i2 = 64;
        }
        int iJ = AbstractC0000a.j("kotlinx.coroutines.io.parallelism", i2, 0, 0, 12);
        lVar.getClass();
        if (iJ < 1) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iJ).toString());
        }
        AbstractC0056p jVar = lVar;
        if (iJ < k.f156d) {
            if (iJ < 1) {
                throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iJ).toString());
            }
            jVar = new C0.j(lVar, iJ);
        }
        f147e = jVar;
    }

    @Override // x0.AbstractC0056p
    public final void c(g0.i iVar, Runnable runnable) {
        f147e.c(iVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(g0.j.b, runnable);
    }

    @Override // x0.AbstractC0056p
    public final String toString() {
        return "Dispatchers.IO";
    }
}
