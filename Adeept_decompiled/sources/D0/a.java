package D0;

import C0.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f128j = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0.k f129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f135i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public a(b bVar, int i2) {
        this.f135i = bVar;
        setDaemon(true);
        this.b = new m();
        this.f129c = new p0.k();
        this.f130d = 4;
        this.nextParkedWorker = b.f139l;
        r0.e.b.getClass();
        this.f133g = r0.e.f1172c.a().nextInt();
        f(i2);
    }

    public final h a(boolean z2) {
        h hVarE;
        h hVarE2;
        b bVar;
        long j2;
        int i2 = this.f130d;
        h hVar = null;
        m mVar = this.b;
        b bVar2 = this.f135i;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f137j;
            do {
                bVar = this.f135i;
                j2 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null || hVar2.f151c.f152a != 1) {
                            int i3 = m.f163d.get(mVar);
                            int i4 = m.f162c.get(mVar);
                            while (i3 != i4 && m.f164e.get(mVar) != 0) {
                                i4--;
                                h hVarC = mVar.c(i4, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar2.f144g.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f137j.compareAndSet(bVar, j2, j2 - 4398046511104L));
            this.f130d = 1;
        }
        if (z2) {
            boolean z3 = d(bVar2.b * 2) == 0;
            if (z3 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            mVar.getClass();
            h hVarB = (h) m.b.getAndSet(mVar, null);
            if (hVarB == null) {
                hVarB = mVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z3 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f133g;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f133g = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f135i;
        if (iD == 0) {
            h hVar = (h) bVar.f143f.d();
            return hVar != null ? hVar : (h) bVar.f144g.d();
        }
        h hVar2 = (h) bVar.f144g.d();
        return hVar2 != null ? hVar2 : (h) bVar.f143f.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f135i.f142e);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i2) {
        int i3 = this.f130d;
        boolean z2 = i3 == 1;
        if (z2) {
            b.f137j.addAndGet(this.f135i, 4398046511104L);
        }
        if (i3 != i2) {
            this.f130d = i2;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final h i(int i2) {
        int i3;
        h hVarC;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f137j;
        b bVar = this.f135i;
        int i4 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i4 < 2) {
            return null;
        }
        int iD = d(i4);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i4) {
            int i6 = iD + 1;
            if (i6 > i4) {
                i6 = 1;
            }
            a aVar = (a) bVar.f145h.b(i6);
            if (aVar == null || aVar == this) {
                i3 = i6;
            } else {
                m mVar = aVar.b;
                if (i2 != 3) {
                    mVar.getClass();
                    int i7 = m.f163d.get(mVar);
                    int i8 = m.f162c.get(mVar);
                    boolean z2 = i2 == 1;
                    while (true) {
                        if (i7 != i8 && (!z2 || m.f164e.get(mVar) != 0)) {
                            int i9 = i7 + 1;
                            hVarC = mVar.c(i7, z2);
                            if (hVarC != null) {
                                break;
                            }
                            i7 = i9;
                        } else {
                            hVarC = hVar;
                            break;
                        }
                    }
                } else {
                    hVarC = mVar.b();
                }
                p0.k kVar = this.f129c;
                if (hVarC != null) {
                    kVar.b = hVarC;
                    i3 = i6;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 != null) {
                            if (((hVar2.f151c.f152a == 1 ? 1 : 2) & i2) != 0) {
                                k.f158f.getClass();
                                i3 = i6;
                                long jNanoTime = System.nanoTime() - hVar2.b;
                                long j3 = k.b;
                                if (jNanoTime < j3) {
                                    j2 = j3 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                while (true) {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                        kVar.b = hVar2;
                                    } else if (atomicReferenceFieldUpdater.get(mVar) != hVar2) {
                                        i6 = i3;
                                        hVar = null;
                                    }
                                }
                            }
                        }
                        i3 = i6;
                        j2 = -2;
                        break;
                    }
                    if (j2 == -1) {
                        h hVar3 = (h) kVar.b;
                        kVar.b = hVar;
                        return hVar3;
                    }
                    if (j2 > 0) {
                        jMin = Math.min(jMin, j2);
                    }
                }
                j2 = -1;
                if (j2 == -1) {
                    h hVar4 = (h) kVar.b;
                    kVar.b = hVar;
                    return hVar4;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
            i5++;
            iD = i3;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f132f = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        int i2;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                b bVar = this.f135i;
                bVar.getClass();
                int i3 = 5;
                if (b.f138k.get(bVar) != 0 || this.f130d == 5) {
                    break loop0;
                }
                h hVarA = a(this.f134h);
                int i4 = 3;
                if (hVarA == null) {
                    this.f134h = false;
                    if (this.f132f == 0) {
                        Object obj = this.nextParkedWorker;
                        x xVar = b.f139l;
                        if (obj != xVar) {
                            f128j.set(this, -1);
                            while (this.nextParkedWorker != b.f139l) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f128j;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                b bVar2 = this.f135i;
                                bVar2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f138k;
                                if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f130d == i3) {
                                    break;
                                }
                                h(i4);
                                Thread.interrupted();
                                if (this.f131e == 0) {
                                    this.f131e = System.nanoTime() + this.f135i.f141d;
                                }
                                LockSupport.parkNanos(this.f135i.f141d);
                                if (System.nanoTime() - this.f131e >= 0) {
                                    this.f131e = 0L;
                                    b bVar3 = this.f135i;
                                    synchronized (bVar3.f145h) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f137j;
                                                if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.b) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i5 = this.indexInArray;
                                                        f(0);
                                                        bVar3.c(this, i5, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                        if (andDecrement != i5) {
                                                            Object objB = bVar3.f145h.b(andDecrement);
                                                            p0.h.b(objB);
                                                            a aVar = (a) objB;
                                                            bVar3.f145h.c(i5, aVar);
                                                            aVar.f(i5);
                                                            bVar3.c(aVar, andDecrement, i5);
                                                        }
                                                        bVar3.f145h.c(andDecrement, null);
                                                        this.f130d = 5;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i3 = 5;
                                i4 = 3;
                            }
                        } else {
                            b bVar4 = this.f135i;
                            bVar4.getClass();
                            if (this.nextParkedWorker == xVar) {
                                do {
                                    atomicLongFieldUpdater = b.f136i;
                                    j2 = atomicLongFieldUpdater.get(bVar4);
                                    i2 = this.indexInArray;
                                    this.nextParkedWorker = bVar4.f145h.b((int) (j2 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2)));
                            }
                        }
                    } else {
                        if (z2) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f132f);
                            this.f132f = 0L;
                            break;
                        }
                        z2 = true;
                    }
                } else {
                    this.f132f = 0L;
                    int i6 = hVarA.f151c.f152a;
                    this.f131e = 0L;
                    if (this.f130d == 3) {
                        this.f130d = 2;
                    }
                    b bVar5 = this.f135i;
                    if (i6 != 0 && h(2) && !bVar5.e() && !bVar5.d(b.f137j.get(bVar5))) {
                        bVar5.e();
                    }
                    bVar5.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i6 != 0) {
                        b.f137j.addAndGet(bVar5, -2097152L);
                        if (this.f130d == 5) {
                            break;
                        }
                        this.f130d = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
