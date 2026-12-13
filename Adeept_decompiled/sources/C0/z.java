package C0;

import C0.x;
import K.AbstractActivityC0009f;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class z {
    public static int a(String str) throws NoSuchFieldException {
        String str2;
        for (int i2 : p019r.d.b(2)) {
            if (i2 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i2 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i2;
            }
        }
        throw new NoSuchFieldException("No such Brightness: " + str);
    }

    public static int b(String str) throws NoSuchFieldException {
        for (int i2 : p019r.d.b(5)) {
            String str2 = null;
            if (i2 != 1) {
                if (i2 == 2) {
                    str2 = "HapticFeedbackType.lightImpact";
                } else if (i2 == 3) {
                    str2 = "HapticFeedbackType.mediumImpact";
                } else if (i2 == 4) {
                    str2 = "HapticFeedbackType.heavyImpact";
                } else {
                    if (i2 != 5) {
                        throw null;
                    }
                    str2 = "HapticFeedbackType.selectionClick";
                }
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i2;
            }
        }
        throw new NoSuchFieldException("No such HapticFeedbackType: " + str);
    }

    public static int c(String str) throws NoSuchFieldException {
        String str2;
        for (int i2 : p019r.d.b(2)) {
            if (i2 == 1) {
                str2 = "SystemSoundType.click";
            } else {
                if (i2 != 2) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i2;
            }
        }
        throw new NoSuchFieldException("No such SoundType: " + str);
    }

    public static /* synthetic */ int d(int i2) {
        switch (i2) {
            case 1:
                return 1;
            case 2:
                return 2;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            default:
                throw null;
        }
    }

    public static /* synthetic */ void e(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void f(String str, int i2) {
        if (i2 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = p0.h.class.getName();
            int i3 = 0;
            while (!stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            while (stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            StackTraceElement stackTraceElement = stackTrace[i3];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            p0.h.f(nullPointerException, p0.h.class.getName());
            throw nullPointerException;
        }
    }

    public static void g(U.f fVar, final Z.i iVar) {
        H.a aVarC = fVar.c();
        Z.s sVar = Z.s.f486d;
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", sVar, aVarC);
        if (iVar != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: Z.o
                @Override // U.b
                public final void e(Object obj, A.a aVar2) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intentC;
                    switch (i2) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            u uVar = (u) arrayList2.get(0);
                            q qVar = (q) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            p pVar = new p(arrayList, aVar2, 0);
                            L.d dVar = iVar.f471c;
                            g gVar = (dVar == null || dVar.f296a == null) ? null : (g) dVar.f297c;
                            if (gVar == null) {
                                pVar.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar = uVar.b;
                                if (tVar != null) {
                                    gVar.f466j = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean zBooleanValue = nVar.f478a.booleanValue();
                                p003c.c cVar = p003c.c.f667a;
                                AbstractActivityC0009f abstractActivityC0009f = gVar.f459c;
                                if (zBooleanValue) {
                                    int i3 = p000a.a.i(nVar);
                                    boolean zBooleanValue2 = nVar.b.booleanValue();
                                    if (!gVar.l(qVar, null, pVar)) {
                                        g.a(pVar);
                                    } else {
                                        if (zBooleanValue2) {
                                            p003c.a aVar3 = new p003c.a(i3);
                                            x xVar = new x(26);
                                            xVar.f115c = cVar;
                                            intent2 = aVar3.C(abstractActivityC0009f, xVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0009f.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f488a.ordinal();
                                    if (iOrdinal == 0) {
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (gVar.k()) {
                                                a aVar4 = gVar.f462f;
                                                if (!aVar4.b()) {
                                                    aVar4.a(2345);
                                                }
                                            }
                                            gVar.i();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        boolean zBooleanValue3 = nVar.b.booleanValue();
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (zBooleanValue3) {
                                                p003c.f fVar2 = new p003c.f();
                                                x xVar2 = new x(26);
                                                xVar2.f115c = cVar;
                                                intent = fVar2.C(abstractActivityC0009f, xVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0009f.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            u uVar2 = (u) arrayList4.get(0);
                            w wVar = (w) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            p pVar2 = new p(arrayList3, aVar2, 1);
                            L.d dVar2 = iVar.f471c;
                            g gVar2 = (dVar2 == null || dVar2.f296a == null) ? null : (g) dVar2.f297c;
                            if (gVar2 == null) {
                                pVar2.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar2 = uVar2.b;
                                if (tVar2 != null) {
                                    gVar2.f466j = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                if (nVar2.f478a.booleanValue()) {
                                    pVar2.a(new RuntimeException("Multi-video selection is not implemented"));
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f488a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            if (gVar2.k()) {
                                                a aVar5 = gVar2.f462f;
                                                if (!aVar5.b()) {
                                                    aVar5.a(2355);
                                                }
                                            }
                                            gVar2.j();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        boolean zBooleanValue4 = nVar2.b.booleanValue();
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            AbstractActivityC0009f abstractActivityC0009f2 = gVar2.f459c;
                                            if (zBooleanValue4) {
                                                p003c.f fVar3 = new p003c.f();
                                                p003c.d dVar3 = p003c.d.f668a;
                                                x xVar3 = new x(26);
                                                xVar3.f115c = dVar3;
                                                intent3 = fVar3.C(abstractActivityC0009f2, xVar3);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0009f2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            r rVar = (r) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            p pVar3 = new p(arrayList5, aVar2, 2);
                            L.d dVar4 = iVar.f471c;
                            g gVar3 = (dVar4 == null || dVar4.f296a == null) ? null : (g) dVar4.f297c;
                            if (gVar3 == null) {
                                pVar3.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!gVar3.l(rVar.f485a, null, pVar3)) {
                                g.a(pVar3);
                            } else {
                                boolean zBooleanValue5 = nVar3.b.booleanValue();
                                AbstractActivityC0009f abstractActivityC0009f3 = gVar3.f459c;
                                if (zBooleanValue5) {
                                    boolean zBooleanValue6 = nVar3.f478a.booleanValue();
                                    p003c.b bVar = p003c.b.f666a;
                                    if (zBooleanValue6) {
                                        p003c.a aVar6 = new p003c.a(p000a.a.i(nVar3));
                                        x xVar4 = new x(26);
                                        xVar4.f115c = bVar;
                                        intentC = aVar6.C(abstractActivityC0009f3, xVar4);
                                    } else {
                                        p003c.f fVar4 = new p003c.f();
                                        x xVar5 = new x(26);
                                        xVar5.f115c = bVar;
                                        intentC = fVar4.C(abstractActivityC0009f3, xVar5);
                                    }
                                } else {
                                    Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
                                    intent4.setType("*/*");
                                    intent4.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f478a);
                                    intentC = intent4;
                                }
                                abstractActivityC0009f3.startActivityForResult(intentC, 2347);
                            }
                            break;
                        default:
                            i iVar2 = iVar;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.c());
                            } catch (Throwable th) {
                                arrayList7 = E0.a.A(th);
                            }
                            aVar2.b(arrayList7);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", sVar, aVarC);
        if (iVar != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: Z.o
                @Override // U.b
                public final void e(Object obj, A.a aVar3) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intentC;
                    switch (i3) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            u uVar = (u) arrayList2.get(0);
                            q qVar = (q) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            p pVar = new p(arrayList, aVar3, 0);
                            L.d dVar = iVar.f471c;
                            g gVar = (dVar == null || dVar.f296a == null) ? null : (g) dVar.f297c;
                            if (gVar == null) {
                                pVar.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar = uVar.b;
                                if (tVar != null) {
                                    gVar.f466j = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean zBooleanValue = nVar.f478a.booleanValue();
                                p003c.c cVar = p003c.c.f667a;
                                AbstractActivityC0009f abstractActivityC0009f = gVar.f459c;
                                if (zBooleanValue) {
                                    int i4 = p000a.a.i(nVar);
                                    boolean zBooleanValue2 = nVar.b.booleanValue();
                                    if (!gVar.l(qVar, null, pVar)) {
                                        g.a(pVar);
                                    } else {
                                        if (zBooleanValue2) {
                                            p003c.a aVar4 = new p003c.a(i4);
                                            x xVar = new x(26);
                                            xVar.f115c = cVar;
                                            intent2 = aVar4.C(abstractActivityC0009f, xVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0009f.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f488a.ordinal();
                                    if (iOrdinal == 0) {
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (gVar.k()) {
                                                a aVar5 = gVar.f462f;
                                                if (!aVar5.b()) {
                                                    aVar5.a(2345);
                                                }
                                            }
                                            gVar.i();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        boolean zBooleanValue3 = nVar.b.booleanValue();
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (zBooleanValue3) {
                                                p003c.f fVar2 = new p003c.f();
                                                x xVar2 = new x(26);
                                                xVar2.f115c = cVar;
                                                intent = fVar2.C(abstractActivityC0009f, xVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0009f.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            u uVar2 = (u) arrayList4.get(0);
                            w wVar = (w) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            p pVar2 = new p(arrayList3, aVar3, 1);
                            L.d dVar2 = iVar.f471c;
                            g gVar2 = (dVar2 == null || dVar2.f296a == null) ? null : (g) dVar2.f297c;
                            if (gVar2 == null) {
                                pVar2.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar2 = uVar2.b;
                                if (tVar2 != null) {
                                    gVar2.f466j = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                if (nVar2.f478a.booleanValue()) {
                                    pVar2.a(new RuntimeException("Multi-video selection is not implemented"));
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f488a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            if (gVar2.k()) {
                                                a aVar6 = gVar2.f462f;
                                                if (!aVar6.b()) {
                                                    aVar6.a(2355);
                                                }
                                            }
                                            gVar2.j();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        boolean zBooleanValue4 = nVar2.b.booleanValue();
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            AbstractActivityC0009f abstractActivityC0009f2 = gVar2.f459c;
                                            if (zBooleanValue4) {
                                                p003c.f fVar3 = new p003c.f();
                                                p003c.d dVar3 = p003c.d.f668a;
                                                x xVar3 = new x(26);
                                                xVar3.f115c = dVar3;
                                                intent3 = fVar3.C(abstractActivityC0009f2, xVar3);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0009f2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            r rVar = (r) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            p pVar3 = new p(arrayList5, aVar3, 2);
                            L.d dVar4 = iVar.f471c;
                            g gVar3 = (dVar4 == null || dVar4.f296a == null) ? null : (g) dVar4.f297c;
                            if (gVar3 == null) {
                                pVar3.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!gVar3.l(rVar.f485a, null, pVar3)) {
                                g.a(pVar3);
                            } else {
                                boolean zBooleanValue5 = nVar3.b.booleanValue();
                                AbstractActivityC0009f abstractActivityC0009f3 = gVar3.f459c;
                                if (zBooleanValue5) {
                                    boolean zBooleanValue6 = nVar3.f478a.booleanValue();
                                    p003c.b bVar = p003c.b.f666a;
                                    if (zBooleanValue6) {
                                        p003c.a aVar7 = new p003c.a(p000a.a.i(nVar3));
                                        x xVar4 = new x(26);
                                        xVar4.f115c = bVar;
                                        intentC = aVar7.C(abstractActivityC0009f3, xVar4);
                                    } else {
                                        p003c.f fVar4 = new p003c.f();
                                        x xVar5 = new x(26);
                                        xVar5.f115c = bVar;
                                        intentC = fVar4.C(abstractActivityC0009f3, xVar5);
                                    }
                                } else {
                                    Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
                                    intent4.setType("*/*");
                                    intent4.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f478a);
                                    intentC = intent4;
                                }
                                abstractActivityC0009f3.startActivityForResult(intentC, 2347);
                            }
                            break;
                        default:
                            i iVar2 = iVar;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.c());
                            } catch (Throwable th) {
                                arrayList7 = E0.a.A(th);
                            }
                            aVar3.b(arrayList7);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", sVar, (H.a) null);
        if (iVar != null) {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: Z.o
                @Override // U.b
                public final void e(Object obj, A.a aVar4) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intentC;
                    switch (i4) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            u uVar = (u) arrayList2.get(0);
                            q qVar = (q) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            p pVar = new p(arrayList, aVar4, 0);
                            L.d dVar = iVar.f471c;
                            g gVar = (dVar == null || dVar.f296a == null) ? null : (g) dVar.f297c;
                            if (gVar == null) {
                                pVar.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar = uVar.b;
                                if (tVar != null) {
                                    gVar.f466j = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean zBooleanValue = nVar.f478a.booleanValue();
                                p003c.c cVar = p003c.c.f667a;
                                AbstractActivityC0009f abstractActivityC0009f = gVar.f459c;
                                if (zBooleanValue) {
                                    int i5 = p000a.a.i(nVar);
                                    boolean zBooleanValue2 = nVar.b.booleanValue();
                                    if (!gVar.l(qVar, null, pVar)) {
                                        g.a(pVar);
                                    } else {
                                        if (zBooleanValue2) {
                                            p003c.a aVar5 = new p003c.a(i5);
                                            x xVar = new x(26);
                                            xVar.f115c = cVar;
                                            intent2 = aVar5.C(abstractActivityC0009f, xVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0009f.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f488a.ordinal();
                                    if (iOrdinal == 0) {
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (gVar.k()) {
                                                a aVar6 = gVar.f462f;
                                                if (!aVar6.b()) {
                                                    aVar6.a(2345);
                                                }
                                            }
                                            gVar.i();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        boolean zBooleanValue3 = nVar.b.booleanValue();
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (zBooleanValue3) {
                                                p003c.f fVar2 = new p003c.f();
                                                x xVar2 = new x(26);
                                                xVar2.f115c = cVar;
                                                intent = fVar2.C(abstractActivityC0009f, xVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0009f.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            u uVar2 = (u) arrayList4.get(0);
                            w wVar = (w) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            p pVar2 = new p(arrayList3, aVar4, 1);
                            L.d dVar2 = iVar.f471c;
                            g gVar2 = (dVar2 == null || dVar2.f296a == null) ? null : (g) dVar2.f297c;
                            if (gVar2 == null) {
                                pVar2.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar2 = uVar2.b;
                                if (tVar2 != null) {
                                    gVar2.f466j = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                if (nVar2.f478a.booleanValue()) {
                                    pVar2.a(new RuntimeException("Multi-video selection is not implemented"));
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f488a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            if (gVar2.k()) {
                                                a aVar7 = gVar2.f462f;
                                                if (!aVar7.b()) {
                                                    aVar7.a(2355);
                                                }
                                            }
                                            gVar2.j();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        boolean zBooleanValue4 = nVar2.b.booleanValue();
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            AbstractActivityC0009f abstractActivityC0009f2 = gVar2.f459c;
                                            if (zBooleanValue4) {
                                                p003c.f fVar3 = new p003c.f();
                                                p003c.d dVar3 = p003c.d.f668a;
                                                x xVar3 = new x(26);
                                                xVar3.f115c = dVar3;
                                                intent3 = fVar3.C(abstractActivityC0009f2, xVar3);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0009f2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            r rVar = (r) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            p pVar3 = new p(arrayList5, aVar4, 2);
                            L.d dVar4 = iVar.f471c;
                            g gVar3 = (dVar4 == null || dVar4.f296a == null) ? null : (g) dVar4.f297c;
                            if (gVar3 == null) {
                                pVar3.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!gVar3.l(rVar.f485a, null, pVar3)) {
                                g.a(pVar3);
                            } else {
                                boolean zBooleanValue5 = nVar3.b.booleanValue();
                                AbstractActivityC0009f abstractActivityC0009f3 = gVar3.f459c;
                                if (zBooleanValue5) {
                                    boolean zBooleanValue6 = nVar3.f478a.booleanValue();
                                    p003c.b bVar = p003c.b.f666a;
                                    if (zBooleanValue6) {
                                        p003c.a aVar8 = new p003c.a(p000a.a.i(nVar3));
                                        x xVar4 = new x(26);
                                        xVar4.f115c = bVar;
                                        intentC = aVar8.C(abstractActivityC0009f3, xVar4);
                                    } else {
                                        p003c.f fVar4 = new p003c.f();
                                        x xVar5 = new x(26);
                                        xVar5.f115c = bVar;
                                        intentC = fVar4.C(abstractActivityC0009f3, xVar5);
                                    }
                                } else {
                                    Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
                                    intent4.setType("*/*");
                                    intent4.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f478a);
                                    intentC = intent4;
                                }
                                abstractActivityC0009f3.startActivityForResult(intentC, 2347);
                            }
                            break;
                        default:
                            i iVar2 = iVar;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.c());
                            } catch (Throwable th) {
                                arrayList7 = E0.a.A(th);
                            }
                            aVar4.b(arrayList7);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", sVar, aVarC);
        if (iVar == null) {
            aVar4.e(null);
        } else {
            final int i5 = 3;
            aVar4.e(new U.b() { // from class: Z.o
                @Override // U.b
                public final void e(Object obj, A.a aVar5) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intentC;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            u uVar = (u) arrayList2.get(0);
                            q qVar = (q) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            p pVar = new p(arrayList, aVar5, 0);
                            L.d dVar = iVar.f471c;
                            g gVar = (dVar == null || dVar.f296a == null) ? null : (g) dVar.f297c;
                            if (gVar == null) {
                                pVar.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar = uVar.b;
                                if (tVar != null) {
                                    gVar.f466j = tVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean zBooleanValue = nVar.f478a.booleanValue();
                                p003c.c cVar = p003c.c.f667a;
                                AbstractActivityC0009f abstractActivityC0009f = gVar.f459c;
                                if (zBooleanValue) {
                                    int i6 = p000a.a.i(nVar);
                                    boolean zBooleanValue2 = nVar.b.booleanValue();
                                    if (!gVar.l(qVar, null, pVar)) {
                                        g.a(pVar);
                                    } else {
                                        if (zBooleanValue2) {
                                            p003c.a aVar6 = new p003c.a(i6);
                                            x xVar = new x(26);
                                            xVar.f115c = cVar;
                                            intent2 = aVar6.C(abstractActivityC0009f, xVar);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0009f.startActivityForResult(intent2, 2346);
                                    }
                                    break;
                                } else {
                                    int iOrdinal = uVar.f488a.ordinal();
                                    if (iOrdinal == 0) {
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (gVar.k()) {
                                                a aVar7 = gVar.f462f;
                                                if (!aVar7.b()) {
                                                    aVar7.a(2345);
                                                }
                                            }
                                            gVar.i();
                                        }
                                        break;
                                    } else if (iOrdinal == 1) {
                                        boolean zBooleanValue3 = nVar.b.booleanValue();
                                        if (!gVar.l(qVar, null, pVar)) {
                                            g.a(pVar);
                                        } else {
                                            if (zBooleanValue3) {
                                                p003c.f fVar2 = new p003c.f();
                                                x xVar2 = new x(26);
                                                xVar2.f115c = cVar;
                                                intent = fVar2.C(abstractActivityC0009f, xVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0009f.startActivityForResult(intent, 2342);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            u uVar2 = (u) arrayList4.get(0);
                            w wVar = (w) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            p pVar2 = new p(arrayList3, aVar5, 1);
                            L.d dVar2 = iVar.f471c;
                            g gVar2 = (dVar2 == null || dVar2.f296a == null) ? null : (g) dVar2.f297c;
                            if (gVar2 == null) {
                                pVar2.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            } else {
                                t tVar2 = uVar2.b;
                                if (tVar2 != null) {
                                    gVar2.f466j = tVar2.ordinal() != 1 ? 1 : 2;
                                }
                                if (nVar2.f478a.booleanValue()) {
                                    pVar2.a(new RuntimeException("Multi-video selection is not implemented"));
                                    break;
                                } else {
                                    int iOrdinal2 = uVar2.f488a.ordinal();
                                    if (iOrdinal2 == 0) {
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            if (gVar2.k()) {
                                                a aVar8 = gVar2.f462f;
                                                if (!aVar8.b()) {
                                                    aVar8.a(2355);
                                                }
                                            }
                                            gVar2.j();
                                        }
                                        break;
                                    } else if (iOrdinal2 == 1) {
                                        boolean zBooleanValue4 = nVar2.b.booleanValue();
                                        if (!gVar2.l(null, wVar, pVar2)) {
                                            g.a(pVar2);
                                        } else {
                                            AbstractActivityC0009f abstractActivityC0009f2 = gVar2.f459c;
                                            if (zBooleanValue4) {
                                                p003c.f fVar3 = new p003c.f();
                                                p003c.d dVar3 = p003c.d.f668a;
                                                x xVar3 = new x(26);
                                                xVar3.f115c = dVar3;
                                                intent3 = fVar3.C(abstractActivityC0009f2, xVar3);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0009f2.startActivityForResult(intent3, 2352);
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            r rVar = (r) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            p pVar3 = new p(arrayList5, aVar5, 2);
                            L.d dVar4 = iVar.f471c;
                            g gVar3 = (dVar4 == null || dVar4.f296a == null) ? null : (g) dVar4.f297c;
                            if (gVar3 == null) {
                                pVar3.a(new m("no_activity", "image_picker plugin requires a foreground activity."));
                            } else if (!gVar3.l(rVar.f485a, null, pVar3)) {
                                g.a(pVar3);
                            } else {
                                boolean zBooleanValue5 = nVar3.b.booleanValue();
                                AbstractActivityC0009f abstractActivityC0009f3 = gVar3.f459c;
                                if (zBooleanValue5) {
                                    boolean zBooleanValue6 = nVar3.f478a.booleanValue();
                                    p003c.b bVar = p003c.b.f666a;
                                    if (zBooleanValue6) {
                                        p003c.a aVar9 = new p003c.a(p000a.a.i(nVar3));
                                        x xVar4 = new x(26);
                                        xVar4.f115c = bVar;
                                        intentC = aVar9.C(abstractActivityC0009f3, xVar4);
                                    } else {
                                        p003c.f fVar4 = new p003c.f();
                                        x xVar5 = new x(26);
                                        xVar5.f115c = bVar;
                                        intentC = fVar4.C(abstractActivityC0009f3, xVar5);
                                    }
                                } else {
                                    Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
                                    intent4.setType("*/*");
                                    intent4.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                    intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f478a);
                                    intentC = intent4;
                                }
                                abstractActivityC0009f3.startActivityForResult(intentC, 2347);
                            }
                            break;
                        default:
                            i iVar2 = iVar;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.c());
                            } catch (Throwable th) {
                                arrayList7 = E0.a.A(th);
                            }
                            aVar5.b(arrayList7);
                            break;
                    }
                }
            });
        }
    }

    public static void h(U.f fVar, final p001a0.d dVar) {
        H.a aVarC = fVar.c();
        p001a0.b bVar = p001a0.b.f495d;
        Q.a aVar = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", bVar, aVarC);
        if (dVar != null) {
            final int i2 = 0;
            aVar.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar2) {
                    switch (i2) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar2.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar2.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar2.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar2.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar2.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar2.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar2.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar.e(null);
        }
        Q.a aVar2 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", bVar, fVar.c());
        if (dVar != null) {
            final int i3 = 1;
            aVar2.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar3) {
                    switch (i3) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar3.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar3.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar3.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar3.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar3.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar3.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar3.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar2.e(null);
        }
        Q.a aVar3 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", bVar, fVar.c());
        if (dVar != null) {
            final int i4 = 2;
            aVar3.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar4) {
                    switch (i4) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar4.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar4.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar4.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar4.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar4.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar4.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar4.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar3.e(null);
        }
        Q.a aVar4 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", bVar, fVar.c());
        if (dVar != null) {
            final int i5 = 3;
            aVar4.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar5) {
                    switch (i5) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar5.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar5.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar5.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar5.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar5.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar5.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar5.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar4.e(null);
        }
        Q.a aVar5 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", bVar, fVar.c());
        if (dVar != null) {
            final int i6 = 4;
            aVar5.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar6) {
                    switch (i6) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar6.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar6.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar6.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar6.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar6.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar6.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar6.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar5.e(null);
        }
        Q.a aVar6 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", bVar, fVar.c());
        if (dVar != null) {
            final int i7 = 5;
            aVar6.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar7) {
                    switch (i7) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar7.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar7.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar7.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar7.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar7.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar7.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar7.b(arrayList8);
                            break;
                    }
                }
            });
        } else {
            aVar6.e(null);
        }
        Q.a aVar7 = new Q.a(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", bVar, fVar.c());
        if (dVar == null) {
            aVar7.e(null);
        } else {
            final int i8 = 6;
            aVar7.e(new U.b() { // from class: a0.a
                @Override // U.b
                public final void e(Object obj, A.a aVar8) {
                    switch (i8) {
                        case 0:
                            d dVar2 = dVar;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, dVar2.b.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = p000a.a.z(th);
                            }
                            aVar8.b(arrayList);
                            break;
                        case 1:
                            d dVar3 = dVar;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = dVar3.b;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(E0.a.m(context), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = p000a.a.z(th2);
                            }
                            aVar8.b(arrayList2);
                            break;
                        case 2:
                            d dVar4 = dVar;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = dVar4.b;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(E0.a.m(context2), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = p000a.a.z(th3);
                            }
                            aVar8.b(arrayList3);
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            d dVar5 = dVar;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, dVar5.b.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = p000a.a.z(th4);
                            }
                            aVar8.b(arrayList4);
                            break;
                        case 4:
                            d dVar6 = dVar;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = dVar6.b.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = p000a.a.z(th5);
                            }
                            aVar8.b(arrayList5);
                            break;
                        case 5:
                            d dVar7 = dVar;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                dVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : dVar7.b.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = p000a.a.z(th6);
                            }
                            aVar8.b(arrayList6);
                            break;
                        default:
                            d dVar8 = dVar;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, dVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = p000a.a.z(th7);
                            }
                            aVar8.b(arrayList8);
                            break;
                    }
                }
            });
        }
    }
}
