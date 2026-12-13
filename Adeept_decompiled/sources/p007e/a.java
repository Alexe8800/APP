package p007e;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class a extends E0.a {
    public static volatile a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f670a;

    public a(int i2) {
        switch (i2) {
            case 1:
                this.f670a = new Object();
                Executors.newFixedThreadPool(4, new b());
                break;
            default:
                this.f670a = new a(1);
                break;
        }
    }
}
