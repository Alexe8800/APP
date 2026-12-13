package H;

import C0.x;
import K.AbstractActivityC0009f;
import U.k;
import U.p;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.net.Uri;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p018q.d;
import p018q.e;
import p018q.f;
import p018q.h;
import p018q.i;
import p019r.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k, g {
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i2) {
        this.b = i2;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03c3 A[LOOP:5: B:99:0x03c1->B:100:0x03c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f7 A[LOOP:6: B:104:0x03f4->B:106:0x03f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0418 A[LOOP:7: B:108:0x0416->B:109:0x0418, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x042d  */
    /* JADX WARN: Code duplicated, block: B:114:0x043e A[LOOP:8: B:112:0x043b->B:114:0x043e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0476  */
    /* JADX WARN: Code duplicated, block: B:119:0x0487 A[LOOP:9: B:117:0x0484->B:119:0x0487, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x049f  */
    /* JADX WARN: Code duplicated, block: B:124:0x04b0 A[LOOP:10: B:122:0x04ad->B:124:0x04b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:127:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0507 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x062c A[Catch: all -> 0x063c, Exception -> 0x0640, TryCatch #20 {Exception -> 0x0640, all -> 0x063c, blocks: (B:222:0x0628, B:224:0x062c, B:232:0x064b, B:231:0x0643), top: B:282:0x0628 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0643 A[Catch: all -> 0x063c, Exception -> 0x0640, TryCatch #20 {Exception -> 0x0640, all -> 0x063c, blocks: (B:222:0x0628, B:224:0x062c, B:232:0x064b, B:231:0x0643), top: B:282:0x0628 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0688  */
    /* JADX WARN: Code duplicated, block: B:24:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x016a  */
    /* JADX WARN: Code duplicated, block: B:40:0x021a A[PHI: r8
  0x021a: PHI (r8v22 java.lang.String) = (r8v21 java.lang.String), (r8v21 java.lang.String), (r8v24 java.lang.String), (r8v26 java.lang.String) binds: [B:28:0x0174, B:30:0x017c, B:37:0x01e2, B:36:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0220  */
    /* JADX WARN: Code duplicated, block: B:44:0x0222  */
    /* JADX WARN: Code duplicated, block: B:48:0x022f  */
    /* JADX WARN: Code duplicated, block: B:52:0x023f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0245  */
    /* JADX WARN: Code duplicated, block: B:55:0x0256  */
    /* JADX WARN: Code duplicated, block: B:82:0x0302 A[PHI: r9
  0x0302: PHI (r9v12 int) = (r9v11 int), (r9v11 int), (r9v11 int), (r9v11 int), (r9v11 int), (r9v33 int) binds: [B:54:0x0254, B:56:0x025e, B:67:0x0280, B:68:0x0282, B:70:0x0285, B:66:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x030b  */
    /* JADX WARN: Code duplicated, block: B:86:0x031e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0329 A[LOOP:2: B:87:0x0326->B:89:0x0329, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x034a A[LOOP:3: B:91:0x0348->B:92:0x034a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x036c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0378 A[LOOP:4: B:95:0x0375->B:97:0x0378, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x030b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r110v0, types: [q.h] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.io.BufferedInputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.io.BufferedOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.String] */
    public static void e(h hVar, h hVar2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        ?? r14;
        boolean z2;
        ?? r15;
        ?? r8;
        FileOutputStream fileOutputStream2;
        ?? r13;
        ?? r16;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        ?? bufferedOutputStream;
        FileOutputStream fileOutputStream4;
        boolean zEquals;
        int i2;
        e eVar;
        HashMap[] mapArr;
        int iIntValue;
        int i3;
        int[] iArr;
        String str;
        ?? r23;
        ?? r11;
        int i4;
        d dVar;
        String[] strArrSplit;
        int[] iArr2;
        int i5;
        String[] strArrSplit2;
        long[] jArr;
        int i6;
        String str2;
        ?? r24;
        int i7;
        ?? Split;
        f[] fVarArr;
        int i8;
        ?? r25;
        ?? r26;
        String[] strArrSplit3;
        int length;
        int[] iArr3;
        int i9;
        ByteBuffer byteBufferWrap;
        int i10;
        int length2;
        f[] fVarArr2;
        int i11;
        ?? r17;
        ?? r18;
        ?? r6;
        ByteBuffer byteBufferWrap2;
        int i12;
        String[] strArrSplit4;
        int length3;
        double[] dArr;
        int i13;
        ByteBuffer byteBufferWrap3;
        int i14;
        int i15 = 1;
        Iterator it = Arrays.asList("ImageDescription", "Make", "Model", "Software", "DateTime", "Artist", "Copyright", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "ISOSpeedRatings", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ExifVersion", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "FocalLength", "MakerNote", "UserComment", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "FlashpixVersion", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "Orientation").iterator();
        ?? bufferedInputStream = "ExposureProgram";
        ?? length4 = "SpectralSensitivity";
        while (true) {
            int i16 = 7;
            int i17 = 4;
            if (it.hasNext()) {
                String str3 = (String) it.next();
                if (hVar.b(str3) != null) {
                    String strB = hVar.b(str3);
                    String str4 = "ExifInterface";
                    if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strB != null) {
                        boolean zFind = h.f1111c0.matcher(strB).find();
                        bufferedInputStream = h.f1112d0.matcher(strB).find();
                        length4 = strB.length();
                        if (length4 != 19 || (!zFind && bufferedInputStream == 0)) {
                            Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strB);
                        } else {
                            if (bufferedInputStream != 0) {
                                strB = strB.replaceAll("-", ":");
                            }
                            zEquals = "ISOSpeedRatings".equals(str3);
                            bufferedInputStream = h.f1113s;
                            if (zEquals) {
                                if (bufferedInputStream != 0) {
                                    Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                                }
                                str3 = "PhotographicSensitivity";
                            }
                            length4 = "/";
                            if (strB != null || !h.f1105W.contains(str3)) {
                                i2 = 0;
                                bufferedInputStream = bufferedInputStream;
                                length4 = length4;
                                while (i2 < h.S.length) {
                                    if ((i2 == i17 || hVar2.f1126g) && (eVar = (e) h.f1104V[i2].get(str3)) != null) {
                                        mapArr = hVar2.f1123d;
                                        if (strB != null) {
                                            Pair pairM = h.m(strB);
                                            iIntValue = ((Integer) pairM.first).intValue();
                                            i3 = eVar.f1082c;
                                            if (i3 == iIntValue && i3 != ((Integer) pairM.second).intValue()) {
                                                int i18 = eVar.f1083d;
                                                if (i18 != -1 && (i18 == ((Integer) pairM.first).intValue() || i18 == ((Integer) pairM.second).intValue())) {
                                                    i3 = i18;
                                                } else if (i3 != 1 && i3 != i16 && i3 != 2) {
                                                    if (bufferedInputStream != 0) {
                                                        StringBuilder sb = new StringBuilder("Given tag (");
                                                        sb.append(str3);
                                                        sb.append(") value didn't match with one of expected formats: ");
                                                        String[] strArr = h.f1098O;
                                                        sb.append(strArr[i3]);
                                                        sb.append(i18 == -1 ? "" : ", " + strArr[i18]);
                                                        sb.append(" (guess: ");
                                                        sb.append(strArr[((Integer) pairM.first).intValue()]);
                                                        sb.append(((Integer) pairM.second).intValue() != -1 ? ", " + strArr[((Integer) pairM.second).intValue()] : "");
                                                        sb.append(")");
                                                        Log.d(str4, sb.toString());
                                                    }
                                                }
                                                iArr = h.f1099P;
                                                switch (i3) {
                                                    case 1:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        HashMap map = mapArr[i2];
                                                        i4 = 1;
                                                        if (strB.length() == 1) {
                                                            break;
                                                        }
                                                        byte[] bytes = strB.getBytes(h.f1107Y);
                                                        dVar = new d(bytes, 1, bytes.length);
                                                        map.put(str3, dVar);
                                                        break;
                                                    case 2:
                                                    case 7:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        mapArr[i2].put(str3, d.a(strB));
                                                        i4 = 1;
                                                        break;
                                                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        strArrSplit = strB.split(",", -1);
                                                        iArr2 = new int[strArrSplit.length];
                                                        for (i5 = 0; i5 < strArrSplit.length; i5++) {
                                                            iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                        }
                                                        mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 4:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        strArrSplit2 = strB.split(",", -1);
                                                        jArr = new long[strArrSplit2.length];
                                                        for (i6 = 0; i6 < strArrSplit2.length; i6++) {
                                                            jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                        }
                                                        mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 5:
                                                        str2 = str4;
                                                        r23 = bufferedInputStream;
                                                        r24 = length4;
                                                        i7 = -1;
                                                        Split = strB.split(",", -1);
                                                        fVarArr = new f[Split.length];
                                                        i8 = 0;
                                                        while (i8 < Split.length) {
                                                            String[] strArrSplit5 = Split[i8].split(r24, i7);
                                                            fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit5[0]), (long) Double.parseDouble(strArrSplit5[1]));
                                                            i8++;
                                                            str2 = str2;
                                                            i7 = -1;
                                                        }
                                                        str = str2;
                                                        r11 = r24;
                                                        mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 6:
                                                    case 8:
                                                    case 11:
                                                    default:
                                                        if (bufferedInputStream != 0) {
                                                            Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                        }
                                                        break;
                                                    case 9:
                                                        r25 = bufferedInputStream;
                                                        r26 = length4;
                                                        strArrSplit3 = strB.split(",", -1);
                                                        length = strArrSplit3.length;
                                                        iArr3 = new int[length];
                                                        for (i9 = 0; i9 < strArrSplit3.length; i9++) {
                                                            iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                        }
                                                        HashMap map2 = mapArr[i2];
                                                        ByteOrder byteOrder = hVar2.f1125f;
                                                        byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                        byteBufferWrap.order(byteOrder);
                                                        for (i10 = 0; i10 < length; i10++) {
                                                            byteBufferWrap.putInt(iArr3[i10]);
                                                        }
                                                        map2.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                        str = str4;
                                                        r11 = r26;
                                                        r23 = r25;
                                                        i4 = 1;
                                                        break;
                                                    case 10:
                                                        String[] strArrSplit6 = strB.split(",", -1);
                                                        length2 = strArrSplit6.length;
                                                        fVarArr2 = new f[length2];
                                                        i11 = 0;
                                                        r6 = strArrSplit6;
                                                        r18 = bufferedInputStream;
                                                        r17 = length4;
                                                        while (i11 < r6.length) {
                                                            String[] strArrSplit7 = r6[i11].split(r17, -1);
                                                            fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                                            i11++;
                                                            r6 = r6;
                                                            r18 = r18 == true ? 1 : 0;
                                                            r17 = r17;
                                                        }
                                                        r25 = r18;
                                                        r26 = r17;
                                                        HashMap map3 = mapArr[i2];
                                                        ByteOrder byteOrder2 = hVar2.f1125f;
                                                        byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                        byteBufferWrap2.order(byteOrder2);
                                                        for (i12 = 0; i12 < length2; i12++) {
                                                            f fVar = fVarArr2[i12];
                                                            byteBufferWrap2.putInt((int) fVar.f1084a);
                                                            byteBufferWrap2.putInt((int) fVar.b);
                                                        }
                                                        map3.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                        str = str4;
                                                        r11 = r26;
                                                        r23 = r25;
                                                        i4 = 1;
                                                        break;
                                                    case 12:
                                                        strArrSplit4 = strB.split(",", -1);
                                                        length3 = strArrSplit4.length;
                                                        dArr = new double[length3];
                                                        for (i13 = 0; i13 < strArrSplit4.length; i13++) {
                                                            dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                        }
                                                        HashMap map4 = mapArr[i2];
                                                        ByteOrder byteOrder3 = hVar2.f1125f;
                                                        byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                        byteBufferWrap3.order(byteOrder3);
                                                        i14 = 0;
                                                        while (i14 < length3) {
                                                            byteBufferWrap3.putDouble(dArr[i14]);
                                                            i14++;
                                                            str4 = str4;
                                                        }
                                                        map4.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        str = str4;
                                                        i4 = 1;
                                                        break;
                                                }
                                            } else {
                                                iArr = h.f1099P;
                                                switch (i3) {
                                                    case 1:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        HashMap map5 = mapArr[i2];
                                                        i4 = 1;
                                                        if (strB.length() == 1 || strB.charAt(0) < '0' || strB.charAt(0) > '1') {
                                                            byte[] bytes2 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes2, 1, bytes2.length);
                                                        } else {
                                                            dVar = new d(new byte[]{(byte) (strB.charAt(0) - '0')}, 1, 1);
                                                        }
                                                        map5.put(str3, dVar);
                                                        break;
                                                    case 2:
                                                    case 7:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        mapArr[i2].put(str3, d.a(strB));
                                                        i4 = 1;
                                                        break;
                                                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        strArrSplit = strB.split(",", -1);
                                                        iArr2 = new int[strArrSplit.length];
                                                        while (i5 < strArrSplit.length) {
                                                            iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                        }
                                                        mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 4:
                                                        str = str4;
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        strArrSplit2 = strB.split(",", -1);
                                                        jArr = new long[strArrSplit2.length];
                                                        while (i6 < strArrSplit2.length) {
                                                            jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                        }
                                                        mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 5:
                                                        str2 = str4;
                                                        r23 = bufferedInputStream;
                                                        r24 = length4;
                                                        i7 = -1;
                                                        Split = strB.split(",", -1);
                                                        fVarArr = new f[Split.length];
                                                        i8 = 0;
                                                        while (i8 < Split.length) {
                                                            String[] strArrSplit8 = Split[i8].split(r24, i7);
                                                            fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[1]));
                                                            i8++;
                                                            str2 = str2;
                                                            i7 = -1;
                                                        }
                                                        str = str2;
                                                        r11 = r24;
                                                        mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                        i4 = 1;
                                                        break;
                                                    case 6:
                                                    case 8:
                                                    case 11:
                                                    default:
                                                        if (bufferedInputStream != 0) {
                                                            Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                        }
                                                        break;
                                                    case 9:
                                                        r25 = bufferedInputStream;
                                                        r26 = length4;
                                                        strArrSplit3 = strB.split(",", -1);
                                                        length = strArrSplit3.length;
                                                        iArr3 = new int[length];
                                                        while (i9 < strArrSplit3.length) {
                                                            iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                        }
                                                        HashMap map6 = mapArr[i2];
                                                        ByteOrder byteOrder4 = hVar2.f1125f;
                                                        byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                        byteBufferWrap.order(byteOrder4);
                                                        while (i10 < length) {
                                                            byteBufferWrap.putInt(iArr3[i10]);
                                                        }
                                                        map6.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                        str = str4;
                                                        r11 = r26;
                                                        r23 = r25;
                                                        i4 = 1;
                                                        break;
                                                    case 10:
                                                        String[] strArrSplit9 = strB.split(",", -1);
                                                        length2 = strArrSplit9.length;
                                                        fVarArr2 = new f[length2];
                                                        i11 = 0;
                                                        r6 = strArrSplit9;
                                                        r18 = bufferedInputStream;
                                                        r17 = length4;
                                                        while (i11 < r6.length) {
                                                            String[] strArrSplit10 = r6[i11].split(r17, -1);
                                                            fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit10[0]), (long) Double.parseDouble(strArrSplit10[1]));
                                                            i11++;
                                                            r6 = r6;
                                                            r18 = r18 == true ? 1 : 0;
                                                            r17 = r17;
                                                        }
                                                        r25 = r18;
                                                        r26 = r17;
                                                        HashMap map7 = mapArr[i2];
                                                        ByteOrder byteOrder5 = hVar2.f1125f;
                                                        byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                        byteBufferWrap2.order(byteOrder5);
                                                        while (i12 < length2) {
                                                            f fVar2 = fVarArr2[i12];
                                                            byteBufferWrap2.putInt((int) fVar2.f1084a);
                                                            byteBufferWrap2.putInt((int) fVar2.b);
                                                        }
                                                        map7.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                        str = str4;
                                                        r11 = r26;
                                                        r23 = r25;
                                                        i4 = 1;
                                                        break;
                                                    case 12:
                                                        strArrSplit4 = strB.split(",", -1);
                                                        length3 = strArrSplit4.length;
                                                        dArr = new double[length3];
                                                        while (i13 < strArrSplit4.length) {
                                                            dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                        }
                                                        HashMap map8 = mapArr[i2];
                                                        ByteOrder byteOrder6 = hVar2.f1125f;
                                                        byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                        byteBufferWrap3.order(byteOrder6);
                                                        i14 = 0;
                                                        while (i14 < length3) {
                                                            byteBufferWrap3.putDouble(dArr[i14]);
                                                            i14++;
                                                            str4 = str4;
                                                        }
                                                        map8.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                        r23 = bufferedInputStream;
                                                        r11 = length4;
                                                        str = str4;
                                                        i4 = 1;
                                                        break;
                                                }
                                            }
                                        } else {
                                            mapArr[i2].remove(str3);
                                        }
                                        str = str4;
                                        r23 = bufferedInputStream;
                                        r11 = length4;
                                        i4 = 1;
                                    } else {
                                        str = str4;
                                        r23 = bufferedInputStream;
                                        r11 = length4;
                                        i4 = 1;
                                    }
                                    i2 += i4;
                                    length4 = r11;
                                    str4 = str;
                                    bufferedInputStream = r23;
                                    i16 = 7;
                                    i17 = 4;
                                }
                            } else if (str3.equals("GPSTimeStamp")) {
                                Matcher matcher = h.f1110b0.matcher(strB);
                                if (matcher.find()) {
                                    strB = Integer.parseInt(matcher.group(i15)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                                    i2 = 0;
                                    bufferedInputStream = bufferedInputStream;
                                    length4 = length4;
                                    while (i2 < h.S.length) {
                                        if (i2 == i17) {
                                            mapArr = hVar2.f1123d;
                                            if (strB != null) {
                                                Pair pairM2 = h.m(strB);
                                                iIntValue = ((Integer) pairM2.first).intValue();
                                                i3 = eVar.f1082c;
                                                if (i3 == iIntValue) {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map9 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes3 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes3, 1, bytes3.length);
                                                            map9.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit11 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit11[0]), (long) Double.parseDouble(strArrSplit11[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map10 = mapArr[i2];
                                                            ByteOrder byteOrder7 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder7);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map10.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit12 = strB.split(",", -1);
                                                            length2 = strArrSplit12.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit12;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit13 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit13[0]), (long) Double.parseDouble(strArrSplit13[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map11 = mapArr[i2];
                                                            ByteOrder byteOrder8 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder8);
                                                            while (i12 < length2) {
                                                                f fVar3 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar3.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar3.b);
                                                            }
                                                            map11.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map12 = mapArr[i2];
                                                            ByteOrder byteOrder9 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder9);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map12.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                } else {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map13 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes4 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes4, 1, bytes4.length);
                                                            map13.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit14 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit14[0]), (long) Double.parseDouble(strArrSplit14[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map14 = mapArr[i2];
                                                            ByteOrder byteOrder10 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder10);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map14.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit15 = strB.split(",", -1);
                                                            length2 = strArrSplit15.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit15;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit16 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit16[0]), (long) Double.parseDouble(strArrSplit16[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map15 = mapArr[i2];
                                                            ByteOrder byteOrder11 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder11);
                                                            while (i12 < length2) {
                                                                f fVar4 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar4.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar4.b);
                                                            }
                                                            map15.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map16 = mapArr[i2];
                                                            ByteOrder byteOrder12 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder12);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map16.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                }
                                            } else {
                                                mapArr[i2].remove(str3);
                                            }
                                            str = str4;
                                            r23 = bufferedInputStream;
                                            r11 = length4;
                                            i4 = 1;
                                        } else {
                                            mapArr = hVar2.f1123d;
                                            if (strB != null) {
                                                Pair pairM3 = h.m(strB);
                                                iIntValue = ((Integer) pairM3.first).intValue();
                                                i3 = eVar.f1082c;
                                                if (i3 == iIntValue) {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map17 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes5 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes5, 1, bytes5.length);
                                                            map17.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit17 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit17[0]), (long) Double.parseDouble(strArrSplit17[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map18 = mapArr[i2];
                                                            ByteOrder byteOrder13 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder13);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map18.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit18 = strB.split(",", -1);
                                                            length2 = strArrSplit18.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit18;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit19 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit19[0]), (long) Double.parseDouble(strArrSplit19[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map19 = mapArr[i2];
                                                            ByteOrder byteOrder14 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder14);
                                                            while (i12 < length2) {
                                                                f fVar5 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar5.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar5.b);
                                                            }
                                                            map19.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map110 = mapArr[i2];
                                                            ByteOrder byteOrder15 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder15);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map110.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                } else {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map111 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes6 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes6, 1, bytes6.length);
                                                            map111.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit110 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit110[0]), (long) Double.parseDouble(strArrSplit110[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map112 = mapArr[i2];
                                                            ByteOrder byteOrder16 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder16);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map112.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit111 = strB.split(",", -1);
                                                            length2 = strArrSplit111.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit111;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit112 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit112[0]), (long) Double.parseDouble(strArrSplit112[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map113 = mapArr[i2];
                                                            ByteOrder byteOrder17 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder17);
                                                            while (i12 < length2) {
                                                                f fVar6 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar6.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar6.b);
                                                            }
                                                            map113.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map114 = mapArr[i2];
                                                            ByteOrder byteOrder18 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder18);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map114.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                }
                                            } else {
                                                mapArr[i2].remove(str3);
                                            }
                                            str = str4;
                                            r23 = bufferedInputStream;
                                            r11 = length4;
                                            i4 = 1;
                                        }
                                        i2 += i4;
                                        length4 = r11;
                                        str4 = str;
                                        bufferedInputStream = r23;
                                        i16 = 7;
                                        i17 = 4;
                                    }
                                } else {
                                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strB);
                                }
                            } else {
                                try {
                                    strB = ((long) (Double.parseDouble(strB) * 10000.0d)) + "/10000";
                                    i2 = 0;
                                    bufferedInputStream = bufferedInputStream;
                                    length4 = length4;
                                    while (i2 < h.S.length) {
                                        if (i2 == i17) {
                                            mapArr = hVar2.f1123d;
                                            if (strB != null) {
                                                Pair pairM4 = h.m(strB);
                                                iIntValue = ((Integer) pairM4.first).intValue();
                                                i3 = eVar.f1082c;
                                                if (i3 == iIntValue) {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map115 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes7 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes7, 1, bytes7.length);
                                                            map115.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit113 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit113[0]), (long) Double.parseDouble(strArrSplit113[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map116 = mapArr[i2];
                                                            ByteOrder byteOrder19 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder19);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map116.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit114 = strB.split(",", -1);
                                                            length2 = strArrSplit114.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit114;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit115 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit115[0]), (long) Double.parseDouble(strArrSplit115[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map117 = mapArr[i2];
                                                            ByteOrder byteOrder110 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder110);
                                                            while (i12 < length2) {
                                                                f fVar7 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar7.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar7.b);
                                                            }
                                                            map117.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map118 = mapArr[i2];
                                                            ByteOrder byteOrder111 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder111);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map118.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                } else {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map119 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes8 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes8, 1, bytes8.length);
                                                            map119.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit116 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit116[0]), (long) Double.parseDouble(strArrSplit116[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map1110 = mapArr[i2];
                                                            ByteOrder byteOrder112 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder112);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map1110.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit117 = strB.split(",", -1);
                                                            length2 = strArrSplit117.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit117;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit118 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit118[0]), (long) Double.parseDouble(strArrSplit118[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map1111 = mapArr[i2];
                                                            ByteOrder byteOrder113 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder113);
                                                            while (i12 < length2) {
                                                                f fVar8 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar8.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar8.b);
                                                            }
                                                            map1111.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map1112 = mapArr[i2];
                                                            ByteOrder byteOrder114 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder114);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map1112.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                }
                                            } else {
                                                mapArr[i2].remove(str3);
                                            }
                                            str = str4;
                                            r23 = bufferedInputStream;
                                            r11 = length4;
                                            i4 = 1;
                                        } else {
                                            mapArr = hVar2.f1123d;
                                            if (strB != null) {
                                                Pair pairM5 = h.m(strB);
                                                iIntValue = ((Integer) pairM5.first).intValue();
                                                i3 = eVar.f1082c;
                                                if (i3 == iIntValue) {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map1113 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes9 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes9, 1, bytes9.length);
                                                            map1113.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit119 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit119[0]), (long) Double.parseDouble(strArrSplit119[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map1114 = mapArr[i2];
                                                            ByteOrder byteOrder115 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder115);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map1114.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit1110 = strB.split(",", -1);
                                                            length2 = strArrSplit1110.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit1110;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit1111 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit1111[0]), (long) Double.parseDouble(strArrSplit1111[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map1115 = mapArr[i2];
                                                            ByteOrder byteOrder116 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder116);
                                                            while (i12 < length2) {
                                                                f fVar9 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar9.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar9.b);
                                                            }
                                                            map1115.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map1116 = mapArr[i2];
                                                            ByteOrder byteOrder117 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder117);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map1116.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                } else {
                                                    iArr = h.f1099P;
                                                    switch (i3) {
                                                        case 1:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            HashMap map1117 = mapArr[i2];
                                                            i4 = 1;
                                                            if (strB.length() == 1) {
                                                                break;
                                                            }
                                                            byte[] bytes10 = strB.getBytes(h.f1107Y);
                                                            dVar = new d(bytes10, 1, bytes10.length);
                                                            map1117.put(str3, dVar);
                                                            break;
                                                        case 2:
                                                        case 7:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            mapArr[i2].put(str3, d.a(strB));
                                                            i4 = 1;
                                                            break;
                                                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit = strB.split(",", -1);
                                                            iArr2 = new int[strArrSplit.length];
                                                            while (i5 < strArrSplit.length) {
                                                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                            }
                                                            mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 4:
                                                            str = str4;
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            strArrSplit2 = strB.split(",", -1);
                                                            jArr = new long[strArrSplit2.length];
                                                            while (i6 < strArrSplit2.length) {
                                                                jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                            }
                                                            mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 5:
                                                            str2 = str4;
                                                            r23 = bufferedInputStream;
                                                            r24 = length4;
                                                            i7 = -1;
                                                            Split = strB.split(",", -1);
                                                            fVarArr = new f[Split.length];
                                                            i8 = 0;
                                                            while (i8 < Split.length) {
                                                                String[] strArrSplit1112 = Split[i8].split(r24, i7);
                                                                fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit1112[0]), (long) Double.parseDouble(strArrSplit1112[1]));
                                                                i8++;
                                                                str2 = str2;
                                                                i7 = -1;
                                                            }
                                                            str = str2;
                                                            r11 = r24;
                                                            mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                            i4 = 1;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 11:
                                                        default:
                                                            if (bufferedInputStream != 0) {
                                                                Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                            }
                                                            break;
                                                        case 9:
                                                            r25 = bufferedInputStream;
                                                            r26 = length4;
                                                            strArrSplit3 = strB.split(",", -1);
                                                            length = strArrSplit3.length;
                                                            iArr3 = new int[length];
                                                            while (i9 < strArrSplit3.length) {
                                                                iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                            }
                                                            HashMap map1118 = mapArr[i2];
                                                            ByteOrder byteOrder118 = hVar2.f1125f;
                                                            byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                            byteBufferWrap.order(byteOrder118);
                                                            while (i10 < length) {
                                                                byteBufferWrap.putInt(iArr3[i10]);
                                                            }
                                                            map1118.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 10:
                                                            String[] strArrSplit1113 = strB.split(",", -1);
                                                            length2 = strArrSplit1113.length;
                                                            fVarArr2 = new f[length2];
                                                            i11 = 0;
                                                            r6 = strArrSplit1113;
                                                            r18 = bufferedInputStream;
                                                            r17 = length4;
                                                            while (i11 < r6.length) {
                                                                String[] strArrSplit1114 = r6[i11].split(r17, -1);
                                                                fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit1114[0]), (long) Double.parseDouble(strArrSplit1114[1]));
                                                                i11++;
                                                                r6 = r6;
                                                                r18 = r18 == true ? 1 : 0;
                                                                r17 = r17;
                                                            }
                                                            r25 = r18;
                                                            r26 = r17;
                                                            HashMap map1119 = mapArr[i2];
                                                            ByteOrder byteOrder119 = hVar2.f1125f;
                                                            byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                            byteBufferWrap2.order(byteOrder119);
                                                            while (i12 < length2) {
                                                                f fVar10 = fVarArr2[i12];
                                                                byteBufferWrap2.putInt((int) fVar10.f1084a);
                                                                byteBufferWrap2.putInt((int) fVar10.b);
                                                            }
                                                            map1119.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                            str = str4;
                                                            r11 = r26;
                                                            r23 = r25;
                                                            i4 = 1;
                                                            break;
                                                        case 12:
                                                            strArrSplit4 = strB.split(",", -1);
                                                            length3 = strArrSplit4.length;
                                                            dArr = new double[length3];
                                                            while (i13 < strArrSplit4.length) {
                                                                dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                            }
                                                            HashMap map11110 = mapArr[i2];
                                                            ByteOrder byteOrder1110 = hVar2.f1125f;
                                                            byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                            byteBufferWrap3.order(byteOrder1110);
                                                            i14 = 0;
                                                            while (i14 < length3) {
                                                                byteBufferWrap3.putDouble(dArr[i14]);
                                                                i14++;
                                                                str4 = str4;
                                                            }
                                                            map11110.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                            r23 = bufferedInputStream;
                                                            r11 = length4;
                                                            str = str4;
                                                            i4 = 1;
                                                            break;
                                                    }
                                                }
                                            } else {
                                                mapArr[i2].remove(str3);
                                            }
                                            str = str4;
                                            r23 = bufferedInputStream;
                                            r11 = length4;
                                            i4 = 1;
                                        }
                                        i2 += i4;
                                        length4 = r11;
                                        str4 = str;
                                        bufferedInputStream = r23;
                                        i16 = 7;
                                        i17 = 4;
                                    }
                                } catch (NumberFormatException unused) {
                                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strB);
                                }
                            }
                        }
                    } else {
                        zEquals = "ISOSpeedRatings".equals(str3);
                        bufferedInputStream = h.f1113s;
                        if (zEquals) {
                            if (bufferedInputStream != 0) {
                                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                            }
                            str3 = "PhotographicSensitivity";
                        }
                        length4 = "/";
                        if (strB != null) {
                            i2 = 0;
                            bufferedInputStream = bufferedInputStream;
                            length4 = length4;
                            while (i2 < h.S.length) {
                                if (i2 == i17) {
                                    mapArr = hVar2.f1123d;
                                    if (strB != null) {
                                        Pair pairM6 = h.m(strB);
                                        iIntValue = ((Integer) pairM6.first).intValue();
                                        i3 = eVar.f1082c;
                                        if (i3 == iIntValue) {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map11111 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes11 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes11, 1, bytes11.length);
                                                    map11111.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit1115 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit1115[0]), (long) Double.parseDouble(strArrSplit1115[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map11112 = mapArr[i2];
                                                    ByteOrder byteOrder1111 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder1111);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map11112.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit1116 = strB.split(",", -1);
                                                    length2 = strArrSplit1116.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit1116;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit1117 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit1117[0]), (long) Double.parseDouble(strArrSplit1117[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map11113 = mapArr[i2];
                                                    ByteOrder byteOrder1112 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder1112);
                                                    while (i12 < length2) {
                                                        f fVar11 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar11.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar11.b);
                                                    }
                                                    map11113.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map11114 = mapArr[i2];
                                                    ByteOrder byteOrder1113 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder1113);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map11114.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        } else {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map11115 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes12 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes12, 1, bytes12.length);
                                                    map11115.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit1118 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit1118[0]), (long) Double.parseDouble(strArrSplit1118[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map11116 = mapArr[i2];
                                                    ByteOrder byteOrder1114 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder1114);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map11116.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit1119 = strB.split(",", -1);
                                                    length2 = strArrSplit1119.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit1119;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit11110 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit11110[0]), (long) Double.parseDouble(strArrSplit11110[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map11117 = mapArr[i2];
                                                    ByteOrder byteOrder1115 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder1115);
                                                    while (i12 < length2) {
                                                        f fVar12 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar12.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar12.b);
                                                    }
                                                    map11117.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map11118 = mapArr[i2];
                                                    ByteOrder byteOrder1116 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder1116);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map11118.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        }
                                    } else {
                                        mapArr[i2].remove(str3);
                                    }
                                    str = str4;
                                    r23 = bufferedInputStream;
                                    r11 = length4;
                                    i4 = 1;
                                } else {
                                    mapArr = hVar2.f1123d;
                                    if (strB != null) {
                                        Pair pairM7 = h.m(strB);
                                        iIntValue = ((Integer) pairM7.first).intValue();
                                        i3 = eVar.f1082c;
                                        if (i3 == iIntValue) {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map11119 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes13 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes13, 1, bytes13.length);
                                                    map11119.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit11111 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit11111[0]), (long) Double.parseDouble(strArrSplit11111[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map111110 = mapArr[i2];
                                                    ByteOrder byteOrder1117 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder1117);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map111110.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit11112 = strB.split(",", -1);
                                                    length2 = strArrSplit11112.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit11112;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit11113 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit11113[0]), (long) Double.parseDouble(strArrSplit11113[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map111111 = mapArr[i2];
                                                    ByteOrder byteOrder1118 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder1118);
                                                    while (i12 < length2) {
                                                        f fVar13 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar13.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar13.b);
                                                    }
                                                    map111111.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map111112 = mapArr[i2];
                                                    ByteOrder byteOrder1119 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder1119);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map111112.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        } else {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map111113 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes14 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes14, 1, bytes14.length);
                                                    map111113.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit11114 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit11114[0]), (long) Double.parseDouble(strArrSplit11114[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map111114 = mapArr[i2];
                                                    ByteOrder byteOrder11110 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder11110);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map111114.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit11115 = strB.split(",", -1);
                                                    length2 = strArrSplit11115.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit11115;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit11116 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit11116[0]), (long) Double.parseDouble(strArrSplit11116[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map111115 = mapArr[i2];
                                                    ByteOrder byteOrder11111 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder11111);
                                                    while (i12 < length2) {
                                                        f fVar14 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar14.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar14.b);
                                                    }
                                                    map111115.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map111116 = mapArr[i2];
                                                    ByteOrder byteOrder11112 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder11112);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map111116.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        }
                                    } else {
                                        mapArr[i2].remove(str3);
                                    }
                                    str = str4;
                                    r23 = bufferedInputStream;
                                    r11 = length4;
                                    i4 = 1;
                                }
                                i2 += i4;
                                length4 = r11;
                                str4 = str;
                                bufferedInputStream = r23;
                                i16 = 7;
                                i17 = 4;
                            }
                        } else {
                            i2 = 0;
                            bufferedInputStream = bufferedInputStream;
                            length4 = length4;
                            while (i2 < h.S.length) {
                                if (i2 == i17) {
                                    mapArr = hVar2.f1123d;
                                    if (strB != null) {
                                        Pair pairM8 = h.m(strB);
                                        iIntValue = ((Integer) pairM8.first).intValue();
                                        i3 = eVar.f1082c;
                                        if (i3 == iIntValue) {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map111117 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes15 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes15, 1, bytes15.length);
                                                    map111117.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit11117 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit11117[0]), (long) Double.parseDouble(strArrSplit11117[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map111118 = mapArr[i2];
                                                    ByteOrder byteOrder11113 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder11113);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map111118.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit11118 = strB.split(",", -1);
                                                    length2 = strArrSplit11118.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit11118;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit11119 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit11119[0]), (long) Double.parseDouble(strArrSplit11119[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map111119 = mapArr[i2];
                                                    ByteOrder byteOrder11114 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder11114);
                                                    while (i12 < length2) {
                                                        f fVar15 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar15.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar15.b);
                                                    }
                                                    map111119.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map1111110 = mapArr[i2];
                                                    ByteOrder byteOrder11115 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder11115);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map1111110.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        } else {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map1111111 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes16 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes16, 1, bytes16.length);
                                                    map1111111.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit111110 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit111110[0]), (long) Double.parseDouble(strArrSplit111110[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map1111112 = mapArr[i2];
                                                    ByteOrder byteOrder11116 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder11116);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map1111112.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit111111 = strB.split(",", -1);
                                                    length2 = strArrSplit111111.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit111111;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit111112 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit111112[0]), (long) Double.parseDouble(strArrSplit111112[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map1111113 = mapArr[i2];
                                                    ByteOrder byteOrder11117 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder11117);
                                                    while (i12 < length2) {
                                                        f fVar16 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar16.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar16.b);
                                                    }
                                                    map1111113.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map1111114 = mapArr[i2];
                                                    ByteOrder byteOrder11118 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder11118);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map1111114.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        }
                                    } else {
                                        mapArr[i2].remove(str3);
                                    }
                                    str = str4;
                                    r23 = bufferedInputStream;
                                    r11 = length4;
                                    i4 = 1;
                                } else {
                                    mapArr = hVar2.f1123d;
                                    if (strB != null) {
                                        Pair pairM9 = h.m(strB);
                                        iIntValue = ((Integer) pairM9.first).intValue();
                                        i3 = eVar.f1082c;
                                        if (i3 == iIntValue) {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map1111115 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes17 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes17, 1, bytes17.length);
                                                    map1111115.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit111113 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit111113[0]), (long) Double.parseDouble(strArrSplit111113[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map1111116 = mapArr[i2];
                                                    ByteOrder byteOrder11119 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder11119);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map1111116.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit111114 = strB.split(",", -1);
                                                    length2 = strArrSplit111114.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit111114;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit111115 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit111115[0]), (long) Double.parseDouble(strArrSplit111115[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map1111117 = mapArr[i2];
                                                    ByteOrder byteOrder111110 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder111110);
                                                    while (i12 < length2) {
                                                        f fVar17 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar17.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar17.b);
                                                    }
                                                    map1111117.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map1111118 = mapArr[i2];
                                                    ByteOrder byteOrder111111 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder111111);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map1111118.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        } else {
                                            iArr = h.f1099P;
                                            switch (i3) {
                                                case 1:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    HashMap map1111119 = mapArr[i2];
                                                    i4 = 1;
                                                    if (strB.length() == 1) {
                                                        break;
                                                    }
                                                    byte[] bytes18 = strB.getBytes(h.f1107Y);
                                                    dVar = new d(bytes18, 1, bytes18.length);
                                                    map1111119.put(str3, dVar);
                                                    break;
                                                case 2:
                                                case 7:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    mapArr[i2].put(str3, d.a(strB));
                                                    i4 = 1;
                                                    break;
                                                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit = strB.split(",", -1);
                                                    iArr2 = new int[strArrSplit.length];
                                                    while (i5 < strArrSplit.length) {
                                                        iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                                                    }
                                                    mapArr[i2].put(str3, d.f(iArr2, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 4:
                                                    str = str4;
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    strArrSplit2 = strB.split(",", -1);
                                                    jArr = new long[strArrSplit2.length];
                                                    while (i6 < strArrSplit2.length) {
                                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                                    }
                                                    mapArr[i2].put(str3, d.c(jArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 5:
                                                    str2 = str4;
                                                    r23 = bufferedInputStream;
                                                    r24 = length4;
                                                    i7 = -1;
                                                    Split = strB.split(",", -1);
                                                    fVarArr = new f[Split.length];
                                                    i8 = 0;
                                                    while (i8 < Split.length) {
                                                        String[] strArrSplit111116 = Split[i8].split(r24, i7);
                                                        fVarArr[i8] = new f((long) Double.parseDouble(strArrSplit111116[0]), (long) Double.parseDouble(strArrSplit111116[1]));
                                                        i8++;
                                                        str2 = str2;
                                                        i7 = -1;
                                                    }
                                                    str = str2;
                                                    r11 = r24;
                                                    mapArr[i2].put(str3, d.d(fVarArr, hVar2.f1125f));
                                                    i4 = 1;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 11:
                                                default:
                                                    if (bufferedInputStream != 0) {
                                                        Log.d(str4, "Data format isn't one of expected formats: " + i3);
                                                    }
                                                    break;
                                                case 9:
                                                    r25 = bufferedInputStream;
                                                    r26 = length4;
                                                    strArrSplit3 = strB.split(",", -1);
                                                    length = strArrSplit3.length;
                                                    iArr3 = new int[length];
                                                    while (i9 < strArrSplit3.length) {
                                                        iArr3[i9] = Integer.parseInt(strArrSplit3[i9]);
                                                    }
                                                    HashMap map11111110 = mapArr[i2];
                                                    ByteOrder byteOrder111112 = hVar2.f1125f;
                                                    byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                                    byteBufferWrap.order(byteOrder111112);
                                                    while (i10 < length) {
                                                        byteBufferWrap.putInt(iArr3[i10]);
                                                    }
                                                    map11111110.put(str3, new d(byteBufferWrap.array(), 9, length));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 10:
                                                    String[] strArrSplit111117 = strB.split(",", -1);
                                                    length2 = strArrSplit111117.length;
                                                    fVarArr2 = new f[length2];
                                                    i11 = 0;
                                                    r6 = strArrSplit111117;
                                                    r18 = bufferedInputStream;
                                                    r17 = length4;
                                                    while (i11 < r6.length) {
                                                        String[] strArrSplit111118 = r6[i11].split(r17, -1);
                                                        fVarArr2[i11] = new f((long) Double.parseDouble(strArrSplit111118[0]), (long) Double.parseDouble(strArrSplit111118[1]));
                                                        i11++;
                                                        r6 = r6;
                                                        r18 = r18 == true ? 1 : 0;
                                                        r17 = r17;
                                                    }
                                                    r25 = r18;
                                                    r26 = r17;
                                                    HashMap map11111111 = mapArr[i2];
                                                    ByteOrder byteOrder111113 = hVar2.f1125f;
                                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                                    byteBufferWrap2.order(byteOrder111113);
                                                    while (i12 < length2) {
                                                        f fVar18 = fVarArr2[i12];
                                                        byteBufferWrap2.putInt((int) fVar18.f1084a);
                                                        byteBufferWrap2.putInt((int) fVar18.b);
                                                    }
                                                    map11111111.put(str3, new d(byteBufferWrap2.array(), 10, length2));
                                                    str = str4;
                                                    r11 = r26;
                                                    r23 = r25;
                                                    i4 = 1;
                                                    break;
                                                case 12:
                                                    strArrSplit4 = strB.split(",", -1);
                                                    length3 = strArrSplit4.length;
                                                    dArr = new double[length3];
                                                    while (i13 < strArrSplit4.length) {
                                                        dArr[i13] = Double.parseDouble(strArrSplit4[i13]);
                                                    }
                                                    HashMap map11111112 = mapArr[i2];
                                                    ByteOrder byteOrder111114 = hVar2.f1125f;
                                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                                    byteBufferWrap3.order(byteOrder111114);
                                                    i14 = 0;
                                                    while (i14 < length3) {
                                                        byteBufferWrap3.putDouble(dArr[i14]);
                                                        i14++;
                                                        str4 = str4;
                                                    }
                                                    map11111112.put(str3, new d(byteBufferWrap3.array(), 12, length3));
                                                    r23 = bufferedInputStream;
                                                    r11 = length4;
                                                    str = str4;
                                                    i4 = 1;
                                                    break;
                                            }
                                        }
                                    } else {
                                        mapArr[i2].remove(str3);
                                    }
                                    str = str4;
                                    r23 = bufferedInputStream;
                                    r11 = length4;
                                    i4 = 1;
                                }
                                i2 += i4;
                                length4 = r11;
                                str4 = str;
                                bufferedInputStream = r23;
                                i16 = 7;
                                i17 = 4;
                            }
                        }
                    }
                }
                i15 = 1;
                bufferedInputStream = bufferedInputStream;
                length4 = length4;
            } else {
                int i19 = hVar2.f1122c;
                if (i19 != 4 && i19 != 13 && i19 != 14) {
                    throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
                }
                if (hVar2.b == null && hVar2.f1121a == null) {
                    throw new IOException("ExifInterface does not support saving attributes for the current input.");
                }
                if (hVar2.f1126g && hVar2.f1127h && !hVar2.f1128i) {
                    throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
                }
                int i20 = hVar2.f1132m;
                FileInputStream fileInputStream3 = null;
                ?? r9 = 0;
                FileInputStream fileInputStream4 = null;
                fileInputStream3 = null;
                hVar2.f1131l = (i20 == 6 || i20 == 7) ? hVar2.k() : null;
                try {
                    File fileCreateTempFile = File.createTempFile("temp", "tmp");
                    if (hVar2.f1121a != null) {
                        fileInputStream = new FileInputStream(hVar2.f1121a);
                    } else {
                        i.c(hVar2.b, 0L, OsConstants.SEEK_SET);
                        fileInputStream = new FileInputStream(hVar2.b);
                    }
                    FileInputStream fileInputStream5 = fileInputStream;
                    try {
                        fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            E0.a.h(fileInputStream5, fileOutputStream);
                            E0.a.f(fileInputStream5);
                            E0.a.f(fileOutputStream);
                            try {
                                try {
                                    try {
                                        FileInputStream fileInputStream6 = new FileInputStream(fileCreateTempFile);
                                        try {
                                            if (hVar2.f1121a != null) {
                                                fileOutputStream4 = new FileOutputStream(hVar2.f1121a);
                                            } else {
                                                i.c(hVar2.b, 0L, OsConstants.SEEK_SET);
                                                fileOutputStream4 = new FileOutputStream(hVar2.b);
                                            }
                                            fileOutputStream2 = fileOutputStream4;
                                            try {
                                                bufferedInputStream = new BufferedInputStream(fileInputStream6);
                                                try {
                                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                                    try {
                                                        int i21 = hVar2.f1122c;
                                                        if (i21 == 4) {
                                                            hVar2.x(bufferedInputStream, bufferedOutputStream);
                                                        } else if (i21 == 13) {
                                                            hVar2.y(bufferedInputStream, bufferedOutputStream);
                                                        } else if (i21 == 14) {
                                                            hVar2.z(bufferedInputStream, bufferedOutputStream);
                                                        }
                                                        E0.a.f(bufferedInputStream);
                                                        E0.a.f(bufferedOutputStream);
                                                        fileCreateTempFile.delete();
                                                        hVar2.f1131l = null;
                                                        return;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        fileInputStream4 = fileInputStream6;
                                                        r13 = bufferedInputStream;
                                                        r16 = bufferedOutputStream;
                                                        try {
                                                            fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                            try {
                                                                if (hVar2.f1121a == null) {
                                                                    i.c(hVar2.b, 0L, OsConstants.SEEK_SET);
                                                                    fileOutputStream3 = new FileOutputStream(hVar2.b);
                                                                } else {
                                                                    fileOutputStream3 = new FileOutputStream(hVar2.f1121a);
                                                                }
                                                                fileOutputStream2 = fileOutputStream3;
                                                                E0.a.h(fileInputStream2, fileOutputStream2);
                                                                E0.a.f(fileInputStream2);
                                                                E0.a.f(fileOutputStream2);
                                                                throw new IOException("Failed to save new file", e);
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                fileInputStream4 = fileInputStream2;
                                                                try {
                                                                    throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    z2 = true;
                                                                    try {
                                                                        E0.a.f(fileInputStream4);
                                                                        E0.a.f(fileOutputStream2);
                                                                        throw th;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        r8 = r13;
                                                                        r15 = r16;
                                                                        E0.a.f(r8);
                                                                        E0.a.f(r15);
                                                                        if (!z2) {
                                                                            fileCreateTempFile.delete();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                fileInputStream4 = fileInputStream2;
                                                                z2 = false;
                                                                E0.a.f(fileInputStream4);
                                                                E0.a.f(fileOutputStream2);
                                                                throw th;
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                    }
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    bufferedOutputStream = 0;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    length4 = 0;
                                                    r9 = bufferedInputStream;
                                                    r14 = length4;
                                                    z2 = false;
                                                    r8 = r9;
                                                    r15 = r14;
                                                    E0.a.f(r8);
                                                    E0.a.f(r15);
                                                    if (!z2) {
                                                        fileCreateTempFile.delete();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                bufferedInputStream = 0;
                                                bufferedOutputStream = bufferedInputStream;
                                                fileInputStream4 = fileInputStream6;
                                                r13 = bufferedInputStream;
                                                r16 = bufferedOutputStream;
                                                fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                if (hVar2.f1121a == null) {
                                                    i.c(hVar2.b, 0L, OsConstants.SEEK_SET);
                                                    fileOutputStream3 = new FileOutputStream(hVar2.b);
                                                } else {
                                                    fileOutputStream3 = new FileOutputStream(hVar2.f1121a);
                                                }
                                                fileOutputStream2 = fileOutputStream3;
                                                E0.a.h(fileInputStream2, fileOutputStream2);
                                                E0.a.f(fileInputStream2);
                                                E0.a.f(fileOutputStream2);
                                                throw new IOException("Failed to save new file", e);
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            fileOutputStream2 = null;
                                            bufferedInputStream = 0;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r14 = 0;
                                        z2 = false;
                                        r8 = r9;
                                        r15 = r14;
                                        E0.a.f(r8);
                                        E0.a.f(r15);
                                        if (!z2) {
                                            fileCreateTempFile.delete();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    fileOutputStream2 = null;
                                    r13 = 0;
                                    r16 = 0;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            fileInputStream3 = fileInputStream5;
                            try {
                                throw new IOException("Failed to copy original file to temp file", e);
                            } catch (Throwable th8) {
                                th = th8;
                                E0.a.f(fileInputStream3);
                                E0.a.f(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            fileInputStream3 = fileInputStream5;
                            E0.a.f(fileInputStream3);
                            E0.a.f(fileOutputStream);
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream = null;
                    } catch (Throwable th10) {
                        th = th10;
                        fileOutputStream = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th11) {
                    th = th11;
                    fileOutputStream = null;
                }
            }
        }
    }

    public static A.a f(Context context, String[] strArr, String str, E.h hVar) {
        int i2 = 1;
        String[] strArrN = n(context);
        int length = strArrN.length;
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i3 >= length) {
                return null;
            }
            String str2 = strArrN[i3];
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i4 = i5;
                }
            }
            if (zipFile != null) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 >= 5) {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                            break;
                        }
                    }
                    for (String str3 : strArr) {
                        StringBuilder sb = new StringBuilder("lib");
                        char c2 = File.separatorChar;
                        sb.append(c2);
                        sb.append(str3);
                        sb.append(c2);
                        sb.append(str);
                        String string = sb.toString();
                        hVar.getClass();
                        E.h.h("Looking for %s in APK %s...", string, str2);
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry != null) {
                            A.a aVar = new A.a(i2, z2);
                            aVar.f2c = zipFile;
                            aVar.f3d = entry;
                            return aVar;
                        }
                    }
                    i6 = i7;
                }
            }
            i3++;
        }
    }

    public static String g(AbstractActivityC0009f abstractActivityC0009f, Uri uri) {
        try {
            String extensionFromMimeType = uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(abstractActivityC0009f.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            if (extensionFromMimeType != null && !extensionFromMimeType.isEmpty()) {
                return "." + m(extensionFromMimeType);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f A[Catch: all -> 0x007f, TryCatch #6 {all -> 0x007f, blocks: (B:4:0x000d, B:13:0x004f, B:24:0x0063, B:26:0x0069, B:31:0x0081, B:38:0x00a4, B:45:0x00d0, B:53:0x00e0, B:52:0x00dd, B:33:0x0088, B:37:0x009a, B:36:0x0096, B:22:0x005f, B:20:0x005c, B:19:0x0059, B:7:0x0039, B:9:0x003f, B:12:0x0047, B:40:0x00bc, B:41:0x00be, B:43:0x00c5, B:44:0x00c9, B:16:0x0054, B:49:0x00d8), top: B:72:0x000d, inners: #0, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String h(AbstractActivityC0009f abstractActivityC0009f, Uri uri) {
        String strM;
        try {
            InputStream inputStreamOpenInputStream = abstractActivityC0009f.getContentResolver().openInputStream(uri);
            try {
                File file = new File(abstractActivityC0009f.getCacheDir(), UUID.randomUUID().toString());
                file.mkdir();
                file.deleteOnExit();
                Cursor cursorQuery = abstractActivityC0009f.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 1) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            strM = null;
                        } else {
                            strM = m(cursorQuery.getString(0));
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    strM = null;
                }
                String strG = g(abstractActivityC0009f, uri);
                if (strM == null) {
                    Log.w("FileUtils", "Cannot get file name for " + uri);
                    if (strG == null) {
                        strG = ".jpg";
                    }
                    strM = "image_picker".concat(strG);
                } else if (strG != null) {
                    StringBuilder sb = new StringBuilder();
                    int iLastIndexOf = strM.lastIndexOf(46);
                    if (iLastIndexOf >= 0) {
                        strM = strM.substring(0, iLastIndexOf);
                    }
                    sb.append(strM);
                    sb.append(strG);
                    strM = sb.toString();
                }
                File fileL = l(new File(file, strM).getPath(), file.getCanonicalPath());
                FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i2 = inputStreamOpenInputStream.read(bArr);
                        if (i2 == -1) {
                            fileOutputStream.flush();
                            String path = fileL.getPath();
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return path;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                throw th6;
            }
        } catch (IOException | IllegalArgumentException | SecurityException unused) {
            return null;
        }
    }

    public static String[] i(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : n(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static File l(String str, String str2) {
        File file = new File(str);
        if (file.getCanonicalPath().startsWith(str2)) {
            return file;
        }
        throw new IllegalArgumentException("Trying to open path outside of the expected directory. File: " + file.getCanonicalPath() + " was expected to be within directory: " + str2 + ".");
    }

    public static String m(String str) {
        if (str == null) {
            return null;
        }
        String[] strArr = {"..", "/"};
        String[] strArrSplit = str.split("/");
        String strReplace = strArrSplit[strArrSplit.length - 1];
        for (int i2 = 0; i2 < 2; i2++) {
            strReplace = strReplace.replace(strArr[i2], "_");
        }
        return strReplace;
    }

    public static String[] n(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // p019r.g
    public void a(int i2, Serializable serializable) {
        String str;
        switch (this.b) {
            case 16:
                break;
            default:
                switch (i2) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i2 == 6 || i2 == 7 || i2 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    @Override // p019r.g
    public void c() {
        switch (this.b) {
            case 16:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // U.k
    public void d(A.a aVar, T.k kVar) {
        switch (this.b) {
            case 6:
                kVar.c(null);
                break;
            default:
                kVar.c(null);
                break;
        }
    }

    public a(M.b bVar) {
        this.b = 7;
        new E.h(bVar, "flutter/deferredcomponent", p.f444a).k(new x(9, this));
        E.h.f().getClass();
        new HashMap();
    }

    private final void j() {
    }

    private final void k(int i2, Serializable serializable) {
    }
}
