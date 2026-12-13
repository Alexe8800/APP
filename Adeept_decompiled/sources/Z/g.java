package Z;

import K.AbstractActivityC0009f;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class g implements U.m {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractActivityC0009f f459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H.a f464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public E.h f468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f469m;

    public g(AbstractActivityC0009f abstractActivityC0009f, a aVar, a aVar2) {
        a aVar3 = new a(abstractActivityC0009f);
        a aVar4 = new a(abstractActivityC0009f);
        H.a aVar5 = new H.a(10);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f469m = new Object();
        this.f459c = abstractActivityC0009f;
        this.f460d = aVar;
        this.b = abstractActivityC0009f.getPackageName() + ".flutter.image_provider";
        this.f462f = aVar3;
        this.f463g = aVar4;
        this.f464h = aVar5;
        this.f461e = aVar2;
        this.f465i = executorServiceNewSingleThreadExecutor;
    }

    public static void a(p pVar) {
        pVar.a(new m("already_active", "Image picker is already active"));
    }

    public final void b(String str, String str2) {
        p pVar;
        synchronized (this.f469m) {
            E.h hVar = this.f468l;
            pVar = hVar != null ? (p) hVar.f173c : null;
            this.f468l = null;
        }
        if (pVar == null) {
            this.f461e.f(null, str, str2);
        } else {
            pVar.a(new m(str, str2));
        }
    }

    @Override // U.m
    public final boolean c(int i2, int i3, Intent intent) {
        Runnable bVar;
        if (i2 == 2342) {
            bVar = new b(this, i3, intent, 0);
        } else if (i2 == 2343) {
            bVar = new c(this, i3, 0);
        } else if (i2 == 2346) {
            bVar = new b(this, i3, intent, 1);
        } else if (i2 == 2347) {
            bVar = new b(this, i3, intent, 2);
        } else if (i2 == 2352) {
            bVar = new b(this, i3, intent, 3);
        } else {
            if (i2 != 2353) {
                return false;
            }
            bVar = new c(this, i3, 1);
        }
        this.f465i.execute(bVar);
        return true;
    }

    public final void d(ArrayList arrayList) {
        p pVar;
        synchronized (this.f469m) {
            E.h hVar = this.f468l;
            pVar = hVar != null ? (p) hVar.f173c : null;
            this.f468l = null;
        }
        if (pVar == null) {
            this.f461e.f(arrayList, null, null);
        } else {
            pVar.b(arrayList);
        }
    }

    public final void e(String str) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.f469m) {
            E.h hVar = this.f468l;
            pVar = hVar != null ? (p) hVar.f173c : null;
            this.f468l = null;
        }
        if (pVar != null) {
            pVar.b(arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            this.f461e.f(arrayList, null, null);
        }
    }

    public final ArrayList f(Intent intent, boolean z2) {
        ArrayList arrayList = new ArrayList();
        Uri data = intent.getData();
        H.a aVar = this.f464h;
        AbstractActivityC0009f abstractActivityC0009f = this.f459c;
        if (data != null) {
            aVar.getClass();
            String strH = H.a.h(abstractActivityC0009f, data);
            if (strH == null) {
                return null;
            }
            arrayList.add(new f(strH, null));
        } else {
            if (intent.getClipData() == null) {
                return null;
            }
            for (int i2 = 0; i2 < intent.getClipData().getItemCount(); i2++) {
                Uri uri = intent.getClipData().getItemAt(i2).getUri();
                if (uri == null) {
                    return null;
                }
                aVar.getClass();
                String strH2 = H.a.h(abstractActivityC0009f, uri);
                if (strH2 == null) {
                    return null;
                }
                arrayList.add(new f(strH2, z2 ? abstractActivityC0009f.getContentResolver().getType(uri) : null));
            }
        }
        return arrayList;
    }

    public final void g(Intent intent, Uri uri) {
        AbstractActivityC0009f abstractActivityC0009f = this.f459c;
        PackageManager packageManager = abstractActivityC0009f.getPackageManager();
        Iterator<ResolveInfo> it = (Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)) : packageManager.queryIntentActivities(intent, 65536)).iterator();
        while (it.hasNext()) {
            abstractActivityC0009f.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    public final void h(ArrayList arrayList) {
        q qVar;
        synchronized (this.f469m) {
            E.h hVar = this.f468l;
            qVar = hVar != null ? (q) hVar.f172a : null;
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        if (qVar == null) {
            while (i2 < arrayList.size()) {
                arrayList2.add(((f) arrayList.get(i2)).f458a);
                i2++;
            }
            d(arrayList2);
            return;
        }
        while (i2 < arrayList.size()) {
            f fVar = (f) arrayList.get(i2);
            String strC = fVar.f458a;
            String str = fVar.b;
            if (str == null || !str.startsWith("video/")) {
                strC = this.f460d.c(fVar.f458a, qVar.f483a, qVar.b, qVar.f484c.intValue());
            }
            arrayList2.add(strC);
            i2++;
        }
        d(arrayList2);
    }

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
    public final void i() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f466j == 2) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 22) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
                if (i2 >= 26) {
                    intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                }
            } else {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
        }
        String string = UUID.randomUUID().toString();
        AbstractActivityC0009f abstractActivityC0009f = this.f459c;
        File cacheDir = abstractActivityC0009f.getCacheDir();
        try {
            cacheDir.mkdirs();
            File fileCreateTempFile = File.createTempFile(string, ".jpg", cacheDir);
            this.f467k = Uri.parse("file:" + fileCreateTempFile.getAbsolutePath());
            Uri uriE = this.f463g.e(fileCreateTempFile, this.b);
            intent.putExtra("output", uriE);
            g(intent, uriE);
            try {
                try {
                    abstractActivityC0009f.startActivityForResult(intent, 2343);
                } catch (ActivityNotFoundException unused) {
                    fileCreateTempFile.delete();
                    b("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e2) {
                e2.printStackTrace();
                b("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void j() {
        w wVar;
        Long l2;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.f469m) {
            E.h hVar = this.f468l;
            wVar = hVar != null ? (w) hVar.b : null;
        }
        if (wVar != null && (l2 = wVar.f490a) != null) {
            intent.putExtra("android.intent.extra.durationLimit", l2.intValue());
        }
        if (this.f466j == 2) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 22) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
                if (i2 >= 26) {
                    intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                }
            } else {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
        }
        String string = UUID.randomUUID().toString();
        File cacheDir = this.f459c.getCacheDir();
        try {
            cacheDir.mkdirs();
            File fileCreateTempFile = File.createTempFile(string, ".mp4", cacheDir);
            this.f467k = Uri.parse("file:" + fileCreateTempFile.getAbsolutePath());
            Uri uriE = this.f463g.e(fileCreateTempFile, this.b);
            intent.putExtra("output", uriE);
            g(intent, uriE);
            try {
                try {
                    this.f459c.startActivityForResult(intent, 2353);
                } catch (ActivityNotFoundException unused) {
                    fileCreateTempFile.delete();
                    b("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e2) {
                e2.printStackTrace();
                b("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final boolean k() {
        boolean zContains;
        a aVar = this.f462f;
        if (aVar == null) {
            return false;
        }
        AbstractActivityC0009f abstractActivityC0009f = aVar.f450a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23) {
            return false;
        }
        try {
            PackageManager packageManager = abstractActivityC0009f.getPackageManager();
            zContains = Arrays.asList((i2 >= 33 ? packageManager.getPackageInfo(abstractActivityC0009f.getPackageName(), PackageManager.PackageInfoFlags.of(4096L)) : packageManager.getPackageInfo(abstractActivityC0009f.getPackageName(), 4096)).requestedPermissions).contains("android.permission.CAMERA");
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            zContains = false;
        }
        return zContains;
    }

    public final boolean l(q qVar, w wVar, p pVar) {
        synchronized (this.f469m) {
            try {
                if (this.f468l != null) {
                    return false;
                }
                this.f468l = new E.h(qVar, wVar, pVar);
                this.f461e.f450a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
