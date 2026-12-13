package C0;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.AbstractC0056p;
import x0.AbstractC0059t;
import x0.C0051k;
import x0.C0052l;
import x0.C0057q;
import x0.K;
import x0.T;
import x0.Z;
import x0.a0;

/* JADX INFO: renamed from: C0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0000a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f76c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f77d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f75a = new x(0, "NO_DECISION");
    public static final x b = new x(0, "CLOSED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f78e = new x(0, "CONDITION_FALSE");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f79f = new x(0, "NO_THREAD_ELEMENTS");

    static {
        int i2 = 0;
        f76c = new x(i2, "UNDEFINED");
        f77d = new x(i2, "REUSABLE_CLAIMED");
    }

    public static final D a(o0.l lVar, Object obj, D d2) throws IllegalAccessException, InvocationTargetException {
        try {
            lVar.h(obj);
        } catch (Throwable th) {
            if (d2 == null || d2.getCause() == th) {
                return new D("Exception in undelivered element handler for " + obj, th);
            }
            p000a.a.c(d2, th);
        }
        return d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [z0.d] */
    /* JADX WARN: Type inference failed for: r7v0, types: [z0.k] */
    /* JADX WARN: Type inference failed for: r7v1, types: [C0.d, C0.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object b(long j2, z0.k kVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? r1 = z0.d.f1307j;
        while (true) {
            long j3 = kVar.f113c;
            if (j3 >= j2 && !kVar.c()) {
                return kVar;
            }
            Object obj = AbstractC0003d.f82a.get(kVar);
            x xVar = b;
            if (obj == xVar) {
                return xVar;
            }
            v vVar = (v) ((AbstractC0003d) obj);
            if (vVar != null) {
                kVar = vVar;
            } else {
                v vVar2 = (v) r1.d(Long.valueOf(j3 + 1), kVar);
                do {
                    atomicReferenceFieldUpdater = AbstractC0003d.f82a;
                    if (atomicReferenceFieldUpdater.compareAndSet(kVar, null, vVar2)) {
                        if (kVar.c()) {
                            kVar.d();
                        }
                        kVar = vVar2;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(kVar) == null);
            }
        }
    }

    public static final v c(Object obj) {
        if (obj == b) {
            throw new IllegalStateException("Does not contain segment");
        }
        p0.h.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (v) obj;
    }

    public static final void d(g0.i iVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = f.f83a.iterator();
        while (it.hasNext()) {
            try {
                ((y0.b) it.next()).c(iVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p000a.a.c(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            p000a.a.c(th, new g(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == b;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(g0.i iVar, Object obj) {
        if (obj == f79f) {
            return;
        }
        if (!(obj instanceof C)) {
            p0.h.c(iVar.e(null, A.f70e), "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            throw new ClassCastException();
        }
        C c2 = (C) obj;
        Z[] zArr = c2.b;
        int length = zArr.length - 1;
        if (length < 0) {
            return;
        }
        Z z2 = zArr[length];
        p0.h.b(null);
        Object obj2 = c2.f74a[length];
        throw null;
    }

    public static final void h(g0.d dVar, Object obj, o0.l lVar) {
        Object c0051k;
        if (!(dVar instanceof h)) {
            dVar.c(obj);
            return;
        }
        h hVar = (h) dVar;
        Throwable thA = p008e0.d.a(obj);
        if (thA == null) {
            c0051k = lVar != null ? new C0052l(obj, lVar) : obj;
        } else {
            c0051k = new C0051k(thA, false);
        }
        AbstractC0056p abstractC0056p = hVar.f85e;
        i0.b bVar = hVar.f86f;
        bVar.i();
        boolean zG = abstractC0056p.g();
        g0.i iVar = bVar.f729c;
        if (zG) {
            hVar.f87g = c0051k;
            hVar.f1269d = 1;
            p0.h.b(iVar);
            hVar.f85e.c(iVar, hVar);
            return;
        }
        x0.D dA = a0.a();
        if (dA.f1213d >= 4294967296L) {
            hVar.f87g = c0051k;
            hVar.f1269d = 1;
            f0.c cVar = dA.f1215f;
            if (cVar == null) {
                cVar = new f0.c();
                dA.f1215f = cVar;
            }
            cVar.addLast(hVar);
            return;
        }
        dA.k(true);
        try {
            p0.h.b(iVar);
            K k2 = (K) iVar.h(C0057q.f1257c);
            if (k2 == null || k2.b()) {
                Object obj2 = hVar.f88h;
                p0.h.b(iVar);
                Object objL = l(iVar, obj2);
                if (objL != f79f) {
                    AbstractC0059t.i(bVar, iVar);
                }
                try {
                    bVar.c(obj);
                    g(iVar, objL);
                } catch (Throwable th) {
                    g(iVar, objL);
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionV = ((T) k2).v();
                hVar.b(c0051k, cancellationExceptionV);
                hVar.c(E0.a.j(cancellationExceptionV));
            }
            while (dA.l()) {
            }
        } catch (Throwable th2) {
            try {
                hVar.h(th2, null);
            } finally {
                dA.i();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a A[LOOP:0: B:26:0x005a->B:41:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x002a A[SYNTHETIC] */
    public static final long i(String str, long j2, long j3, long j4) {
        String property;
        boolean z2;
        long j5;
        long j6;
        String str2;
        Long lValueOf;
        int iDigit;
        long j7;
        long j8;
        int i2 = y.f116a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        if (10 > new t0.c(2, 36, 1).f1177c) {
            throw new IllegalArgumentException("radix 10 was not in valid range " + new t0.c(2, 36, 1));
        }
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
        } else {
            int i3 = 0;
            char cCharAt = property.charAt(0);
            long j9 = -9223372036854775807L;
            if (cCharAt >= '0') {
                z2 = false;
                j5 = 0;
                j6 = -256204778801521550L;
                while (true) {
                    if (i3 >= length) {
                        str2 = property;
                        if (!z2) {
                            j5 = -j5;
                        }
                        lValueOf = Long.valueOf(j5);
                    } else {
                        iDigit = Character.digit((int) property.charAt(i3), 10);
                        if (iDigit >= 0) {
                            if (j5 >= j6) {
                                if (j6 == -256204778801521550L) {
                                    str2 = property;
                                    j6 = j9 / ((long) 10);
                                    if (j5 < j6) {
                                    }
                                }
                                lValueOf = null;
                            } else {
                                str2 = property;
                            }
                            j7 = j5 * ((long) 10);
                            j8 = iDigit;
                            if (j7 >= j9 + j8) {
                                lValueOf = null;
                            } else {
                                j5 = j7 - j8;
                                i3++;
                                length = length;
                                property = str2;
                            }
                        }
                    }
                }
            } else if (length != 1) {
                if (cCharAt == '-') {
                    j9 = Long.MIN_VALUE;
                    i3 = 1;
                    z2 = true;
                    j5 = 0;
                    j6 = -256204778801521550L;
                    while (true) {
                        if (i3 >= length) {
                            str2 = property;
                            if (!z2) {
                                j5 = -j5;
                            }
                            lValueOf = Long.valueOf(j5);
                        } else {
                            iDigit = Character.digit((int) property.charAt(i3), 10);
                            if (iDigit >= 0) {
                                if (j5 >= j6) {
                                    if (j6 == -256204778801521550L) {
                                        str2 = property;
                                        j6 = j9 / ((long) 10);
                                        if (j5 < j6) {
                                        }
                                    }
                                    lValueOf = null;
                                } else {
                                    str2 = property;
                                }
                                j7 = j5 * ((long) 10);
                                j8 = iDigit;
                                if (j7 >= j9 + j8) {
                                    lValueOf = null;
                                } else {
                                    j5 = j7 - j8;
                                    i3++;
                                    length = length;
                                    property = str2;
                                }
                            }
                        }
                    }
                } else {
                    if (cCharAt == '+') {
                        i3 = 1;
                        z2 = false;
                        j5 = 0;
                        j6 = -256204778801521550L;
                        while (true) {
                            if (i3 >= length) {
                                str2 = property;
                                if (!z2) {
                                    j5 = -j5;
                                }
                                lValueOf = Long.valueOf(j5);
                            } else {
                                iDigit = Character.digit((int) property.charAt(i3), 10);
                                if (iDigit >= 0) {
                                    if (j5 >= j6) {
                                        str2 = property;
                                    } else if (j6 == -256204778801521550L) {
                                        str2 = property;
                                        j6 = j9 / ((long) 10);
                                        if (j5 < j6) {
                                        }
                                    }
                                    j7 = j5 * ((long) 10);
                                    j8 = iDigit;
                                    if (j7 >= j9 + j8) {
                                        j5 = j7 - j8;
                                        i3++;
                                        length = length;
                                        property = str2;
                                    }
                                }
                            }
                        }
                    }
                    lValueOf = null;
                }
            }
            str2 = property;
            lValueOf = null;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int j(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) i(str, i2, i3, i4);
    }

    public static final Object k(g0.i iVar) {
        Object objE = iVar.e(0, A.f69d);
        p0.h.b(objE);
        return objE;
    }

    public static final Object l(g0.i iVar, Object obj) {
        if (obj == null) {
            obj = k(iVar);
        }
        if (obj == 0) {
            return f79f;
        }
        if (obj instanceof Integer) {
            return iVar.e(new C(((Number) obj).intValue(), iVar), A.f71f);
        }
        z.e(obj);
        throw null;
    }
}
