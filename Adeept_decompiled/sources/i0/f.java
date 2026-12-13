package i0;

import p0.h;
import p0.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements p0.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f732e;

    public f(g0.d dVar) {
        super(dVar);
        this.f732e = 2;
    }

    @Override // p0.f
    public final int f() {
        return this.f732e;
    }

    @Override // i0.b
    public final String toString() {
        if (this.b != null) {
            return super.toString();
        }
        l.f1071a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        h.d(string, "renderLambdaToString(...)");
        return string;
    }
}
