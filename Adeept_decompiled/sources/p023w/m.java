package p023w;

import E0.a;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p019r.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1206a;

    static {
        n fVar;
        try {
            fVar = new f((WebViewProviderFactoryBoundaryInterface) a.d(WebViewProviderFactoryBoundaryInterface.class, a.l()));
        } catch (ClassNotFoundException unused) {
            fVar = new f();
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e3) {
            e = e3;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new RuntimeException(e);
        }
        f1206a = fVar;
    }
}
