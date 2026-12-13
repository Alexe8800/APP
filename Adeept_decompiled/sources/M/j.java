package M;

import C0.x;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class j implements U.f, k {
    public final FlutterJNI b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakHashMap f344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f345k;

    public j(FlutterJNI flutterJNI) {
        x xVar = new x(7);
        xVar.f115c = (ExecutorService) E.h.f().f173c;
        this.f337c = new HashMap();
        this.f338d = new HashMap();
        this.f339e = new Object();
        this.f340f = new AtomicBoolean(false);
        this.f341g = new HashMap();
        this.f342h = 1;
        this.f343i = new l();
        this.f344j = new WeakHashMap();
        this.b = flutterJNI;
        this.f345k = xVar;
    }

    @Override // U.f
    public final void a(String str, ByteBuffer byteBuffer, U.e eVar) {
        p004c0.a.b("DartMessenger#send on " + str);
        try {
            int i2 = this.f342h;
            this.f342h = i2 + 1;
            if (eVar != null) {
                this.f341g.put(Integer.valueOf(i2), eVar);
            }
            FlutterJNI flutterJNI = this.b;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i2);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i2);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // U.f
    public final void b(String str, U.d dVar, H.a aVar) {
        e eVar;
        if (dVar == null) {
            synchronized (this.f339e) {
                this.f337c.remove(str);
            }
            return;
        }
        if (aVar != null) {
            eVar = (e) this.f344j.get(aVar);
            if (eVar == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            eVar = null;
        }
        synchronized (this.f339e) {
            try {
                this.f337c.put(str, new f(dVar, eVar));
                List<d> list = (List) this.f338d.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    d(str, (f) this.f337c.get(str), dVar2.f329a, dVar2.b, dVar2.f330c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // U.f
    public final H.a c() {
        x xVar = this.f345k;
        xVar.getClass();
        i iVar = new i((ExecutorService) xVar.f115c);
        H.a aVar = new H.a(3);
        this.f344j.put(aVar, iVar);
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [M.c] */
    public final void d(final String str, final f fVar, final ByteBuffer byteBuffer, final int i2, final long j2) {
        e eVar = fVar != null ? fVar.b : null;
        String strA = p004c0.a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            p020t.a.a(p000a.a.y(strA), i2);
        } else {
            String strY = p000a.a.y(strA);
            try {
                if (p000a.a.f492c == null) {
                    p000a.a.f492c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                p000a.a.f492c.invoke(null, Long.valueOf(p000a.a.f491a), strY, Integer.valueOf(i2));
            } catch (Exception e2) {
                p000a.a.l("asyncTraceBegin", e2);
            }
        }
        ?? r1 = new Runnable() { // from class: M.c
            @Override // java.lang.Runnable
            public final void run() {
                long j3 = j2;
                FlutterJNI flutterJNI = this.b.b;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strA2 = p004c0.a.a(sb.toString());
                int i3 = Build.VERSION.SDK_INT;
                int i4 = i2;
                if (i3 >= 29) {
                    p020t.a.b(p000a.a.y(strA2), i4);
                } else {
                    String strY2 = p000a.a.y(strA2);
                    try {
                        if (p000a.a.f493d == null) {
                            p000a.a.f493d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        p000a.a.f493d.invoke(null, Long.valueOf(p000a.a.f491a), strY2, Integer.valueOf(i4));
                    } catch (Exception e3) {
                        p000a.a.l("asyncTraceEnd", e3);
                    }
                }
                try {
                    p004c0.a.b("DartMessenger#handleMessageFromDart on " + str2);
                    f fVar2 = fVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (fVar2 != null) {
                            try {
                                try {
                                    fVar2.f331a.f(byteBuffer2, new g(flutterJNI, i4));
                                } catch (Error e4) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                                        throw e4;
                                    }
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e4);
                                }
                            } catch (Exception e5) {
                                Log.e("DartMessenger", "Uncaught exception in binary message listener", e5);
                                flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                        flutterJNI.cleanupMessageData(j3);
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    flutterJNI.cleanupMessageData(j3);
                    throw th3;
                }
            }
        };
        e eVar2 = eVar;
        if (eVar == null) {
            eVar2 = this.f343i;
        }
        eVar2.a(r1);
    }

    public final H.a e(U.i iVar) {
        x xVar = this.f345k;
        xVar.getClass();
        i iVar2 = new i((ExecutorService) xVar.f115c);
        H.a aVar = new H.a(3);
        this.f344j.put(aVar, iVar2);
        return aVar;
    }

    @Override // U.f
    public final void g(String str, U.d dVar) {
        b(str, dVar, null);
    }
}
