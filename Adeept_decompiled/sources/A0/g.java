package A0;

import C0.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.C0045e;

/* JADX INFO: loaded from: classes.dex */
public final class g extends B0.a implements c, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f26f = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27e;

    public g(Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d6 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e3, B:58:0x00e6, B:68:0x0107, B:71:0x011a, B:72:0x0132, B:78:0x0146, B:75:0x013d, B:77:0x0143, B:60:0x00ec, B:64:0x00f3, B:21:0x0055, B:24:0x0060, B:49:0x00be), top: B:89:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e3, B:58:0x00e6, B:68:0x0107, B:71:0x011a, B:72:0x0132, B:78:0x0146, B:75:0x013d, B:77:0x0143, B:60:0x00ec, B:64:0x00f3, B:21:0x0055, B:24:0x0060, B:49:0x00be), top: B:89:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0119 -> B:50:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // A0.c
    public final java.lang.Object a(A0.d r17, g0.d r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.g.a(A0.d, g0.d):java.lang.Object");
    }

    @Override // A0.d
    public final Object b(Object obj, i0.b bVar) {
        d(obj);
        return p008e0.g.f676a;
    }

    public final void d(Object obj) {
        int i2;
        B0.b[] bVarArr;
        x xVar;
        if (obj == null) {
            obj = B0.e.f68a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f26f;
            if (p0.h.a(atomicReferenceFieldUpdater.get(this), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, obj);
            int i3 = this.f27e;
            if ((i3 & 1) != 0) {
                this.f27e = i3 + 2;
                return;
            }
            int i4 = i3 + 1;
            this.f27e = i4;
            B0.b[] bVarArr2 = this.b;
            while (true) {
                i[] iVarArr = (i[]) bVarArr2;
                if (iVarArr != null) {
                    for (i iVar : iVarArr) {
                        if (iVar != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i.f29a;
                                Object obj2 = atomicReferenceFieldUpdater2.get(iVar);
                                if (obj2 == null || obj2 == (xVar = h.b)) {
                                    break;
                                }
                                x xVar2 = h.f28a;
                                if (obj2 != xVar2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, xVar2)) {
                                            ((C0045e) obj2).c(p008e0.g.f676a);
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(iVar) == obj2);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, xVar)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(iVar) == obj2);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.f27e;
                    if (i2 == i4) {
                        this.f27e = i4 + 1;
                        return;
                    }
                    bVarArr = this.b;
                }
                bVarArr2 = bVarArr;
                i4 = i2;
            }
        }
    }
}
