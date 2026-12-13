package Z;

import android.media.MediaScannerConnection;
import android.net.Uri;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f455d;

    public /* synthetic */ c(Object obj, int i2, int i3) {
        this.b = i3;
        this.f454c = obj;
        this.f455d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = 1;
        Object obj = this.f454c;
        int i3 = this.f455d;
        int i4 = 0;
        switch (this.b) {
            case 0:
                g gVar = (g) obj;
                if (i3 != -1) {
                    gVar.e(null);
                } else {
                    Uri uri = gVar.f467k;
                    if (uri == null) {
                        uri = Uri.parse(gVar.f461e.f450a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                    }
                    final d dVar = new d(gVar, i4);
                    a aVar = gVar.f463g;
                    aVar.getClass();
                    MediaScannerConnection.scanFile(aVar.f450a, new String[]{uri != null ? uri.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: Z.e
                        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                        public final void onScanCompleted(String str, Uri uri2) throws Throwable {
                            q qVar;
                            d dVar2 = dVar;
                            int i5 = dVar2.f456a;
                            g gVar2 = dVar2.b;
                            switch (i5) {
                                case 0:
                                    synchronized (gVar2.f469m) {
                                        E.h hVar = gVar2.f468l;
                                        qVar = hVar != null ? (q) hVar.f172a : null;
                                        break;
                                    }
                                    if (qVar == null) {
                                        gVar2.e(str);
                                        return;
                                    }
                                    String strC = gVar2.f460d.c(str, qVar.f483a, qVar.b, qVar.f484c.intValue());
                                    if (strC != null && !strC.equals(str)) {
                                        new File(str).delete();
                                    }
                                    gVar2.e(strC);
                                    return;
                                default:
                                    gVar2.e(str);
                                    return;
                            }
                        }
                    });
                }
                break;
            case 1:
                g gVar2 = (g) obj;
                if (i3 != -1) {
                    gVar2.e(null);
                } else {
                    Uri uri2 = gVar2.f467k;
                    if (uri2 == null) {
                        uri2 = Uri.parse(gVar2.f461e.f450a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                    }
                    final d dVar2 = new d(gVar2, i2);
                    a aVar2 = gVar2.f463g;
                    aVar2.getClass();
                    MediaScannerConnection.scanFile(aVar2.f450a, new String[]{uri2 != null ? uri2.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: Z.e
                        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                        public final void onScanCompleted(String str, Uri uri3) throws Throwable {
                            q qVar;
                            d dVar3 = dVar2;
                            int i5 = dVar3.f456a;
                            g gVar3 = dVar3.b;
                            switch (i5) {
                                case 0:
                                    synchronized (gVar3.f469m) {
                                        E.h hVar = gVar3.f468l;
                                        qVar = hVar != null ? (q) hVar.f172a : null;
                                        break;
                                    }
                                    if (qVar == null) {
                                        gVar3.e(str);
                                        return;
                                    }
                                    String strC = gVar3.f460d.c(str, qVar.f483a, qVar.b, qVar.f484c.intValue());
                                    if (strC != null && !strC.equals(str)) {
                                        new File(str).delete();
                                    }
                                    gVar3.e(strC);
                                    return;
                                default:
                                    gVar3.e(str);
                                    return;
                            }
                        }
                    });
                }
                break;
            default:
                int i5 = i3 & 4;
                io.flutter.plugin.platform.f fVar = ((io.flutter.plugin.platform.e) obj).b;
                if (i5 != 0) {
                    A.a aVar3 = fVar.b;
                    aVar3.getClass();
                    ((E.h) aVar3.f2c).g("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                } else {
                    A.a aVar4 = fVar.b;
                    aVar4.getClass();
                    ((E.h) aVar4.f2c).g("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                }
                break;
        }
    }
}
