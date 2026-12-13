package io.flutter.view;

import C0.z;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f935C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f936D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f937E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f938F;
    public float G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f939H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f940I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f941J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public float f942K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f943L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f944M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float[] f945N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public h f946O;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public ArrayList f949R;
    public f S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public f f950T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float[] f952V;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float[] f954X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Rect f955Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f956a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f967m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f968n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f969o;
    public String p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f971r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f972s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f973t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f974u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f975v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f976w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f977x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f978y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f979z;
    public int b = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f933A = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f934B = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final ArrayList f947P = new ArrayList();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final ArrayList f948Q = new ArrayList();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f951U = true;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f953W = true;

    public h(k kVar) {
        this.f956a = kVar;
    }

    public static boolean a(h hVar, e eVar) {
        return (hVar.f958d & eVar.b) != 0;
    }

    public static CharSequence b(h hVar) {
        CharSequence[] charSequenceArr = {e(hVar.f971r, hVar.f972s), e(hVar.p, hVar.f970q), e(hVar.f977x, hVar.f978y)};
        CharSequence charSequenceConcat = null;
        for (int i2 = 0; i2 < 3; i2++) {
            CharSequence charSequence = charSequenceArr[i2];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    public static boolean c(h hVar, e eVar) {
        return (hVar.f936D & eVar.b) != 0;
    }

    public static SpannableString e(String str, ArrayList arrayList) {
        if (str == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                int iA = p019r.d.a(jVar.f981c);
                if (iA == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), jVar.f980a, jVar.b, 0);
                } else if (iA == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((g) jVar).f932d)), jVar.f980a, jVar.b, 0);
                }
            }
        }
        return spannableString;
    }

    public static ArrayList g(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i2 = byteBuffer.getInt();
        if (i2 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = byteBuffer.getInt();
            int i5 = byteBuffer.getInt();
            int i6 = p019r.d.b(2)[byteBuffer.getInt()];
            int iA = p019r.d.a(i6);
            if (iA == 0) {
                byteBuffer.getInt();
                i iVar = new i();
                iVar.f980a = i4;
                iVar.b = i5;
                iVar.f981c = i6;
                arrayList.add(iVar);
            } else if (iA == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                g gVar = new g();
                gVar.f980a = i4;
                gVar.b = i5;
                gVar.f981c = i6;
                gVar.f932d = Charset.forName("UTF-8").decode(byteBuffer2).toString();
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f2 = fArr[3];
        fArr[0] = fArr[0] / f2;
        fArr[1] = fArr[1] / f2;
        fArr[2] = fArr[2] / f2;
        fArr[3] = 0.0f;
    }

    public final void d(ArrayList arrayList) {
        if (h(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f947P.iterator();
        while (it.hasNext()) {
            ((h) it.next()).d(arrayList);
        }
    }

    public final String f() {
        String str;
        if (h(13) && (str = this.p) != null && !str.isEmpty()) {
            return this.p;
        }
        Iterator it = this.f947P.iterator();
        while (it.hasNext()) {
            String strF = ((h) it.next()).f();
            if (strF != null && !strF.isEmpty()) {
                return strF;
            }
        }
        return null;
    }

    public final boolean h(int i2) {
        return (z.d(i2) & this.f957c) != 0;
    }

    public final h i(float[] fArr, boolean z2) {
        float f2 = fArr[3];
        boolean z3 = false;
        float f3 = fArr[0] / f2;
        float f4 = fArr[1] / f2;
        if (f3 < this.f941J || f3 >= this.f943L || f4 < this.f942K || f4 >= this.f944M) {
            return null;
        }
        float[] fArr2 = new float[4];
        for (h hVar : this.f948Q) {
            if (!hVar.h(14)) {
                if (hVar.f951U) {
                    hVar.f951U = false;
                    if (hVar.f952V == null) {
                        hVar.f952V = new float[16];
                    }
                    if (!Matrix.invertM(hVar.f952V, 0, hVar.f945N, 0)) {
                        Arrays.fill(hVar.f952V, 0.0f);
                    }
                }
                Matrix.multiplyMV(fArr2, 0, hVar.f952V, 0, fArr, 0);
                h hVarI = hVar.i(fArr2, z2);
                if (hVarI != null) {
                    return hVarI;
                }
            }
        }
        if (z2 && this.f963i != -1) {
            z3 = true;
        }
        if (j() || z3) {
            return this;
        }
        return null;
    }

    public final boolean j() {
        String str;
        String str2;
        String str3;
        if (h(12)) {
            return false;
        }
        if (h(22)) {
            return true;
        }
        int i2 = this.f958d;
        int i3 = k.f982z;
        return ((i2 & (-61)) == 0 && (this.f957c & 10682871) == 0 && ((str = this.p) == null || str.isEmpty()) && (((str2 = this.f971r) == null || str2.isEmpty()) && ((str3 = this.f977x) == null || str3.isEmpty()))) ? false : true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z2) {
        hashSet.add(this);
        if (this.f953W) {
            z2 = true;
        }
        if (z2) {
            if (this.f954X == null) {
                this.f954X = new float[16];
            }
            if (this.f945N == null) {
                this.f945N = new float[16];
            }
            Matrix.multiplyMM(this.f954X, 0, fArr, 0, this.f945N, 0);
            float[] fArr2 = {this.f941J, this.f942K, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            k(fArr3, this.f954X, fArr2);
            fArr2[0] = this.f943L;
            fArr2[1] = this.f942K;
            k(fArr4, this.f954X, fArr2);
            fArr2[0] = this.f943L;
            fArr2[1] = this.f944M;
            k(fArr5, this.f954X, fArr2);
            fArr2[0] = this.f941J;
            fArr2[1] = this.f944M;
            k(fArr6, this.f954X, fArr2);
            if (this.f955Y == null) {
                this.f955Y = new Rect();
            }
            this.f955Y.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f953W = false;
        }
        int i2 = -1;
        for (h hVar : this.f947P) {
            hVar.f933A = i2;
            i2 = hVar.b;
            hVar.l(this.f954X, hashSet, z2);
        }
    }
}
