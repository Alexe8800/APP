package T;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f417c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f418a;
    public final DisplayMetrics b;

    public m(DisplayMetrics displayMetrics) {
        int i2 = f417c;
        f417c = i2 + 1;
        this.f418a = i2;
        this.b = displayMetrics;
    }
}
