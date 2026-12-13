package I;

import E.h;
import Q.b;
import U.f;
import U.k;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import w0.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, k {
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f187c;

    public final Uri a(String str) {
        String mimeTypeFromExtension;
        File file;
        ContentResolver contentResolver;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String str2 = !g.B(str) ? str : null;
        if (str2 != null) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            p0.h.d(lowerCase, "toLowerCase(...)");
            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        } else {
            mimeTypeFromExtension = null;
        }
        boolean z2 = false;
        if (mimeTypeFromExtension != null && mimeTypeFromExtension.startsWith("video")) {
            z2 = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Uri uri = z2 ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String str3 = z2 ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_PICTURES;
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", strValueOf);
            contentValues.put("relative_path", str3);
            if (mimeTypeFromExtension != null) {
                contentValues.put("mime_type", mimeTypeFromExtension);
            }
            Context context = this.f187c;
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                return null;
            }
            return contentResolver.insert(uri, contentValues);
        }
        File file2 = new File((z2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)).getAbsolutePath());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (g.B(str)) {
            file = new File(file2, strValueOf);
        } else {
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            p0.h.d(lowerCase2, "toLowerCase(...)");
            file = new File(file2, strValueOf + "." + lowerCase2);
        }
        return Uri.fromFile(file);
    }

    public final void b(String str) throws Exception {
        p008e0.g gVar;
        Context context = this.f187c;
        if (context == null) {
            throw new Exception("Application context is null");
        }
        File file = new File(str);
        if (!file.exists()) {
            throw new Exception(str.concat(" does not exist"));
        }
        String name = file.getName();
        p0.h.d(name, "getName(...)");
        Uri uriA = a(g.D(name, ""));
        if (uriA == null) {
            throw new Exception("Failed to generate file URI");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriA);
            if (outputStreamOpenOutputStream != null) {
                try {
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 <= 0) {
                            break;
                        } else {
                            outputStreamOpenOutputStream.write(bArr, 0, i2);
                        }
                        try {
                            throw th;
                        } catch (Throwable th) {
                            E0.a.e(fileInputStream, th);
                            throw th;
                        }
                    }
                    outputStreamOpenOutputStream.flush();
                    outputStreamOpenOutputStream.close();
                    gVar = p008e0.g.f676a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        E0.a.e(outputStreamOpenOutputStream, th2);
                        throw th3;
                    }
                }
            } else {
                gVar = null;
            }
            if (gVar == null) {
                throw new Exception("Failed to open output stream");
            }
            fileInputStream.close();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final void c(Bitmap bitmap) throws Exception {
        ContentResolver contentResolver;
        Uri uriA = a("jpg");
        if (uriA == null) {
            throw new Exception("Failed to generate file URI");
        }
        Context context = this.f187c;
        OutputStream outputStreamOpenOutputStream = (context == null || (contentResolver = context.getContentResolver()) == null) ? null : contentResolver.openOutputStream(uriA);
        try {
            if (outputStreamOpenOutputStream == null) {
                throw new Exception("Failed to open output stream");
            }
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream)) {
                    throw new Exception("Bitmap compression failed");
                }
                outputStreamOpenOutputStream.flush();
                Context context2 = this.f187c;
                p0.h.b(context2);
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(uriA);
                context2.sendBroadcast(intent);
                outputStreamOpenOutputStream.close();
                bitmap.recycle();
            } catch (IOException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            outputStreamOpenOutputStream.close();
            bitmap.recycle();
            throw th;
        }
    }

    @Override // U.k
    public final void d(A.a aVar, T.k kVar) {
        p0.h.e(aVar, "call");
        String str = (String) aVar.f2c;
        if (!p0.h.a(str, "save_image")) {
            if (!p0.h.a(str, "save_file")) {
                kVar.b();
                return;
            }
            String str2 = (String) aVar.i("file_path");
            if (str2 == null) {
                kVar.a("INVALID_ARGUMENTS", "No file path provided", null);
                return;
            }
            try {
                b(str2);
                kVar.c(null);
                return;
            } catch (Exception e2) {
                kVar.a("SAVE_FAILED", e2.getMessage(), null);
                return;
            }
        }
        byte[] bArr = (byte[]) aVar.i("image_bytes");
        if (bArr == null) {
            kVar.a("INVALID_ARGUMENTS", "No image bytes provided", null);
            return;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray == null) {
            kVar.a("INVALID_ARGUMENTS", "Failed to decode image bytes", null);
            return;
        }
        try {
            c(bitmapDecodeByteArray);
            kVar.c(null);
        } catch (Exception e3) {
            kVar.a("SAVE_FAILED", e3.getMessage(), null);
        }
    }

    @Override // Q.b
    public final void e(Q.a aVar) {
        p0.h.e(aVar, "binding");
        h hVar = this.b;
        if (hVar != null) {
            hVar.k(null);
        } else {
            p0.h.g("channel");
            throw null;
        }
    }

    @Override // Q.b
    public final void g(Q.a aVar) {
        p0.h.e(aVar, "flutterPluginBinding");
        this.f187c = (Context) aVar.f368a;
        h hVar = new h((f) aVar.b, "dev.knottx.flutter_image_gallery_saver");
        this.b = hVar;
        hVar.k(this);
    }
}
