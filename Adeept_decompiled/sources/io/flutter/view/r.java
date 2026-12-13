package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1012a;
    public final /* synthetic */ s b;

    public r(s sVar, long j2) {
        this.b = sVar;
        this.f1012a = j2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        long jNanoTime = System.nanoTime() - j2;
        long j3 = jNanoTime < 0 ? 0L : jNanoTime;
        s sVar = this.b;
        sVar.b.onVsync(j3, sVar.f1015a, this.f1012a);
        sVar.f1016c = this;
    }
}
