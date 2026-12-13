package Z;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s extends U.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f486d = new s();

    @Override // U.o
    public final Object f(byte b, ByteBuffer byteBuffer) {
        switch (b) {
            case -127:
                Object objE = e(byteBuffer);
                if (objE == null) {
                    return null;
                }
                return t.values()[((Long) objE).intValue()];
            case -126:
                Object objE2 = e(byteBuffer);
                if (objE2 == null) {
                    return null;
                }
                return v.values()[((Long) objE2).intValue()];
            case -125:
                Object objE3 = e(byteBuffer);
                if (objE3 == null) {
                    return null;
                }
                return l.values()[((Long) objE3).intValue()];
            case -124:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                n nVar = new n();
                Boolean bool = (Boolean) arrayList.get(0);
                if (bool == null) {
                    throw new IllegalStateException("Nonnull field \"allowMultiple\" is null.");
                }
                nVar.f478a = bool;
                Boolean bool2 = (Boolean) arrayList.get(1);
                if (bool2 == null) {
                    throw new IllegalStateException("Nonnull field \"usePhotoPicker\" is null.");
                }
                nVar.b = bool2;
                nVar.f479c = (Long) arrayList.get(2);
                return nVar;
            case -123:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                q qVar = new q();
                qVar.f483a = (Double) arrayList2.get(0);
                qVar.b = (Double) arrayList2.get(1);
                Long l2 = (Long) arrayList2.get(2);
                if (l2 == null) {
                    throw new IllegalStateException("Nonnull field \"quality\" is null.");
                }
                qVar.f484c = l2;
                return qVar;
            case -122:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                r rVar = new r();
                q qVar2 = (q) arrayList3.get(0);
                if (qVar2 == null) {
                    throw new IllegalStateException("Nonnull field \"imageSelectionOptions\" is null.");
                }
                rVar.f485a = qVar2;
                return rVar;
            case -121:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                w wVar = new w();
                wVar.f490a = (Long) arrayList4.get(0);
                return wVar;
            case -120:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                u uVar = new u();
                v vVar = (v) arrayList5.get(0);
                if (vVar == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                uVar.f488a = vVar;
                uVar.b = (t) arrayList5.get(1);
                return uVar;
            case -119:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                j jVar = new j();
                String str = (String) arrayList6.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"code\" is null.");
                }
                jVar.f472a = str;
                jVar.b = (String) arrayList6.get(1);
                return jVar;
            case -118:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                k kVar = new k();
                l lVar = (l) arrayList7.get(0);
                if (lVar == null) {
                    throw new IllegalStateException("Nonnull field \"type\" is null.");
                }
                kVar.f473a = lVar;
                kVar.b = (j) arrayList7.get(1);
                List list = (List) arrayList7.get(2);
                if (list == null) {
                    throw new IllegalStateException("Nonnull field \"paths\" is null.");
                }
                kVar.f474c = list;
                return kVar;
            default:
                return super.f(b, byteBuffer);
        }
    }

    @Override // U.o
    public final void k(U.n nVar, Object obj) {
        if (obj instanceof t) {
            nVar.write(129);
            k(nVar, obj != null ? Integer.valueOf(((t) obj).b) : null);
            return;
        }
        if (obj instanceof v) {
            nVar.write(130);
            k(nVar, obj != null ? Integer.valueOf(((v) obj).b) : null);
            return;
        }
        if (obj instanceof l) {
            nVar.write(131);
            k(nVar, obj != null ? Integer.valueOf(((l) obj).b) : null);
            return;
        }
        if (obj instanceof n) {
            nVar.write(132);
            n nVar2 = (n) obj;
            nVar2.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(nVar2.f478a);
            arrayList.add(nVar2.b);
            arrayList.add(nVar2.f479c);
            k(nVar, arrayList);
            return;
        }
        if (obj instanceof q) {
            nVar.write(133);
            q qVar = (q) obj;
            qVar.getClass();
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(qVar.f483a);
            arrayList2.add(qVar.b);
            arrayList2.add(qVar.f484c);
            k(nVar, arrayList2);
            return;
        }
        if (obj instanceof r) {
            nVar.write(134);
            r rVar = (r) obj;
            rVar.getClass();
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(rVar.f485a);
            k(nVar, arrayList3);
            return;
        }
        if (obj instanceof w) {
            nVar.write(135);
            w wVar = (w) obj;
            wVar.getClass();
            ArrayList arrayList4 = new ArrayList(1);
            arrayList4.add(wVar.f490a);
            k(nVar, arrayList4);
            return;
        }
        if (obj instanceof u) {
            nVar.write(136);
            u uVar = (u) obj;
            uVar.getClass();
            ArrayList arrayList5 = new ArrayList(2);
            arrayList5.add(uVar.f488a);
            arrayList5.add(uVar.b);
            k(nVar, arrayList5);
            return;
        }
        if (obj instanceof j) {
            nVar.write(137);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList6 = new ArrayList(2);
            arrayList6.add(jVar.f472a);
            arrayList6.add(jVar.b);
            k(nVar, arrayList6);
            return;
        }
        if (!(obj instanceof k)) {
            super.k(nVar, obj);
            return;
        }
        nVar.write(138);
        k kVar = (k) obj;
        kVar.getClass();
        ArrayList arrayList7 = new ArrayList(3);
        arrayList7.add(kVar.f473a);
        arrayList7.add(kVar.b);
        arrayList7.add(kVar.f474c);
        k(nVar, arrayList7);
    }
}
