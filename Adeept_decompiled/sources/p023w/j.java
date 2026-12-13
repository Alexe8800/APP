package p023w;

import E0.a;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {
    @Override // p023w.c
    public final boolean b() {
        if (!super.b() || !a.o("MULTI_PROCESS")) {
            return false;
        }
        int i2 = p022v.a.f1192a;
        if (k.f1204d.b()) {
            return m.f1206a.getStatics().isMultiProcessEnabled();
        }
        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }
}
