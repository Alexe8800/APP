package g0;

import o0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {
    public final h b;

    public a(h hVar) {
        this.b = hVar;
    }

    @Override // g0.i
    public final i d(i iVar) {
        return p000a.a.p(this, iVar);
    }

    @Override // g0.i
    public final Object e(Object obj, p pVar) {
        return pVar.d(obj, this);
    }

    @Override // g0.i
    public i f(h hVar) {
        return p000a.a.o(this, hVar);
    }

    @Override // g0.g
    public final h getKey() {
        return this.b;
    }

    @Override // g0.i
    public g h(h hVar) {
        return p000a.a.f(this, hVar);
    }
}
