package p010h;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f712c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f713a;

    static {
        if (g.f721d) {
            f712c = null;
            b = null;
        } else {
            f712c = new a(false, null);
            b = new a(true, null);
        }
    }

    public a(boolean z2, CancellationException cancellationException) {
        this.f713a = cancellationException;
    }
}
