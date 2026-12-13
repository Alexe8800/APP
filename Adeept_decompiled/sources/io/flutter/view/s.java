package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;
import p002b0.C0029n;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static s f1013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0029n f1014f;
    public final FlutterJNI b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1015a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f1016c = new r(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f1017d = new b(this);

    public s(FlutterJNI flutterJNI) {
        this.b = flutterJNI;
    }

    public static s a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f1013e == null) {
            f1013e = new s(flutterJNI);
        }
        if (f1014f == null) {
            s sVar = f1013e;
            Objects.requireNonNull(sVar);
            C0029n c0029n = new C0029n(sVar, displayManager, 1);
            f1014f = c0029n;
            displayManager.registerDisplayListener(c0029n, null);
        }
        if (f1013e.f1015a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f1013e.f1015a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f1013e;
    }
}
