package i0;

import g0.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g0.d {
    public static final a b = new a();

    @Override // g0.d
    public final void c(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // g0.d
    public final i i() {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
