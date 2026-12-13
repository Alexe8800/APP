package p025y;

import C0.D;
import C0.z;
import E0.a;
import android.util.Log;
import f0.b;
import f0.m;
import java.util.ArrayList;
import o0.l;
import p0.h;
import p019r.d;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1278a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f1280d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [f0.m] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public f(Object obj, String str, a aVar, int i2) {
        h.e(obj, "value");
        z.f("verificationMode", i2);
        this.f1278a = obj;
        this.b = str;
        this.f1279c = i2;
        String strB = g.b(obj, str);
        h.e(strB, "message");
        j jVar = new j(strB);
        StackTraceElement[] stackTrace = jVar.getStackTrace();
        h.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(("Requested element count " + length + " is less than zero.").toString());
        }
        ?? arrayList = m.b;
        if (length != 0) {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                if (length3 != 0) {
                    arrayList = length3 != 1 ? new ArrayList(new b(stackTrace, false)) : a.p(stackTrace[0]);
                }
            } else if (length == 1) {
                arrayList = a.p(stackTrace[length2 - 1]);
            } else {
                arrayList = new ArrayList(length);
                for (int i3 = length2 - length; i3 < length2; i3++) {
                    arrayList.add(stackTrace[i3]);
                }
            }
        }
        jVar.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        this.f1280d = jVar;
    }

    @Override // p025y.g
    public final Object a() throws j {
        int iA = d.a(this.f1279c);
        if (iA == 0) {
            throw this.f1280d;
        }
        if (iA != 1) {
            if (iA == 2) {
                return null;
            }
            throw new D();
        }
        String strB = g.b(this.f1278a, this.b);
        h.e(strB, "message");
        Log.d("f", strB);
        return null;
    }

    @Override // p025y.g
    public final g d(String str, l lVar) {
        return this;
    }
}
