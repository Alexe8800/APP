package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FlutterJNI f748c;

    public j(long j2, FlutterJNI flutterJNI) {
        this.b = j2;
        this.f748c = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f748c;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.b);
        }
    }
}
