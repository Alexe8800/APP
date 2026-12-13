package p018q;

import E0.a;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f1085A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f1086B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f1087C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final byte[] f1088D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f1089E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f1090F;
    public static final byte[] G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f1091H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final byte[] f1092I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final byte[] f1093J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final byte[] f1094K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final byte[] f1095L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f1096M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f1097N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String[] f1098O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final int[] f1099P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final byte[] f1100Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final e f1101R;
    public static final e[][] S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final e[] f1102T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final HashMap[] f1103U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final HashMap[] f1104V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final HashSet f1105W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final HashMap f1106X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Charset f1107Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final byte[] f1108Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final byte[] f1109a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Pattern f1110b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Pattern f1111c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Pattern f1112d0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f1113s = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f1114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f1115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f1116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f1117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f1118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f1119y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f1120z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1121a;
    public final FileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap[] f1123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f1124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteOrder f1125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f1131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1134o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1136r;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f1114t = new int[]{8, 8, 8};
        f1115u = new int[]{8};
        f1116v = new byte[]{-1, -40, -1};
        f1117w = new byte[]{102, 116, 121, 112};
        f1118x = new byte[]{109, 105, 102, 49};
        f1119y = new byte[]{104, 101, 105, 99};
        f1120z = new byte[]{79, 76, 89, 77, 80, 0};
        f1085A = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f1086B = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f1087C = new byte[]{101, 88, 73, 102};
        f1088D = new byte[]{73, 72, 68, 82};
        f1089E = new byte[]{73, 69, 78, 68};
        f1090F = new byte[]{82, 73, 70, 70};
        G = new byte[]{87, 69, 66, 80};
        f1091H = new byte[]{69, 88, 73, 70};
        f1092I = new byte[]{-99, 1, 42};
        f1093J = "VP8X".getBytes(Charset.defaultCharset());
        f1094K = "VP8L".getBytes(Charset.defaultCharset());
        f1095L = "VP8 ".getBytes(Charset.defaultCharset());
        f1096M = "ANIM".getBytes(Charset.defaultCharset());
        f1097N = "ANMF".getBytes(Charset.defaultCharset());
        f1098O = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f1099P = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f1100Q = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e(256, 3, 4, "ImageWidth"), new e(257, 3, 4, "ImageLength"), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e(273, 3, 4, "StripOffsets"), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e(278, 3, 4, "RowsPerStrip"), new e(279, 3, 4, "StripByteCounts"), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e(40962, 3, 4, "PixelXDimension"), new e(40963, 3, 4, "PixelYDimension"), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e(50720, 3, 4, "DefaultCropSize")};
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e(2, 5, 10, "GPSLatitude"), new e("GPSLongitudeRef", 3, 2), new e(4, 5, 10, "GPSLongitude"), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e(256, 3, 4, "ThumbnailImageWidth"), new e(257, 3, 4, "ThumbnailImageLength"), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e(273, 3, 4, "StripOffsets"), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e(278, 3, 4, "RowsPerStrip"), new e(279, 3, 4, "StripByteCounts"), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e(50720, 3, 4, "DefaultCropSize")};
        f1101R = new e("StripOffsets", 273, 3);
        S = new e[][]{eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)}, new e[]{new e("AspectFrame", 4371, 3)}, new e[]{new e("ColorSpace", 55, 3)}};
        f1102T = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f1103U = new HashMap[10];
        f1104V = new HashMap[10];
        f1105W = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f1106X = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f1107Y = charsetForName;
        f1108Z = "Exif\u0000\u0000".getBytes(charsetForName);
        f1109a0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            e[][] eVarArr6 = S;
            if (i2 >= eVarArr6.length) {
                HashMap map = f1106X;
                e[] eVarArr7 = f1102T;
                map.put(Integer.valueOf(eVarArr7[0].f1081a), 5);
                map.put(Integer.valueOf(eVarArr7[1].f1081a), 1);
                map.put(Integer.valueOf(eVarArr7[2].f1081a), 2);
                map.put(Integer.valueOf(eVarArr7[3].f1081a), 3);
                map.put(Integer.valueOf(eVarArr7[4].f1081a), 7);
                map.put(Integer.valueOf(eVarArr7[5].f1081a), 8);
                Pattern.compile(".*[1-9].*");
                f1110b0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f1111c0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f1112d0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f1103U[i2] = new HashMap();
            f1104V[i2] = new HashMap();
            for (e eVar : eVarArr6[i2]) {
                f1103U[i2].put(Integer.valueOf(eVar.f1081a), eVar);
                f1104V[i2].put(eVar.b, eVar);
            }
            i2++;
        }
    }

    public h(String str) throws Throwable {
        e[][] eVarArr = S;
        this.f1123d = new HashMap[eVarArr.length];
        this.f1124e = new HashSet(eVarArr.length);
        this.f1125f = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        this.f1121a = str;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    i.c(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.b = fileInputStream2.getFD();
                } catch (Exception unused) {
                    if (f1113s) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    this.b = null;
                }
                p(fileInputStream2);
                a.f(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                a.f(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Pair m(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairM = m(strArrSplit[0]);
            if (((Integer) pairM.first).intValue() == 2) {
                return pairM;
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                Pair pairM2 = m(strArrSplit[i2]);
                int iIntValue = (((Integer) pairM2.first).equals(pairM.first) || ((Integer) pairM2.second).equals(pairM.first)) ? ((Integer) pairM.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairM.second).intValue() == -1 || !(((Integer) pairM2.first).equals(pairM.second) || ((Integer) pairM2.second).equals(pairM.second))) ? -1 : ((Integer) pairM.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairM = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairM = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairM;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j2 = Long.parseLong(str);
                    if (j2 < 0 || j2 > 65535) {
                        return j2 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j3 = (long) Double.parseDouble(strArrSplit2[0]);
                long j4 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j3 >= 0 && j4 >= 0) {
                    if (j3 <= 2147483647L && j4 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder s(b bVar) throws IOException {
        short s2 = bVar.readShort();
        boolean z2 = f1113s;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    public final void A(b bVar) throws Throwable {
        String str;
        d dVar;
        int iH;
        HashMap map = this.f1123d[4];
        d dVar2 = (d) map.get("Compression");
        if (dVar2 == null) {
            this.f1132m = 6;
            n(bVar, map);
            return;
        }
        int iH2 = dVar2.h(this.f1125f);
        this.f1132m = iH2;
        int i2 = 1;
        if (iH2 != 1) {
            if (iH2 == 6) {
                n(bVar, map);
                return;
            } else if (iH2 != 7) {
                return;
            }
        }
        d dVar3 = (d) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (dVar3 != null) {
            int[] iArr = (int[]) dVar3.j(this.f1125f);
            int[] iArr2 = f1114t;
            if (Arrays.equals(iArr2, iArr) || (this.f1122c == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iH = dVar.h(this.f1125f)) == 1 && Arrays.equals(iArr, f1115u)) || (iH == 6 && Arrays.equals(iArr, iArr2))))) {
                d dVar4 = (d) map.get("StripOffsets");
                d dVar5 = (d) map.get("StripByteCounts");
                if (dVar4 == null || dVar5 == null) {
                    return;
                }
                long[] jArrG = a.g(dVar4.j(this.f1125f));
                long[] jArrG2 = a.g(dVar5.j(this.f1125f));
                if (jArrG == null || jArrG.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrG2 == null || jArrG2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrG.length != jArrG2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j2 = 0;
                for (long j3 : jArrG2) {
                    j2 += j3;
                }
                int i3 = (int) j2;
                byte[] bArr = new byte[i3];
                this.f1128i = true;
                this.f1127h = true;
                this.f1126g = true;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (i4 < jArrG.length) {
                    int i7 = (int) jArrG[i4];
                    byte[] bArr2 = bArr;
                    int i8 = (int) jArrG2[i4];
                    if (i4 < jArrG.length - i2) {
                        str = str2;
                        if (i7 + i8 != jArrG[i4 + 1]) {
                            this.f1128i = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i9 = i7 - i5;
                    if (i9 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i9);
                        int i10 = i5 + i9;
                        byte[] bArr3 = new byte[i8];
                        try {
                            bVar.readFully(bArr3);
                            i5 = i10 + i8;
                            System.arraycopy(bArr3, 0, bArr2, i6, i8);
                            i6 += i8;
                            i4++;
                            str2 = str3;
                            bArr = bArr2;
                            i2 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i8 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i9 + " bytes.");
                        return;
                    }
                }
                this.f1131l = bArr;
                if (this.f1128i) {
                    this.f1129j = (int) jArrG[0];
                    this.f1130k = i3;
                    return;
                }
                return;
            }
        }
        if (f1113s) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void B(int i2, int i3) throws Throwable {
        HashMap[] mapArr = this.f1123d;
        boolean zIsEmpty = mapArr[i2].isEmpty();
        boolean z2 = f1113s;
        if (zIsEmpty || mapArr[i3].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = (d) mapArr[i2].get("ImageLength");
        d dVar2 = (d) mapArr[i2].get("ImageWidth");
        d dVar3 = (d) mapArr[i3].get("ImageLength");
        d dVar4 = (d) mapArr[i3].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iH = dVar.h(this.f1125f);
        int iH2 = dVar2.h(this.f1125f);
        int iH3 = dVar3.h(this.f1125f);
        int iH4 = dVar4.h(this.f1125f);
        if (iH >= iH3 || iH2 >= iH4) {
            return;
        }
        HashMap map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    public final void C(g gVar, int i2) throws Throwable {
        d dVarE;
        d dVarE2;
        HashMap[] mapArr = this.f1123d;
        d dVar = (d) mapArr[i2].get("DefaultCropSize");
        d dVar2 = (d) mapArr[i2].get("SensorTopBorder");
        d dVar3 = (d) mapArr[i2].get("SensorLeftBorder");
        d dVar4 = (d) mapArr[i2].get("SensorBottomBorder");
        d dVar5 = (d) mapArr[i2].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f1078a == 5) {
                f[] fVarArr = (f[]) dVar.j(this.f1125f);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                } else {
                    dVarE = d.d(new f[]{fVarArr[0]}, this.f1125f);
                    dVarE2 = d.d(new f[]{fVarArr[1]}, this.f1125f);
                }
            } else {
                int[] iArr = (int[]) dVar.j(this.f1125f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVarE = d.e(iArr[0], this.f1125f);
                dVarE2 = d.e(iArr[1], this.f1125f);
            }
            mapArr[i2].put("ImageWidth", dVarE);
            mapArr[i2].put("ImageLength", dVarE2);
            return;
        }
        if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int iH = dVar2.h(this.f1125f);
            int iH2 = dVar4.h(this.f1125f);
            int iH3 = dVar5.h(this.f1125f);
            int iH4 = dVar3.h(this.f1125f);
            if (iH2 <= iH || iH3 <= iH4) {
                return;
            }
            d dVarE3 = d.e(iH2 - iH, this.f1125f);
            d dVarE4 = d.e(iH3 - iH4, this.f1125f);
            mapArr[i2].put("ImageLength", dVarE3);
            mapArr[i2].put("ImageWidth", dVarE4);
            return;
        }
        d dVar6 = (d) mapArr[i2].get("ImageLength");
        d dVar7 = (d) mapArr[i2].get("ImageWidth");
        if (dVar6 == null || dVar7 == null) {
            d dVar8 = (d) mapArr[i2].get("JPEGInterchangeFormat");
            d dVar9 = (d) mapArr[i2].get("JPEGInterchangeFormatLength");
            if (dVar8 == null || dVar9 == null) {
                return;
            }
            int iH5 = dVar8.h(this.f1125f);
            int iH6 = dVar8.h(this.f1125f);
            gVar.b(iH5);
            byte[] bArr = new byte[iH6];
            gVar.readFully(bArr);
            d(new b(bArr), iH5, i2);
        }
    }

    public final void D() throws Throwable {
        B(0, 5);
        B(0, 4);
        B(5, 4);
        HashMap[] mapArr = this.f1123d;
        d dVar = (d) mapArr[1].get("PixelXDimension");
        d dVar2 = (d) mapArr[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            mapArr[0].put("ImageWidth", dVar);
            mapArr[0].put("ImageLength", dVar2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!o(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        w(0, "ThumbnailOrientation", "Orientation");
        w(0, "ThumbnailImageLength", "ImageLength");
        w(0, "ThumbnailImageWidth", "ImageWidth");
        w(5, "ThumbnailOrientation", "Orientation");
        w(5, "ThumbnailImageLength", "ImageLength");
        w(5, "ThumbnailImageWidth", "ImageWidth");
        w(4, "Orientation", "ThumbnailOrientation");
        w(4, "ImageLength", "ThumbnailImageLength");
        w(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void E(c cVar) throws IOException {
        HashMap[] mapArr;
        int[] iArr;
        HashMap[] mapArr2;
        HashMap[] mapArr3;
        e[][] eVarArr = S;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        e[] eVarArr2 = f1102T;
        for (e eVar : eVarArr2) {
            v(eVar.b);
        }
        if (this.f1126g) {
            if (this.f1127h) {
                v("StripOffsets");
                v("StripByteCounts");
            } else {
                v("JPEGInterchangeFormat");
                v("JPEGInterchangeFormatLength");
            }
        }
        int i2 = 0;
        while (true) {
            int length = eVarArr.length;
            mapArr = this.f1123d;
            if (i2 >= length) {
                break;
            }
            Object[] array = mapArr[i2].entrySet().toArray();
            int length2 = array.length;
            int i3 = 0;
            while (i3 < length2) {
                Map.Entry entry = (Map.Entry) array[i3];
                if (entry.getValue() == null) {
                    mapArr[i2].remove(entry.getKey());
                }
                i3++;
                array = array;
            }
            i2++;
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].b, d.b(0L, this.f1125f));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].b, d.b(0L, this.f1125f));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].b, d.b(0L, this.f1125f));
        }
        if (this.f1126g) {
            if (this.f1127h) {
                mapArr[4].put("StripOffsets", d.e(0, this.f1125f));
                mapArr[4].put("StripByteCounts", d.e(this.f1130k, this.f1125f));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.b(0L, this.f1125f));
                mapArr[4].put("JPEGInterchangeFormatLength", d.b(this.f1130k, this.f1125f));
            }
        }
        int i4 = 0;
        while (true) {
            int length3 = eVarArr.length;
            iArr = f1099P;
            if (i4 >= length3) {
                break;
            }
            Iterator it = mapArr[i4].entrySet().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                d dVar = (d) ((Map.Entry) it.next()).getValue();
                dVar.getClass();
                int i6 = iArr[dVar.f1078a] * dVar.b;
                if (i6 > 4) {
                    i5 += i6;
                }
            }
            iArr3[i4] = iArr3[i4] + i5;
            i4++;
        }
        int size = 8;
        for (int i7 = 0; i7 < eVarArr.length; i7++) {
            if (!mapArr[i7].isEmpty()) {
                iArr2[i7] = size;
                size += (mapArr[i7].size() * 12) + 6 + iArr3[i7];
            }
        }
        if (this.f1126g) {
            if (this.f1127h) {
                mapArr[4].put("StripOffsets", d.e(size, this.f1125f));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.b(size, this.f1125f));
            }
            this.f1129j = size;
            size += this.f1130k;
        }
        if (this.f1122c == 4) {
            size += 8;
        }
        if (f1113s) {
            for (int i8 = 0; i8 < eVarArr.length; i8++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i8), Integer.valueOf(iArr2[i8]), Integer.valueOf(mapArr[i8].size()), Integer.valueOf(iArr3[i8]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].b, d.b(iArr2[1], this.f1125f));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].b, d.b(iArr2[2], this.f1125f));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].b, d.b(iArr2[3], this.f1125f));
        }
        int i9 = this.f1122c;
        if (i9 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.e(size);
            cVar.write(f1108Z);
        } else if (i9 == 13) {
            cVar.b(size);
            cVar.write(f1087C);
        } else if (i9 == 14) {
            cVar.write(f1091H);
            cVar.b(size);
        }
        cVar.c(this.f1125f == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.f1077c = this.f1125f;
        cVar.e(42);
        cVar.d(8L);
        int i10 = 0;
        while (i10 < eVarArr.length) {
            if (mapArr[i10].isEmpty()) {
                mapArr2 = mapArr;
            } else {
                cVar.e(mapArr[i10].size());
                int size2 = (mapArr[i10].size() * 12) + iArr2[i10] + 2 + 4;
                for (Map.Entry entry2 : mapArr[i10].entrySet()) {
                    int i11 = ((e) f1104V[i10].get(entry2.getKey())).f1081a;
                    d dVar2 = (d) entry2.getValue();
                    dVar2.getClass();
                    int i12 = dVar2.f1078a;
                    int i13 = iArr[i12];
                    int i14 = dVar2.b;
                    int i15 = i13 * i14;
                    cVar.e(i11);
                    cVar.e(i12);
                    cVar.b(i14);
                    if (i15 > 4) {
                        mapArr3 = mapArr;
                        cVar.d(size2);
                        size2 += i15;
                    } else {
                        mapArr3 = mapArr;
                        cVar.write(dVar2.f1080d);
                        if (i15 < 4) {
                            while (i15 < 4) {
                                cVar.a(0);
                                i15++;
                            }
                        }
                    }
                    mapArr = mapArr3;
                }
                mapArr2 = mapArr;
                if (i10 != 0 || mapArr2[4].isEmpty()) {
                    cVar.d(0L);
                } else {
                    cVar.d(iArr2[4]);
                }
                Iterator it2 = mapArr2[i10].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((d) ((Map.Entry) it2.next()).getValue()).f1080d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i10++;
            mapArr = mapArr2;
        }
        if (this.f1126g) {
            cVar.write(k());
        }
        if (this.f1122c == 14 && size % 2 == 1) {
            cVar.a(0);
        }
        cVar.f1077c = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f1123d;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", d.a(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", d.b(0L, this.f1125f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", d.b(0L, this.f1125f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", d.b(0L, this.f1125f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", d.b(0L, this.f1125f));
        }
    }

    public final String b(String str) {
        String str2;
        d dVar;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f1113s) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str2 = "PhotographicSensitivity";
        } else {
            str2 = str;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= S.length) {
                dVar = null;
                break;
            }
            dVar = (d) this.f1123d[i2].get(str2);
            if (dVar != null) {
                break;
            }
            i2++;
        }
        if (dVar != null) {
            if (!f1105W.contains(str)) {
                return dVar.i(this.f1125f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i3 = dVar.f1078a;
                if (i3 != 5 && i3 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i3);
                    return null;
                }
                f[] fVarArr = (f[]) dVar.j(this.f1125f);
                if (fVarArr == null || fVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                f fVar = fVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (fVar.f1084a / fVar.b));
                f fVar2 = fVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (fVar2.f1084a / fVar2.b));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f1084a / fVar3.b)));
            }
            try {
                return Double.toString(dVar.g(this.f1125f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final void c(g gVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                j.a(mediaMetadataRetriever, new a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f1123d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", d.e(Integer.parseInt(strExtractMetadata), this.f1125f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", d.e(Integer.parseInt(strExtractMetadata2), this.f1125f));
                }
                if (strExtractMetadata3 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata3);
                    if (i3 == 90) {
                        i2 = 6;
                    } else if (i3 != 180) {
                        i2 = i3 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", d.e(i2, this.f1125f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.b(i4);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, f1108Z)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    gVar.readFully(bArr2);
                    this.f1133n = i6;
                    t(bArr2, 0);
                }
                if (f1113s) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ab A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x012e A[LOOP:2: B:65:0x0124->B:70:0x012e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179 A[LOOP:0: B:10:0x0033->B:78:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a3. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void d(p018q.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p018q.h.d(q.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x0139  */
    /* JADX WARN: Code duplicated, block: B:113:0x0141 A[LOOP:2: B:108:0x0134->B:113:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x014a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0150  */
    /* JADX WARN: Code duplicated, block: B:124:0x0158 A[LOOP:3: B:119:0x014b->B:124:0x0158, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0161  */
    /* JADX WARN: Code duplicated, block: B:131:0x016b A[LOOP:4: B:126:0x015c->B:131:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0156 A[EDGE_INSN: B:167:0x0156->B:123:0x0156 BREAK  A[LOOP:3: B:119:0x014b->B:124:0x0158], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0156 A[EDGE_INSN: B:168:0x0156->B:123:0x0156 BREAK  A[LOOP:3: B:119:0x014b->B:124:0x0158], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    public final int e(BufferedInputStream bufferedInputStream) throws Throwable {
        ?? r6;
        b bVar;
        b bVar2;
        b bVar3;
        boolean z2;
        b bVar4;
        b bVar5;
        boolean z3;
        int i2;
        byte[] bArr;
        boolean z4;
        int i3;
        byte[] bArr2;
        int i4;
        byte[] bArr3;
        boolean z5;
        b bVar6;
        short s2;
        long j2;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr5 = f1116v;
            if (i5 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i5] != bArr5[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    byte b = bArr4[i6];
                    ?? r8 = bytes[i6];
                    try {
                        if (b != r8) {
                            try {
                                bVar = new b(bArr4);
                                try {
                                    long j3 = bVar.readInt();
                                    byte[] bArr6 = new byte[4];
                                    bVar.readFully(bArr6);
                                    if (Arrays.equals(bArr6, f1117w)) {
                                        if (j3 == 1) {
                                            j3 = bVar.readLong();
                                            j2 = 16;
                                            if (j3 < 16) {
                                            }
                                        } else {
                                            j2 = 8;
                                        }
                                        long j4 = 5000;
                                        if (j3 > j4) {
                                            j3 = j4;
                                        }
                                        long j5 = j3 - j2;
                                        if (j5 >= 8) {
                                            byte[] bArr7 = new byte[4];
                                            boolean z6 = false;
                                            boolean z7 = false;
                                            for (long j6 = 0; j6 < j5 / 4; j6++) {
                                                try {
                                                    bVar.readFully(bArr7);
                                                    if (j6 != 1) {
                                                        if (Arrays.equals(bArr7, f1118x)) {
                                                            z6 = true;
                                                        } else if (Arrays.equals(bArr7, f1119y)) {
                                                            z7 = true;
                                                        }
                                                        if (z6 && z7) {
                                                            bVar.close();
                                                            return 12;
                                                        }
                                                    }
                                                } catch (EOFException unused) {
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    if (f1113s) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                    if (bVar != null) {
                                    }
                                    bVar3 = new b(bArr4);
                                    ByteOrder byteOrderS = s(bVar3);
                                    this.f1125f = byteOrderS;
                                    bVar3.f1074d = byteOrderS;
                                    s2 = bVar3.readShort();
                                    if (s2 != 20306) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    bVar3.close();
                                    if (z2) {
                                        return 7;
                                    }
                                    try {
                                        bVar6 = new b(bArr4);
                                        try {
                                            ByteOrder byteOrderS2 = s(bVar6);
                                            this.f1125f = byteOrderS2;
                                            bVar6.f1074d = byteOrderS2;
                                            if (bVar6.readShort() == 85) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            bVar6.close();
                                        } catch (Exception unused2) {
                                            bVar5 = bVar6;
                                            if (bVar5 != null) {
                                                bVar5.close();
                                            }
                                            z3 = false;
                                        } catch (Throwable th) {
                                            th = th;
                                            bVar4 = bVar6;
                                            if (bVar4 != null) {
                                                bVar4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused3) {
                                        bVar5 = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bVar4 = null;
                                    }
                                    if (z3) {
                                        return 10;
                                    }
                                    i2 = 0;
                                    while (true) {
                                        bArr = f1086B;
                                        if (i2 < bArr.length) {
                                            z4 = true;
                                            break;
                                        }
                                        if (bArr4[i2] != bArr[i2]) {
                                            z4 = false;
                                            break;
                                        }
                                        i2++;
                                    }
                                    if (z4) {
                                        return 13;
                                    }
                                    i3 = 0;
                                    while (true) {
                                        bArr2 = f1090F;
                                        if (i3 < bArr2.length) {
                                            i4 = 0;
                                            while (true) {
                                                bArr3 = G;
                                                if (i4 < bArr3.length) {
                                                    z5 = true;
                                                } else {
                                                    if (bArr4[bArr2.length + i4 + 4] != bArr3[i4]) {
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                                if (z5) {
                                                    return 14;
                                                }
                                                return 0;
                                            }
                                        }
                                        if (bArr4[i3] != bArr2[i3]) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    z5 = false;
                                    if (z5) {
                                        return 14;
                                    }
                                    return 0;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                bVar = null;
                            } catch (Throwable th3) {
                                th = th3;
                                r6 = 0;
                                if (r6 != 0) {
                                    r6.close();
                                }
                                throw th;
                            }
                            bVar.close();
                            try {
                                bVar3 = new b(bArr4);
                                try {
                                    ByteOrder byteOrderS3 = s(bVar3);
                                    this.f1125f = byteOrderS3;
                                    bVar3.f1074d = byteOrderS3;
                                    s2 = bVar3.readShort();
                                    if (s2 != 20306 || s2 == 21330) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    bVar3.close();
                                } catch (Exception unused4) {
                                    if (bVar3 != null) {
                                        bVar3.close();
                                    }
                                    z2 = false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bVar2 = bVar3;
                                    if (bVar2 != null) {
                                        bVar2.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused5) {
                                bVar3 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar2 = null;
                            }
                            if (z2) {
                                return 7;
                            }
                            bVar6 = new b(bArr4);
                            ByteOrder byteOrderS4 = s(bVar6);
                            this.f1125f = byteOrderS4;
                            bVar6.f1074d = byteOrderS4;
                            if (bVar6.readShort() == 85) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bVar6.close();
                            if (z3) {
                                return 10;
                            }
                            i2 = 0;
                            while (true) {
                                bArr = f1086B;
                                if (i2 < bArr.length) {
                                    z4 = true;
                                    break;
                                }
                                if (bArr4[i2] != bArr[i2]) {
                                    z4 = false;
                                    break;
                                }
                                i2++;
                            }
                            if (z4) {
                                return 13;
                            }
                            i3 = 0;
                            while (true) {
                                bArr2 = f1090F;
                                if (i3 < bArr2.length) {
                                    i4 = 0;
                                    while (true) {
                                        bArr3 = G;
                                        if (i4 < bArr3.length) {
                                            z5 = true;
                                        } else {
                                            if (bArr4[bArr2.length + i4 + 4] != bArr3[i4]) {
                                                break;
                                                break;
                                            }
                                            i4++;
                                        }
                                        if (z5) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                }
                                if (bArr4[i3] != bArr2[i3]) {
                                    break;
                                    break;
                                }
                                i3++;
                            }
                            z5 = false;
                            if (z5) {
                                return 14;
                            }
                            return 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r6 = r8;
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void f(g gVar) throws Throwable {
        int i2;
        int i3;
        i(gVar);
        HashMap[] mapArr = this.f1123d;
        d dVar = (d) mapArr[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f1080d);
            gVar2.f1074d = this.f1125f;
            byte[] bArr = f1120z;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.b(0L);
            byte[] bArr3 = f1085A;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.b(12L);
            }
            u(gVar2, 6);
            d dVar2 = (d) mapArr[7].get("PreviewImageStart");
            d dVar3 = (d) mapArr[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", dVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = (d) mapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.j(this.f1125f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i4 = iArr[2];
                int i5 = iArr[0];
                if (i4 <= i5 || (i2 = iArr[3]) <= (i3 = iArr[1])) {
                    return;
                }
                int i6 = (i4 - i5) + 1;
                int i7 = (i2 - i3) + 1;
                if (i6 < i7) {
                    int i8 = i6 + i7;
                    i7 = i8 - i7;
                    i6 = i8 - i7;
                }
                d dVarE = d.e(i6, this.f1125f);
                d dVarE2 = d.e(i7, this.f1125f);
                mapArr[0].put("ImageWidth", dVarE);
                mapArr[0].put("ImageLength", dVarE2);
            }
        }
    }

    public final void g(b bVar) throws Throwable {
        if (f1113s) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f1074d = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f1086B;
        bVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i2 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i3 = length + 8;
                if (i3 == 16 && !Arrays.equals(bArr2, f1088D)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f1089E)) {
                    return;
                }
                if (Arrays.equals(bArr2, f1087C)) {
                    byte[] bArr3 = new byte[i2];
                    bVar.readFully(bArr3);
                    int i4 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i4) {
                        this.f1133n = i3;
                        t(bArr3, 0);
                        D();
                        A(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i4 + ", calculated CRC value: " + crc32.getValue());
                }
                int i5 = i2 + 4;
                bVar.a(i5);
                length = i3 + i5;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void h(b bVar) throws Throwable {
        boolean z2 = f1113s;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        int i4 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i3];
        bVar.a(i2 - bVar.f1073c);
        bVar.readFully(bArr4);
        d(new b(bArr4), i2, 5);
        bVar.a(i4 - bVar.f1073c);
        bVar.f1074d = ByteOrder.BIG_ENDIAN;
        int i5 = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f1101R.f1081a) {
                short s2 = bVar.readShort();
                short s3 = bVar.readShort();
                d dVarE = d.e(s2, this.f1125f);
                d dVarE2 = d.e(s3, this.f1125f);
                HashMap[] mapArr = this.f1123d;
                mapArr[0].put("ImageLength", dVarE);
                mapArr[0].put("ImageWidth", dVarE2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void i(g gVar) throws Throwable {
        q(gVar);
        u(gVar, 0);
        C(gVar, 0);
        C(gVar, 5);
        C(gVar, 4);
        D();
        if (this.f1122c == 8) {
            HashMap[] mapArr = this.f1123d;
            d dVar = (d) mapArr[1].get("MakerNote");
            if (dVar != null) {
                g gVar2 = new g(dVar.f1080d);
                gVar2.f1074d = this.f1125f;
                gVar2.a(6);
                u(gVar2, 9);
                d dVar2 = (d) mapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    mapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void j(g gVar) throws Throwable {
        if (f1113s) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        i(gVar);
        HashMap[] mapArr = this.f1123d;
        d dVar = (d) mapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            d(new b(dVar.f1080d), (int) dVar.f1079c, 5);
        }
        d dVar2 = (d) mapArr[0].get("ISO");
        d dVar3 = (d) mapArr[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", dVar2);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final byte[] k() throws Throwable {
        FileDescriptor fileDescriptor;
        FileInputStream fileInputStream;
        FileDescriptor fileDescriptor2;
        Throwable th;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        if (!this.f1126g) {
            return null;
        }
        byte[] bArr = this.f1131l;
        if (bArr != null) {
            return bArr;
        }
        try {
            if (this.f1121a != null) {
                fileInputStream2 = new FileInputStream(this.f1121a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorB = i.b(this.b);
                try {
                    i.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorB;
                    fileInputStream2 = new FileInputStream(fileDescriptorB);
                } catch (Exception e2) {
                    fileDescriptor2 = fileDescriptorB;
                    e = e2;
                    fileInputStream = null;
                    try {
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                        a.f(fileInputStream);
                        if (fileDescriptor2 != null) {
                            try {
                                i.a(fileDescriptor2);
                            } catch (Exception unused) {
                                Log.e("ExifInterfaceUtils", "Error closing fd.");
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream3 = fileInputStream;
                        fileDescriptor = fileDescriptor2;
                        a.f(fileInputStream3);
                        if (fileDescriptor != null) {
                            try {
                                i.a(fileDescriptor);
                            } catch (Exception unused2) {
                                Log.e("ExifInterfaceUtils", "Error closing fd.");
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = fileDescriptorB;
                    th = th;
                    a.f(fileInputStream3);
                    if (fileDescriptor != null) {
                        i.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                b bVar = new b(fileInputStream2);
                bVar.a(this.f1129j + this.f1133n);
                byte[] bArr2 = new byte[this.f1130k];
                bVar.readFully(bArr2);
                this.f1131l = bArr2;
                a.f(fileInputStream2);
                if (fileDescriptor != null) {
                    try {
                        i.a(fileDescriptor);
                    } catch (Exception unused3) {
                        Log.e("ExifInterfaceUtils", "Error closing fd.");
                    }
                }
                return bArr2;
            } catch (Exception e3) {
                FileDescriptor fileDescriptor3 = fileDescriptor;
                fileInputStream = fileInputStream2;
                e = e3;
                fileDescriptor2 = fileDescriptor3;
                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                a.f(fileInputStream);
                if (fileDescriptor2 != null) {
                    i.a(fileDescriptor2);
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream3 = fileInputStream2;
                th = th;
                a.f(fileInputStream3);
                if (fileDescriptor != null) {
                    i.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
            fileDescriptor2 = null;
        } catch (Throwable th5) {
            th = th5;
            fileDescriptor = null;
        }
    }

    public final void l(b bVar) throws Throwable {
        if (f1113s) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f1074d = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f1090F.length);
        int i2 = bVar.readInt() + 8;
        byte[] bArr = G;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i3 = bVar.readInt();
                int i4 = length + 8;
                if (Arrays.equals(f1091H, bArr2)) {
                    byte[] bArr3 = new byte[i3];
                    bVar.readFully(bArr3);
                    this.f1133n = i4;
                    t(bArr3, 0);
                    A(new b(bArr3));
                    return;
                }
                if (i3 % 2 == 1) {
                    i3++;
                }
                length = i4 + i3;
                if (length == i2) {
                    return;
                }
                if (length > i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i3);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void n(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iH = dVar.h(this.f1125f);
        int iH2 = dVar2.h(this.f1125f);
        if (this.f1122c == 7) {
            iH += this.f1134o;
        }
        if (iH > 0 && iH2 > 0) {
            this.f1126g = true;
            if (this.f1121a == null && this.b == null) {
                byte[] bArr = new byte[iH2];
                bVar.a(iH);
                bVar.readFully(bArr);
                this.f1131l = bArr;
            }
            this.f1129j = iH;
            this.f1130k = iH2;
        }
        if (f1113s) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iH + ", length: " + iH2);
        }
    }

    public final boolean o(HashMap map) {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.h(this.f1125f) <= 512 && dVar2.h(this.f1125f) <= 512;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008f A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0004, B:5:0x0009, B:12:0x001e, B:18:0x003b, B:20:0x0046, B:28:0x005c, B:23:0x004d, B:26:0x0055, B:27:0x0059, B:29:0x0066, B:31:0x006f, B:33:0x0075, B:35:0x007b, B:37:0x0081, B:42:0x008f), top: B:52:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void p(FileInputStream fileInputStream) {
        boolean z2 = f1113s;
        for (int i2 = 0; i2 < S.length; i2++) {
            try {
                try {
                    this.f1123d[i2] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        r();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            } catch (UnsupportedOperationException e3) {
                e = e3;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 5000);
        int iE = e(bufferedInputStream);
        this.f1122c = iE;
        if (iE == 4 || iE == 9 || iE == 13 || iE == 14) {
            b bVar = new b(bufferedInputStream);
            int i3 = this.f1122c;
            if (i3 == 4) {
                d(bVar, 0, 0);
            } else if (i3 == 13) {
                g(bVar);
            } else if (i3 == 9) {
                h(bVar);
            } else if (i3 == 14) {
                l(bVar);
            }
        } else {
            g gVar = new g(bufferedInputStream);
            int i4 = this.f1122c;
            if (i4 == 12) {
                c(gVar);
            } else if (i4 == 7) {
                f(gVar);
            } else if (i4 == 10) {
                j(gVar);
            } else {
                i(gVar);
            }
            gVar.b(this.f1133n);
            A(gVar);
        }
        a();
        if (!z2) {
            return;
        }
        r();
    }

    public final void q(g gVar) throws IOException {
        ByteOrder byteOrderS = s(gVar);
        this.f1125f = byteOrderS;
        gVar.f1074d = byteOrderS;
        int unsignedShort = gVar.readUnsignedShort();
        int i2 = this.f1122c;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = gVar.readInt();
        if (i3 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i3);
        }
        int i4 = i3 - 8;
        if (i4 > 0) {
            gVar.a(i4);
        }
    }

    public final void r() {
        int i2 = 0;
        while (true) {
            HashMap[] mapArr = this.f1123d;
            if (i2 >= mapArr.length) {
                return;
            }
            Log.d("ExifInterface", "The size of tag group[" + i2 + "]: " + mapArr[i2].size());
            for (Map.Entry entry : mapArr[i2].entrySet()) {
                d dVar = (d) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + dVar.toString() + ", tagValue: '" + dVar.i(this.f1125f) + "'");
            }
            i2++;
        }
    }

    public final void t(byte[] bArr, int i2) throws IOException {
        g gVar = new g(bArr);
        q(gVar);
        u(gVar, i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0210  */
    /* JADX WARN: Code duplicated, block: B:102:0x0214  */
    /* JADX WARN: Code duplicated, block: B:107:0x0221  */
    /* JADX WARN: Code duplicated, block: B:108:0x0226  */
    /* JADX WARN: Code duplicated, block: B:109:0x0232  */
    /* JADX WARN: Code duplicated, block: B:111:0x0239  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:115:0x0260 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0268  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0309  */
    /* JADX WARN: Code duplicated, block: B:137:0x0313  */
    /* JADX WARN: Code duplicated, block: B:139:0x031b  */
    /* JADX WARN: Code duplicated, block: B:148:0x0345  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0188  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x0209  */
    /* JADX WARN: Code duplicated, block: B:98:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x02a6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0168, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01eb, please report this as an issue */
    public final void u(g gVar, int i2) throws IOException {
        HashMap[] mapArr;
        HashMap[] mapArr2;
        int i3;
        long j2;
        boolean z2;
        int i4;
        e eVar;
        Integer num;
        HashSet hashSet;
        String str;
        int unsignedShort;
        long j3;
        int i5;
        String str2;
        int i6;
        Integer numValueOf = Integer.valueOf(gVar.f1073c);
        HashSet hashSet2 = this.f1124e;
        hashSet2.add(numValueOf);
        short s2 = gVar.readShort();
        boolean z3 = f1113s;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.f1123d;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i7 = gVar.readInt();
            short s4 = s2;
            long j4 = ((long) gVar.f1073c) + 4;
            e eVar2 = (e) f1103U[i2].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i2), Integer.valueOf(unsignedShort2), eVar2 != null ? eVar2.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i7)));
            }
            if (eVar2 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f1099P;
                    if (unsignedShort3 < iArr.length) {
                        int i8 = eVar2.f1082c;
                        if (i8 == 7 || unsignedShort3 == 7 || i8 == unsignedShort3 || (i4 = eVar2.f1083d) == unsignedShort3 || (((i8 == 4 || i4 == 4) && unsignedShort3 == 3) || (((i8 == 9 || i4 == 9) && unsignedShort3 == 8) || ((i8 == 12 || i4 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i8;
                            }
                            mapArr2 = mapArr;
                            i3 = unsignedShort3;
                            j2 = ((long) iArr[unsignedShort3]) * ((long) i7);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i7);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f1098O[unsignedShort3] + ") is unexpected for tag: " + eVar2.b);
                        }
                    }
                    if (z2) {
                        if (j2 > 4) {
                            i6 = gVar.readInt();
                            if (z3) {
                                Log.d("ExifInterface", "seek to data offset: " + i6);
                            }
                            if (this.f1122c != 7) {
                                eVar = eVar2;
                            } else {
                                if ("MakerNote".equals(eVar2.b)) {
                                    this.f1134o = i6;
                                } else if (i2 != 6 && "ThumbnailImage".equals(eVar2.b)) {
                                    this.p = i6;
                                    this.f1135q = i7;
                                    d dVarE = d.e(6, this.f1125f);
                                    d dVarB = d.b(this.p, this.f1125f);
                                    eVar = eVar2;
                                    d dVarB2 = d.b(this.f1135q, this.f1125f);
                                    mapArr2[4].put("Compression", dVarE);
                                    mapArr2[4].put("JPEGInterchangeFormat", dVarB);
                                    mapArr2[4].put("JPEGInterchangeFormatLength", dVarB2);
                                }
                                eVar = eVar2;
                            }
                            gVar.b(i6);
                        } else {
                            i7 = i7;
                            eVar = eVar2;
                        }
                        num = (Integer) f1106X.get(Integer.valueOf(unsignedShort2));
                        if (z3) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    j3 = ((long) gVar.readInt()) & 4294967295L;
                                } else if (i3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (i3 != 9 || i3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    j3 = -1;
                                }
                                if (z3) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                                }
                                i5 = gVar.f1076f;
                                if (j3 > 0 || (i5 != -1 && j3 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3) {
                                        str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                        if (i5 != -1) {
                                            str2 = str2 + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", str2);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                        gVar.b(j3);
                                        u(gVar, num.intValue());
                                    } else if (z3) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                                    }
                                }
                                gVar.b(j4);
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            j3 = unsignedShort;
                            if (z3) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                            }
                            i5 = gVar.f1076f;
                            if (j3 > 0) {
                                hashSet = hashSet2;
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                    if (i5 != -1) {
                                        str2 = str2 + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                    if (i5 != -1) {
                                        str2 = str2 + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            gVar.b(j4);
                        } else {
                            hashSet = hashSet2;
                            e eVar3 = eVar;
                            int i9 = gVar.f1073c + this.f1133n;
                            byte[] bArr = new byte[(int) j2];
                            gVar.readFully(bArr);
                            d dVar = new d(i9, bArr, i3, i7);
                            mapArr2[i2].put(eVar3.b, dVar);
                            str = eVar3.b;
                            if ("DNGVersion".equals(str)) {
                                this.f1122c = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && dVar.i(this.f1125f).contains("PENTAX")) || ("Compression".equals(str) && dVar.h(this.f1125f) == 65535)) {
                                this.f1122c = 8;
                            }
                            if (gVar.f1073c != j4) {
                                gVar.b(j4);
                            }
                        }
                        s3 = (short) (s3 + 1);
                        hashSet2 = hashSet;
                        s2 = s4;
                    } else {
                        gVar.b(j4);
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                }
                mapArr2 = mapArr;
                if (z3) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                i3 = unsignedShort3;
                j2 = 0;
                z2 = false;
                if (z2) {
                    gVar.b(j4);
                    hashSet = hashSet2;
                } else {
                    if (j2 > 4) {
                        i6 = gVar.readInt();
                        if (z3) {
                            Log.d("ExifInterface", "seek to data offset: " + i6);
                        }
                        if (this.f1122c != 7) {
                            eVar = eVar2;
                        } else {
                            if ("MakerNote".equals(eVar2.b)) {
                                this.f1134o = i6;
                            } else if (i2 != 6) {
                            }
                            eVar = eVar2;
                        }
                        gVar.b(i6);
                    } else {
                        i7 = i7;
                        eVar = eVar2;
                    }
                    num = (Integer) f1106X.get(Integer.valueOf(unsignedShort2));
                    if (z3) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                j3 = ((long) gVar.readInt()) & 4294967295L;
                            } else if (i3 == 8) {
                                if (i3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z3) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                            }
                            i5 = gVar.f1076f;
                            if (j3 > 0) {
                                hashSet = hashSet2;
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                    if (i5 != -1) {
                                        str2 = str2 + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3) {
                                    str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                    if (i5 != -1) {
                                        str2 = str2 + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", str2);
                                }
                            }
                            gVar.b(j4);
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        j3 = unsignedShort;
                        if (z3) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                        }
                        i5 = gVar.f1076f;
                        if (j3 > 0) {
                            hashSet = hashSet2;
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                if (i5 != -1) {
                                    str2 = str2 + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                if (i5 != -1) {
                                    str2 = str2 + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        gVar.b(j4);
                    } else {
                        hashSet = hashSet2;
                        e eVar4 = eVar;
                        int i10 = gVar.f1073c + this.f1133n;
                        byte[] bArr2 = new byte[(int) j2];
                        gVar.readFully(bArr2);
                        d dVar2 = new d(i10, bArr2, i3, i7);
                        mapArr2[i2].put(eVar4.b, dVar2);
                        str = eVar4.b;
                        if ("DNGVersion".equals(str)) {
                            this.f1122c = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f1122c = 8;
                        if (gVar.f1073c != j4) {
                            gVar.b(j4);
                        }
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            mapArr2 = mapArr;
            i3 = unsignedShort3;
            j2 = 0;
            z2 = false;
            if (z2) {
                gVar.b(j4);
                hashSet = hashSet2;
            } else {
                if (j2 > 4) {
                    i6 = gVar.readInt();
                    if (z3) {
                        Log.d("ExifInterface", "seek to data offset: " + i6);
                    }
                    if (this.f1122c != 7) {
                        eVar = eVar2;
                    } else {
                        if ("MakerNote".equals(eVar2.b)) {
                            this.f1134o = i6;
                        } else if (i2 != 6) {
                        }
                        eVar = eVar2;
                    }
                    gVar.b(i6);
                } else {
                    i7 = i7;
                    eVar = eVar2;
                }
                num = (Integer) f1106X.get(Integer.valueOf(unsignedShort2));
                if (z3) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            j3 = ((long) gVar.readInt()) & 4294967295L;
                        } else if (i3 == 8) {
                            if (i3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z3) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                        }
                        i5 = gVar.f1076f;
                        if (j3 > 0) {
                            hashSet = hashSet2;
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                if (i5 != -1) {
                                    str2 = str2 + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3) {
                                str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                                if (i5 != -1) {
                                    str2 = str2 + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", str2);
                            }
                        }
                        gVar.b(j4);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    j3 = unsignedShort;
                    if (z3) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), eVar.b));
                    }
                    i5 = gVar.f1076f;
                    if (j3 > 0) {
                        hashSet = hashSet2;
                        if (z3) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                            if (i5 != -1) {
                                str2 = str2 + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3) {
                            str2 = "Skip jump into the IFD since its offset is invalid: " + j3;
                            if (i5 != -1) {
                                str2 = str2 + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", str2);
                        }
                    }
                    gVar.b(j4);
                } else {
                    hashSet = hashSet2;
                    e eVar5 = eVar;
                    int i11 = gVar.f1073c + this.f1133n;
                    byte[] bArr3 = new byte[(int) j2];
                    gVar.readFully(bArr3);
                    d dVar3 = new d(i11, bArr3, i3, i7);
                    mapArr2[i2].put(eVar5.b, dVar3);
                    str = eVar5.b;
                    if ("DNGVersion".equals(str)) {
                        this.f1122c = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f1122c = 8;
                    if (gVar.f1073c != j4) {
                        gVar.b(j4);
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
            }
            s3 = (short) (s3 + 1);
            hashSet2 = hashSet;
            s2 = s4;
        }
        HashSet hashSet3 = hashSet2;
        int i12 = gVar.readInt();
        if (z3) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i12)));
        }
        long j5 = i12;
        if (j5 <= 0) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i12))) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        gVar.b(j5);
        if (mapArr[4].isEmpty()) {
            u(gVar, 4);
        } else if (mapArr[5].isEmpty()) {
            u(gVar, 5);
        }
    }

    public final void v(String str) {
        for (int i2 = 0; i2 < S.length; i2++) {
            this.f1123d[i2].remove(str);
        }
    }

    public final void w(int i2, String str, String str2) {
        HashMap[] mapArr = this.f1123d;
        if (mapArr[i2].isEmpty() || mapArr[i2].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i2];
        map.put(str2, map.get(str));
        mapArr[i2].remove(str);
    }

    public final void x(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        if (f1113s) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        c cVar = new c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        String strB = b("Xmp");
        HashMap[] mapArr = this.f1123d;
        d dVar = (strB == null || !this.f1136r) ? null : (d) mapArr[0].remove("Xmp");
        cVar.a(-1);
        cVar.a(-31);
        E(cVar);
        if (dVar != null) {
            mapArr[0].put("Xmp", dVar);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b = bVar.readByte();
            if (b == -39 || b == -38) {
                cVar.a(-1);
                cVar.a(b);
                a.h(bVar, cVar);
                return;
            }
            if (b != -31) {
                cVar.a(-1);
                cVar.a(b);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.e(unsignedShort);
                int i2 = unsignedShort - 2;
                if (i2 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i2 > 0) {
                    int i3 = bVar.read(bArr, 0, Math.min(i2, 4096));
                    if (i3 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i3);
                    i2 -= i3;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int i4 = unsignedShort2 - 2;
                if (i4 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i4 >= 6) {
                    bVar.readFully(bArr2);
                    if (Arrays.equals(bArr2, f1108Z)) {
                        bVar.a(unsignedShort2 - 8);
                    }
                }
                cVar.a(-1);
                cVar.a(b);
                cVar.e(unsignedShort2);
                if (i4 >= 6) {
                    i4 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i4 > 0) {
                    int i5 = bVar.read(bArr, 0, Math.min(i4, 4096));
                    if (i5 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i5);
                    i4 -= i5;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void y(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        if (f1113s) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(bufferedOutputStream, byteOrder);
        byte[] bArr = f1086B;
        a.i(bVar, cVar, bArr.length);
        int i2 = this.f1133n;
        if (i2 == 0) {
            int i3 = bVar.readInt();
            cVar.b(i3);
            a.i(bVar, cVar, i3 + 8);
        } else {
            a.i(bVar, cVar, (i2 - bArr.length) - 8);
            bVar.a(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                E(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.b).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.b((int) crc32.getValue());
                a.f(byteArrayOutputStream2);
                a.h(bVar, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                a.f(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void z(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        int i2;
        int i3;
        boolean z2;
        int i4;
        byte[] bArr;
        boolean z3;
        if (f1113s) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(bufferedInputStream, byteOrder);
        c cVar = new c(bufferedOutputStream, byteOrder);
        byte[] bArr2 = f1090F;
        a.i(bVar, cVar, bArr2.length);
        byte[] bArr3 = G;
        bVar.a(bArr3.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i5 = this.f1133n;
                    if (i5 != 0) {
                        a.i(bVar, cVar2, (i5 - ((bArr2.length + 4) + bArr3.length)) - 8);
                        bVar.a(4);
                        int i6 = bVar.readInt();
                        if (i6 % 2 != 0) {
                            i6++;
                        }
                        bVar.a(i6);
                        E(cVar2);
                    } else {
                        byte[] bArr4 = new byte[4];
                        bVar.readFully(bArr4);
                        byte[] bArr5 = f1093J;
                        boolean zEquals = Arrays.equals(bArr4, bArr5);
                        byte[] bArr6 = f1095L;
                        byte[] bArr7 = f1094K;
                        if (!zEquals) {
                            if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                int i7 = bVar.readInt();
                                int i8 = i7 % 2 == 1 ? i7 + 1 : i7;
                                byte[] bArr8 = new byte[3];
                                boolean zEquals2 = Arrays.equals(bArr4, bArr6);
                                byte[] bArr9 = f1092I;
                                if (zEquals2) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr10 = new byte[3];
                                    bVar.readFully(bArr10);
                                    if (!Arrays.equals(bArr9, bArr10)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i2 = bVar.readInt();
                                    i8 -= 10;
                                    i3 = (i2 << 18) >> 18;
                                    i4 = (i2 << 2) >> 18;
                                    z2 = false;
                                } else if (!Arrays.equals(bArr4, bArr7)) {
                                    i2 = 0;
                                    i3 = 0;
                                    z2 = false;
                                    i4 = 0;
                                } else {
                                    if (bVar.readByte() != 47) {
                                        throw new IOException("Error checking VP8L signature");
                                    }
                                    i2 = bVar.readInt();
                                    z2 = true;
                                    i3 = (i2 & 16383) + 1;
                                    i4 = ((i2 & 268419072) >>> 14) + 1;
                                    if ((i2 & 268435456) == 0) {
                                        z2 = false;
                                    }
                                    i8 -= 5;
                                }
                                cVar2.write(bArr5);
                                cVar2.b(10);
                                byte[] bArr11 = new byte[10];
                                if (z2) {
                                    bArr11[0] = (byte) (bArr11[0] | 16);
                                }
                                bArr11[0] = (byte) (bArr11[0] | 8);
                                int i9 = i3 - 1;
                                int i10 = i4 - 1;
                                bArr11[4] = (byte) i9;
                                bArr11[5] = (byte) (i9 >> 8);
                                bArr11[6] = (byte) (i9 >> 16);
                                bArr11[7] = (byte) i10;
                                bArr11[8] = (byte) (i10 >> 8);
                                bArr11[9] = (byte) (i10 >> 16);
                                cVar2.write(bArr11);
                                cVar2.write(bArr4);
                                cVar2.b(i7);
                                if (Arrays.equals(bArr4, bArr6)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(bArr9);
                                    cVar2.b(i2);
                                } else if (Arrays.equals(bArr4, bArr7)) {
                                    cVar2.write(47);
                                    cVar2.b(i2);
                                }
                                a.i(bVar, cVar2, i8);
                                E(cVar2);
                            }
                            a.h(bVar, cVar2);
                            c cVar3 = cVar;
                            cVar3.b(byteArrayOutputStream2.size() + bArr3.length);
                            cVar3.write(bArr3);
                            byteArrayOutputStream2.writeTo(cVar3);
                            a.f(byteArrayOutputStream2);
                        }
                        int i11 = bVar.readInt();
                        byte[] bArr12 = new byte[i11 % 2 == 1 ? i11 + 1 : i11];
                        bVar.readFully(bArr12);
                        byte b = (byte) (8 | bArr12[0]);
                        bArr12[0] = b;
                        boolean z4 = ((b >> 1) & 1) == 1;
                        cVar2.write(bArr5);
                        cVar2.b(i11);
                        cVar2.write(bArr12);
                        if (z4) {
                            byte[] bArr13 = f1096M;
                            do {
                                bArr = new byte[4];
                                bVar.readFully(bArr);
                                int i12 = bVar.readInt();
                                cVar2.write(bArr);
                                cVar2.b(i12);
                                if (i12 % 2 == 1) {
                                    i12++;
                                }
                                a.i(bVar, cVar2, i12);
                            } while (!Arrays.equals(bArr, bArr13));
                            while (true) {
                                byte[] bArr14 = new byte[4];
                                try {
                                    bVar.readFully(bArr14);
                                    z3 = !Arrays.equals(bArr14, f1097N);
                                } catch (EOFException unused) {
                                    z3 = true;
                                }
                                if (z3) {
                                    break;
                                }
                                int i13 = bVar.readInt();
                                cVar2.write(bArr14);
                                cVar2.b(i13);
                                if (i13 % 2 == 1) {
                                    i13++;
                                }
                                a.i(bVar, cVar2, i13);
                            }
                            E(cVar2);
                        } else {
                            while (true) {
                                byte[] bArr15 = new byte[4];
                                bVar.readFully(bArr15);
                                int i14 = bVar.readInt();
                                cVar2.write(bArr15);
                                cVar2.b(i14);
                                if (i14 % 2 == 1) {
                                    i14++;
                                }
                                a.i(bVar, cVar2, i14);
                                if (Arrays.equals(bArr15, bArr6) || (bArr7 != null && Arrays.equals(bArr15, bArr7))) {
                                    break;
                                }
                            }
                            E(cVar2);
                        }
                    }
                    cVar = cVar;
                    a.h(bVar, cVar2);
                    c cVar4 = cVar;
                    cVar4.b(byteArrayOutputStream2.size() + bArr3.length);
                    cVar4.write(bArr3);
                    byteArrayOutputStream2.writeTo(cVar4);
                    a.f(byteArrayOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    a.f(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
