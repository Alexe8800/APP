package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f522a;
    public p009f.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A0.g f529i;

    public n(l lVar) {
        new AtomicReference();
        this.f522a = true;
        this.b = new p009f.a();
        g gVar = g.f515c;
        this.f523c = gVar;
        this.f528h = new ArrayList();
        this.f524d = new WeakReference(lVar);
        this.f529i = new A0.g(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.h
    public final void a(DefaultLifecycleObserver defaultLifecycleObserver) {
        l lVar;
        ArrayList arrayList = this.f528h;
        p0.h.e(defaultLifecycleObserver, "observer");
        c("addObserver");
        g gVar = this.f523c;
        g gVar2 = g.b;
        if (gVar != gVar2) {
            gVar2 = g.f515c;
        }
        m mVar = new m();
        int i2 = o.f530a;
        m mVar2 = null;
        mVar.b = defaultLifecycleObserver instanceof b ? new b(defaultLifecycleObserver, (b) defaultLifecycleObserver) : new b(defaultLifecycleObserver, null);
        mVar.f521a = gVar2;
        p009f.a aVar = this.b;
        p009f.c cVar = (p009f.c) aVar.f680f.get(defaultLifecycleObserver);
        if (cVar != null) {
            mVar2 = cVar.f683c;
        } else {
            HashMap map = aVar.f680f;
            p009f.c cVar2 = new p009f.c(defaultLifecycleObserver, mVar);
            aVar.f679e++;
            p009f.c cVar3 = aVar.f677c;
            if (cVar3 == null) {
                aVar.b = cVar2;
                aVar.f677c = cVar2;
            } else {
                cVar3.f684d = cVar2;
                cVar2.f685e = cVar3;
                aVar.f677c = cVar2;
            }
            map.put(defaultLifecycleObserver, cVar2);
        }
        if (mVar2 == null && (lVar = (l) this.f524d.get()) != null) {
            boolean z2 = this.f525e != 0 || this.f526f;
            g gVarB = b(defaultLifecycleObserver);
            this.f525e++;
            while (mVar.f521a.compareTo(gVarB) < 0 && this.b.f680f.containsKey(defaultLifecycleObserver)) {
                arrayList.add(mVar.f521a);
                d dVar = f.Companion;
                g gVar3 = mVar.f521a;
                dVar.getClass();
                f fVarA = d.a(gVar3);
                if (fVarA == null) {
                    throw new IllegalStateException("no event up from " + mVar.f521a);
                }
                mVar.a(lVar, fVarA);
                arrayList.remove(arrayList.size() - 1);
                gVarB = b(defaultLifecycleObserver);
            }
            if (!z2) {
                e();
            }
            this.f525e--;
        }
    }

    public final g b(DefaultLifecycleObserver defaultLifecycleObserver) {
        HashMap map = this.b.f680f;
        p009f.c cVar = map.containsKey(defaultLifecycleObserver) ? ((p009f.c) map.get(defaultLifecycleObserver)).f685e : null;
        g gVar = cVar != null ? cVar.f683c.f521a : null;
        ArrayList arrayList = this.f528h;
        g gVar2 = arrayList.isEmpty() ? null : (g) arrayList.get(arrayList.size() - 1);
        g gVar3 = this.f523c;
        p0.h.e(gVar3, "state1");
        if (gVar == null || gVar.compareTo(gVar3) >= 0) {
            gVar = gVar3;
        }
        return (gVar2 == null || gVar2.compareTo(gVar) >= 0) ? gVar : gVar2;
    }

    public final void c(String str) {
        p007e.a aVar;
        if (this.f522a) {
            if (p007e.a.b != null) {
                aVar = p007e.a.b;
            } else {
                synchronized (p007e.a.class) {
                    try {
                        if (p007e.a.b == null) {
                            p007e.a.b = new p007e.a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = p007e.a.b;
            }
            ((p007e.a) aVar.f670a).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void d(f fVar) {
        p0.h.e(fVar, "event");
        c("handleLifecycleEvent");
        g gVarA = fVar.a();
        g gVar = this.f523c;
        if (gVar == gVarA) {
            return;
        }
        g gVar2 = g.f515c;
        g gVar3 = g.b;
        if (gVar == gVar2 && gVarA == gVar3) {
            throw new IllegalStateException(("no event down from " + this.f523c + " in component " + this.f524d.get()).toString());
        }
        this.f523c = gVarA;
        if (this.f526f || this.f525e != 0) {
            this.f527g = true;
            return;
        }
        this.f526f = true;
        e();
        this.f526f = false;
        if (this.f523c == gVar3) {
            this.b = new p009f.a();
        }
    }

    public final void e() {
        f fVar;
        l lVar = (l) this.f524d.get();
        if (lVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p009f.a aVar = this.b;
            if (aVar.f679e != 0) {
                p009f.c cVar = aVar.b;
                p0.h.b(cVar);
                g gVar = cVar.f683c.f521a;
                p009f.c cVar2 = this.b.f677c;
                p0.h.b(cVar2);
                g gVar2 = cVar2.f683c.f521a;
                if (gVar == gVar2 && this.f523c == gVar2) {
                    break;
                }
                this.f527g = false;
                g gVar3 = this.f523c;
                p009f.c cVar3 = this.b.b;
                p0.h.b(cVar3);
                if (gVar3.compareTo(cVar3.f683c.f521a) < 0) {
                    p009f.a aVar2 = this.b;
                    p009f.b bVar = new p009f.b(aVar2.f677c, aVar2.b, 1);
                    aVar2.f678d.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f527g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        p0.h.d(entry, "next()");
                        k kVar = (k) entry.getKey();
                        m mVar = (m) entry.getValue();
                        while (mVar.f521a.compareTo(this.f523c) > 0 && !this.f527g && this.b.f680f.containsKey(kVar)) {
                            d dVar = f.Companion;
                            g gVar4 = mVar.f521a;
                            dVar.getClass();
                            p0.h.e(gVar4, "state");
                            int iOrdinal = gVar4.ordinal();
                            if (iOrdinal == 2) {
                                fVar = f.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                fVar = iOrdinal != 4 ? null : f.ON_PAUSE;
                            } else {
                                fVar = f.ON_STOP;
                            }
                            if (fVar == null) {
                                throw new IllegalStateException("no event down from " + mVar.f521a);
                            }
                            this.f528h.add(fVar.a());
                            mVar.a(lVar, fVar);
                            ArrayList arrayList = this.f528h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p009f.c cVar4 = this.b.f677c;
                if (!this.f527g && cVar4 != null && this.f523c.compareTo(cVar4.f683c.f521a) > 0) {
                    p009f.a aVar3 = this.b;
                    aVar3.getClass();
                    p009f.d dVar2 = new p009f.d(aVar3);
                    aVar3.f678d.put(dVar2, Boolean.FALSE);
                    while (dVar2.hasNext() && !this.f527g) {
                        Map.Entry entry2 = (Map.Entry) dVar2.next();
                        k kVar2 = (k) entry2.getKey();
                        m mVar2 = (m) entry2.getValue();
                        while (mVar2.f521a.compareTo(this.f523c) < 0 && !this.f527g && this.b.f680f.containsKey(kVar2)) {
                            this.f528h.add(mVar2.f521a);
                            d dVar3 = f.Companion;
                            g gVar5 = mVar2.f521a;
                            dVar3.getClass();
                            f fVarA = d.a(gVar5);
                            if (fVarA == null) {
                                throw new IllegalStateException("no event up from " + mVar2.f521a);
                            }
                            mVar2.a(lVar, fVarA);
                            ArrayList arrayList2 = this.f528h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f527g = false;
        this.f529i.d(this.f523c);
    }
}
