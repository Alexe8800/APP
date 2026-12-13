package M;

import C0.x;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements U.f {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f323f;

    public b(String str, String str2, String str3, String str4, boolean z2) {
        this.f320c = str == null ? "libapp.so" : str;
        this.f321d = str2 == null ? "flutter_assets" : str2;
        this.f323f = str4;
        this.f322e = str3 == null ? "" : str3;
        this.b = z2;
    }

    @Override // U.f
    public void a(String str, ByteBuffer byteBuffer, U.e eVar) {
        ((x) this.f323f).a(str, byteBuffer, eVar);
    }

    @Override // U.f
    public void b(String str, U.d dVar, H.a aVar) {
        ((x) this.f323f).b(str, dVar, aVar);
    }

    @Override // U.f
    public H.a c() {
        return ((j) ((x) this.f323f).f115c).e(new U.i());
    }

    public void d(a aVar, List list) {
        if (this.b) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        p004c0.a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            ((FlutterJNI) this.f320c).runBundleAndSnapshotFromLibrary(aVar.f318a, aVar.f319c, aVar.b, (AssetManager) this.f321d, list);
            this.b = true;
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
    public void g(String str, U.d dVar) {
        ((x) this.f323f).g(str, dVar);
    }

    public b(FlutterJNI flutterJNI, AssetManager assetManager) {
        this.b = false;
        x xVar = new x(5, this);
        this.f320c = flutterJNI;
        this.f321d = assetManager;
        j jVar = new j(flutterJNI);
        this.f322e = jVar;
        jVar.b("flutter/isolate", xVar, null);
        this.f323f = new x(6, jVar);
        if (flutterJNI.isAttached()) {
            this.b = true;
        }
    }
}
