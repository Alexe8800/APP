package p019r;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f1162c;

    public /* synthetic */ i(Context context, int i2) {
        this.b = i2;
        this.f1162c = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new i(this.f1162c, 1));
                break;
            default:
                h.s(this.f1162c, new e(), h.f1153a, false);
                break;
        }
    }
}
