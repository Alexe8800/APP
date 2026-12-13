package Z;

import K.AbstractActivityC0009f;
import android.app.AppOpsManager;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0009f f450a;

    public /* synthetic */ a(AbstractActivityC0009f abstractActivityC0009f) {
        this.f450a = abstractActivityC0009f;
    }

    public void a(int i2) {
        String[] strArr = {"android.permission.CAMERA"};
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(strArr[0])) {
            throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33 && TextUtils.equals(strArr[0], "android.permission.POST_NOTIFICATIONS")) {
            hashSet.add(0);
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[1 - size] : strArr;
        if (size > 0) {
            if (size == 1) {
                return;
            }
            if (!hashSet.contains(0)) {
                strArr2[0] = strArr[0];
            }
        }
        if (i3 >= 23) {
            p011i.a.b(this.f450a, strArr, i2);
        }
    }

    public boolean b() {
        int iCheckPermission;
        boolean zA;
        int i2 = Build.VERSION.SDK_INT;
        AbstractActivityC0009f abstractActivityC0009f = this.f450a;
        if (i2 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.CAMERA")) {
            iCheckPermission = abstractActivityC0009f.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid());
        } else {
            p011i.c cVar = new p011i.c(abstractActivityC0009f);
            if (i2 >= 24) {
                zA = p011i.b.a(cVar.f728a);
            } else {
                AppOpsManager appOpsManager = (AppOpsManager) abstractActivityC0009f.getSystemService("appops");
                ApplicationInfo applicationInfo = abstractActivityC0009f.getApplicationInfo();
                String packageName = abstractActivityC0009f.getApplicationContext().getPackageName();
                int i3 = applicationInfo.uid;
                try {
                    Class<?> cls = Class.forName(AppOpsManager.class.getName());
                    Class<?> cls2 = Integer.TYPE;
                    Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
                    Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
                    num.getClass();
                    zA = ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i3), packageName)).intValue() == 0;
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
                }
            }
            iCheckPermission = zA ? 0 : -1;
        }
        return iCheckPermission == 0;
    }

    public String c(String str, Double d2, Double d3, int i2) throws Throwable {
        int i3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        float f2 = options.outWidth;
        float f3 = options.outHeight;
        p000a.a.e(f2, "width");
        p000a.a.e(f3, "height");
        if (f2 == -1.0f || f3 == -1.0f) {
            return str;
        }
        if (d2 == null && d3 == null) {
            if (i2 >= 100) {
                return str;
            }
        }
        try {
            String[] strArrSplit = str.split("/");
            String str2 = strArrSplit[strArrSplit.length - 1];
            double d4 = f2;
            double d5 = f3;
            double d6 = d4 / d5;
            boolean z2 = d2 != null;
            boolean z3 = d3 != null;
            double dMin = z2 ? Math.min(d4, Math.round(d2.doubleValue())) : d4;
            double dMin2 = z3 ? Math.min(d5, Math.round(d3.doubleValue())) : d5;
            boolean z4 = z2 && d2.doubleValue() < d4;
            boolean z5 = z3 && d3.doubleValue() < d5;
            if (z4 || z5) {
                double d7 = dMin2 * d6;
                double d8 = dMin / d6;
                if (d8 > dMin2) {
                    dMin = Math.round(d7);
                } else {
                    dMin2 = Math.round(d8);
                }
            }
            float f4 = (float) dMin;
            float f5 = (float) dMin2;
            p000a.a.e(f4, "width");
            p000a.a.e(f5, "height");
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i4 = (int) f4;
            int i5 = (int) f5;
            int i6 = options2.outHeight;
            int i7 = options2.outWidth;
            if (i6 > i5 || i7 > i4) {
                int i8 = i6 / 2;
                int i9 = i7 / 2;
                int i10 = 1;
                while (i8 / i10 >= i5 && i9 / i10 >= i4) {
                    i10 *= 2;
                }
                i3 = i10;
            } else {
                i3 = 1;
            }
            options2.inSampleSize = i3;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
            if (bitmapDecodeFile == null) {
                return str;
            }
            File fileD = d(bitmapDecodeFile, Double.valueOf(f4), Double.valueOf(f5), i2, str2);
            try {
                H.a.e(new p018q.h(str), new p018q.h(fileD.getPath()));
            } catch (Exception e2) {
                Log.e("ImageResizer", "Error preserving Exif data on selected image: " + e2);
            }
            return fileD.getPath();
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    public File d(Bitmap bitmap, Double d2, Double d3, int i2, String str) throws IOException {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, d2.intValue(), d3.intValue(), false);
        String str2 = "/scaled_" + str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean zHasAlpha = bitmapCreateScaledBitmap.hasAlpha();
        if (zHasAlpha) {
            Log.d("ImageResizer", "image_picker: compressing is not supported for type PNG. Returning the image with original quality");
        }
        bitmapCreateScaledBitmap.compress(zHasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
        File file = new File(this.f450a.getCacheDir(), str2);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        return file;
    }

    public Uri e(File file, String str) {
        p012j.c cVarC = p012j.d.c(this.f450a, str);
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : cVarC.b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (p012j.c.a(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(cVarC.f1018a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }

    public void f(ArrayList arrayList, String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f450a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
        if (arrayList != null) {
            editorEdit.putStringSet("flutter_image_picker_image_path", new HashSet(arrayList));
        }
        if (str != null) {
            editorEdit.putString("flutter_image_picker_error_code", str);
        }
        if (str2 != null) {
            editorEdit.putString("flutter_image_picker_error_message", str2);
        }
        editorEdit.apply();
    }

    public a(AbstractActivityC0009f abstractActivityC0009f, H.a aVar) {
        this.f450a = abstractActivityC0009f;
    }
}
