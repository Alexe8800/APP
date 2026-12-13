package p0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements u0.a, Serializable {
    public transient u0.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f1060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1063g;

    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f1059c = obj;
        this.f1060d = cls;
        this.f1061e = str;
        this.f1062f = str2;
        this.f1063g = z2;
    }

    public final d b() {
        Class cls = this.f1060d;
        if (!this.f1063g) {
            return l.a(cls);
        }
        l.f1071a.getClass();
        return new j(cls);
    }
}
