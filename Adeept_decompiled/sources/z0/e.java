package z0;

import C0.AbstractC0000a;
import C0.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x0.AbstractC0059t;
import x0.C0045e;
import x0.C0050j;
import x0.InterfaceC0044d;
import x0.W;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f1308a = new k(-1, null, null, 0);
    public static final int b = AbstractC0000a.j("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1309c = AbstractC0000a.j("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f1310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f1311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f1312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f1313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f1314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f1315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f1316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f1317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f1318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f1319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x f1320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final x f1321o;
    public static final x p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x f1322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f1323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x f1324s;

    static {
        int i2 = 0;
        f1310d = new x(i2, "BUFFERED");
        f1311e = new x(i2, "SHOULD_BUFFER");
        f1312f = new x(i2, "S_RESUMING_BY_RCV");
        f1313g = new x(i2, "RESUMING_BY_EB");
        f1314h = new x(i2, "POISONED");
        f1315i = new x(i2, "DONE_RCV");
        f1316j = new x(i2, "INTERRUPTED_SEND");
        f1317k = new x(i2, "INTERRUPTED_RCV");
        f1318l = new x(i2, "CHANNEL_CLOSED");
        f1319m = new x(i2, "SUSPEND");
        f1320n = new x(i2, "SUSPEND_NO_WAITER");
        f1321o = new x(i2, "FAILED");
        p = new x(i2, "NO_RECEIVE_RESULT");
        f1322q = new x(i2, "CLOSE_HANDLER_CLOSED");
        f1323r = new x(i2, "CLOSE_HANDLER_INVOKED");
        f1324s = new x(i2, "NO_CLOSE_CAUSE");
    }

    public static final boolean a(InterfaceC0044d interfaceC0044d, Object obj, o0.l lVar) {
        x xVar;
        C0045e c0045e = (C0045e) interfaceC0044d;
        c0045e.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0045e.f1239h;
            Object obj2 = atomicReferenceFieldUpdater.get(c0045e);
            boolean z2 = obj2 instanceof W;
            xVar = AbstractC0059t.f1258a;
            if (!z2) {
                boolean z3 = obj2 instanceof C0050j;
                xVar = null;
                break;
            }
            Object objW = C0045e.w(obj, c0045e.f1269d, lVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(c0045e, obj2, objW)) {
                    if (!c0045e.s()) {
                        c0045e.n();
                        break loop0;
                    }
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater.get(c0045e) == obj2);
        }
        if (xVar == null) {
            return false;
        }
        c0045e.o(c0045e.f1269d);
        return true;
    }
}
