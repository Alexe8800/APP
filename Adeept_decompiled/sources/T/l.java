package T;

import C0.x;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f412a;
    public byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E.h f413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f416f;

    public l(M.b bVar, boolean z2) {
        E.h hVar = new E.h(bVar, "flutter/restoration", U.p.f444a);
        this.f415e = false;
        this.f416f = false;
        x xVar = new x(17, this);
        this.f413c = hVar;
        this.f412a = z2;
        hVar.k(xVar);
    }

    public static HashMap a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}
