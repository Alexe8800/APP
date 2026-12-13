package i0;

import C0.AbstractC0000a;
import g0.g;
import g0.i;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p0.h;
import x0.C0045e;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g0.d, c, Serializable {
    public final g0.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient g0.d f730d;

    public b(g0.d dVar) {
        i iVarI = dVar != null ? dVar.i() : null;
        this.b = dVar;
        this.f729c = iVarI;
    }

    public g0.d b(Object obj, g0.d dVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // g0.d
    public final void c(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g0.d dVar = this;
        while (true) {
            b bVar = (b) dVar;
            g0.d dVar2 = bVar.b;
            h.b(dVar2);
            try {
                obj = bVar.e(obj);
                if (obj == h0.a.b) {
                    return;
                }
            } catch (Throwable th) {
                obj = E0.a.j(th);
            }
            g0.d dVar3 = bVar.f730d;
            if (dVar3 != null && dVar3 != bVar) {
                i iVar = bVar.f729c;
                h.b(iVar);
                g gVarH = iVar.h(g0.e.b);
                h.b(gVarH);
                C0.h hVar = (C0.h) dVar3;
                do {
                    atomicReferenceFieldUpdater = C0.h.f84i;
                } while (atomicReferenceFieldUpdater.get(hVar) == AbstractC0000a.f77d);
                Object obj2 = atomicReferenceFieldUpdater.get(hVar);
                C0045e c0045e = obj2 instanceof C0045e ? (C0045e) obj2 : null;
                if (c0045e != null) {
                    c0045e.n();
                }
            }
            bVar.f730d = a.b;
            if (!(dVar2 instanceof b)) {
                dVar2.c(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public abstract Object e(Object obj);

    @Override // i0.c
    public final c g() {
        g0.d dVar = this.b;
        if (dVar instanceof c) {
            return (c) dVar;
        }
        return null;
    }

    @Override // g0.d
    public final i i() {
        i iVar = this.f729c;
        h.b(iVar);
        return iVar;
    }

    public String toString() {
        int iIntValue;
        String strC;
        StringBuilder sb = new StringBuilder("Continuation at ");
        d dVar = (d) getClass().getAnnotation(d.class);
        Object name = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        if (dVar != null) {
            int iV = dVar.v();
            if (iV > 1) {
                throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
            }
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                iIntValue = (num != null ? num.intValue() : 0) - 1;
            } catch (Exception unused) {
                iIntValue = -1;
            }
            int i2 = iIntValue >= 0 ? dVar.l()[iIntValue] : -1;
            E.h hVar = e.b;
            E.h hVar2 = e.f731a;
            if (hVar == null) {
                try {
                    E.h hVar3 = new E.h(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    e.b = hVar3;
                    hVar = hVar3;
                } catch (Exception unused2) {
                    e.b = hVar2;
                    hVar = hVar2;
                }
            }
            if (hVar != hVar2) {
                Method method = (Method) hVar.f172a;
                Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
                if (objInvoke != null) {
                    Method method2 = (Method) hVar.b;
                    Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                    if (objInvoke2 != null) {
                        Method method3 = (Method) hVar.f173c;
                        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                        if (objInvoke3 instanceof String) {
                            str = (String) objInvoke3;
                        }
                    }
                }
            }
            if (str == null) {
                strC = dVar.c();
            } else {
                strC = str + '/' + dVar.c();
            }
            name = new StackTraceElement(strC, dVar.m(), dVar.f(), i2);
        }
        if (name == null) {
            name = getClass().getName();
        }
        sb.append(name);
        return sb.toString();
    }
}
