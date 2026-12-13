package io.flutter.embedding.engine.renderer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.view.o f737c;

    public /* synthetic */ d(io.flutter.view.o oVar, int i2) {
        this.b = i2;
        this.f737c = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f737c).lambda$dequeueImage$0();
                break;
            default:
                ((i) this.f737c).getClass();
                break;
        }
    }
}
