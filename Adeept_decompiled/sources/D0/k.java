package D0;

import C0.AbstractC0000a;
import C0.y;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f154a;
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f160h;

    static {
        String property;
        int i2 = y.f116a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f154a = property;
        b = AbstractC0000a.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = y.f116a;
        if (i3 < 2) {
            i3 = 2;
        }
        f155c = AbstractC0000a.j("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
        f156d = AbstractC0000a.j("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f157e = TimeUnit.SECONDS.toNanos(AbstractC0000a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f158f = f.f149a;
        f159g = new i(0);
        f160h = new i(1);
    }
}
