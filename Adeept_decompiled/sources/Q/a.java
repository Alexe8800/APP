package Q;

import C0.x;
import T.q;
import U.c;
import U.f;
import U.j;
import android.content.Context;
import io.flutter.plugin.platform.m;
import java.lang.reflect.Array;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f368a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f370d;

    public a(g.a aVar) {
        this.f370d = aVar;
    }

    public static boolean c(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public Object a(int i2, int i3) {
        return ((g.a) this.f370d).f696c[(i2 << 1) + i3];
    }

    public void b(int i2) {
        ((g.a) this.f370d).h(i2);
    }

    public void d(Object obj, c cVar) {
        ((f) this.b).a((String) this.f368a, ((j) this.f369c).b(obj), cVar == null ? null : new U.a(0, this, cVar));
    }

    public void e(U.b bVar) {
        String str = (String) this.f368a;
        f fVar = (f) this.b;
        H.a aVar = (H.a) this.f370d;
        if (aVar != null) {
            fVar.b(str, bVar != null ? new A.a(12, this, bVar) : null, aVar);
        } else {
            fVar.g(str, bVar != null ? new A.a(12, this, bVar) : null);
        }
    }

    public Object[] f(Object[] objArr, int i2) {
        int i3 = ((g.a) this.f370d).f697d;
        if (objArr.length < i3) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        }
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = a(i4, i2);
        }
        if (objArr.length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public a(f fVar, String str, j jVar, H.a aVar) {
        this.b = fVar;
        this.f368a = str;
        this.f369c = jVar;
        this.f370d = aVar;
    }

    public a(Context context, f fVar, m mVar, x xVar) {
        this.f368a = context;
        this.b = fVar;
        this.f369c = mVar;
        this.f370d = xVar;
    }

    public a(String str, String[] strArr, String str2, q qVar) {
        this.f368a = str;
        this.b = strArr;
        this.f370d = str2;
        this.f369c = qVar;
    }
}
