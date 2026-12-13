package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f519g;

    static {
        g gVar = new g("DESTROYED", 0);
        b = gVar;
        g gVar2 = new g("INITIALIZED", 1);
        f515c = gVar2;
        g gVar3 = new g("CREATED", 2);
        f516d = gVar3;
        g gVar4 = new g("STARTED", 3);
        f517e = gVar4;
        g gVar5 = new g("RESUMED", 4);
        f518f = gVar5;
        f519g = new g[]{gVar, gVar2, gVar3, gVar4, gVar5};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f519g.clone();
    }
}
