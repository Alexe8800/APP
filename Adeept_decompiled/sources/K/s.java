package K;

/* JADX INFO: loaded from: classes.dex */
public final class s implements io.flutter.embedding.engine.renderer.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.l f242a;
    public final /* synthetic */ O.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f243c;

    public s(t tVar, io.flutter.embedding.engine.renderer.l lVar, O.b bVar) {
        this.f243c = tVar;
        this.f242a = lVar;
        this.b = bVar;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        C0014k c0014k;
        this.f242a.f765a.removeIsDisplayingFlutterUiListener(this);
        this.b.run();
        t tVar = this.f243c;
        if ((tVar.f246d instanceof C0014k) || (c0014k = tVar.f245c) == null) {
            return;
        }
        c0014k.d();
        C0014k c0014k2 = tVar.f245c;
        if (c0014k2 != null) {
            c0014k2.f228a.close();
            tVar.removeView(tVar.f245c);
            tVar.f245c = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
    }
}
