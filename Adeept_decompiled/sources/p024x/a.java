package p024x;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import p0.h;
import p0.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements o0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i2, Object obj) {
        super(0);
        this.f1207c = i2;
        this.f1208d = obj;
    }

    @Override // o0.a
    public final Object a() throws NoSuchMethodException, ClassNotFoundException {
        switch (this.f1207c) {
            case 0:
                b bVar = (b) this.f1208d;
                Class<?> clsLoadClass = bVar.f1209a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                h.d(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = bVar.f1209a.loadClass("androidx.window.extensions.WindowExtensions");
                h.d(clsLoadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                h.d(declaredMethod, "getWindowExtensionsMethod");
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            default:
                p025y.i iVar = (p025y.i) this.f1208d;
                return BigInteger.valueOf(iVar.b).shiftLeft(32).or(BigInteger.valueOf(iVar.f1284c)).shiftLeft(32).or(BigInteger.valueOf(iVar.f1285d));
        }
    }
}
