package p002b0;

import U.n;
import U.o;
import java.nio.ByteBuffer;
import p0.h;

/* JADX INFO: renamed from: b0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0017b extends o {
    @Override // U.o
    public Object f(byte b, ByteBuffer byteBuffer) {
        h.e(byteBuffer, "buffer");
        int i2 = 0;
        if (b == -127) {
            Long l2 = (Long) e(byteBuffer);
            if (l2 == null) {
                return null;
            }
            int iLongValue = (int) l2.longValue();
            r.f650c.getClass();
            r[] rVarArrValues = r.values();
            int length = rVarArrValues.length;
            while (i2 < length) {
                r rVar = rVarArrValues[i2];
                if (rVar.b == iLongValue) {
                    return rVar;
                }
                i2++;
            }
            return null;
        }
        if (b != -126) {
            return super.f(b, byteBuffer);
        }
        Long l3 = (Long) e(byteBuffer);
        if (l3 == null) {
            return null;
        }
        int iLongValue2 = (int) l3.longValue();
        EnumC0025j.f631c.getClass();
        EnumC0025j[] enumC0025jArrValues = EnumC0025j.values();
        int length2 = enumC0025jArrValues.length;
        while (i2 < length2) {
            EnumC0025j enumC0025j = enumC0025jArrValues[i2];
            if (enumC0025j.b == iLongValue2) {
                return enumC0025j;
            }
            i2++;
        }
        return null;
    }

    @Override // U.o
    public void k(n nVar, Object obj) {
        if (obj instanceof r) {
            nVar.write(129);
            k(nVar, Integer.valueOf(((r) obj).b));
        } else if (!(obj instanceof EnumC0025j)) {
            super.k(nVar, obj);
        } else {
            nVar.write(130);
            k(nVar, Integer.valueOf(((EnumC0025j) obj).b));
        }
    }
}
