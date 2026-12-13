package p019r;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1137a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f1139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1141f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f1142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f1143h;

    public b(AssetManager assetManager, Executor executor, g gVar, String str, File file) {
        this.f1137a = executor;
        this.b = gVar;
        this.f1140e = str;
        this.f1139d = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 >= 24 && i2 <= 34) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = h.f1159h;
                    break;
                case 26:
                    bArr = h.f1158g;
                    break;
                case 27:
                    bArr = h.f1157f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = h.f1156e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = h.f1155d;
                    break;
            }
        }
        this.f1138c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.c();
            }
            return null;
        }
    }

    public final void b(int i2, Serializable serializable) {
        this.f1137a.execute(new Z.b(this, i2, serializable, 4));
    }
}
