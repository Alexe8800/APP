package A0;

import z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i0.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f4e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f6g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, i0.b bVar2) {
        super(bVar2);
        this.f6g = bVar;
    }

    @Override // i0.b
    public final Object e(Object obj) {
        this.f5f = obj;
        this.f7h |= Integer.MIN_VALUE;
        return this.f6g.b(null, this);
    }
}
