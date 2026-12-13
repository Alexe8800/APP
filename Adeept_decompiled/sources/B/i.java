package B;

import K.t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p016n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(int i2, Object obj) {
        this.f48a = i2;
        this.b = obj;
    }

    @Override // p016n.a
    public final void accept(Object obj) {
        switch (this.f48a) {
            case 0:
                ((z0.p) ((z0.q) this.b)).j((l) obj);
                break;
            default:
                ((t) this.b).setWindowInfoListenerDisplayFeatures((l) obj);
                break;
        }
    }
}
