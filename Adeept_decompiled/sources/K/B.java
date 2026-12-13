package K;

import android.util.Log;
import android.view.KeyEvent;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class B implements E {
    public final U.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f192c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D0.i f194e;

    public B(U.f fVar) {
        HashMap map = new HashMap();
        this.f193d = map;
        this.f194e = new D0.i();
        this.b = fVar;
        G g2 = K.f202a;
        J j2 = new J();
        j2.f201a = false;
        J j3 = new J[]{j2}[0];
        j3.getClass();
        map.put(4294967556L, j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // K.E
    public final void a(final KeyEvent keyEvent, C c2) {
        Long lValueOf;
        boolean z2;
        int i2;
        String str;
        int i3;
        J j2;
        long j3;
        HashMap map;
        HashMap map2;
        int i4;
        if (keyEvent.getScanCode() == 0 && keyEvent.getKeyCode() == 0) {
            j3 = 0;
        } else {
            long scanCode = keyEvent.getScanCode();
            if (scanCode == 0) {
                lValueOf = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            } else {
                lValueOf = (Long) K.f202a.get(Long.valueOf(scanCode));
                if (lValueOf == null) {
                    lValueOf = Long.valueOf((((long) keyEvent.getScanCode()) & 4294967295L) | 73014444032L);
                }
            }
            Long l2 = lValueOf;
            Long lValueOf2 = (Long) K.b.get(Long.valueOf(keyEvent.getKeyCode()));
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf((((long) keyEvent.getKeyCode()) & 4294967295L) | 73014444032L);
            }
            Long l3 = lValueOf2;
            ArrayList arrayList = new ArrayList();
            I[] iArr = K.f203c;
            int length = iArr.length;
            int i5 = 0;
            while (true) {
                HashMap map3 = this.f192c;
                if (i5 >= length) {
                    HashMap map4 = map3;
                    HashMap map5 = this.f193d;
                    for (J j4 : map5.values()) {
                        int metaState = keyEvent.getMetaState();
                        j4.getClass();
                        boolean z3 = (metaState & 1048576) != 0;
                        if (4294967556L == l3.longValue() || j4.f201a == z3) {
                            map = map4;
                        } else {
                            HashMap map6 = map4;
                            boolean zContainsKey = map6.containsKey(458809L);
                            boolean z4 = !zContainsKey;
                            if (!zContainsKey) {
                                j4.f201a = !j4.f201a;
                            }
                            map = map6;
                            c(z4, 4294967556L, 458809L, keyEvent.getEventTime());
                            if (zContainsKey) {
                                j4.f201a = !j4.f201a;
                            }
                            c(zContainsKey, 4294967556L, 458809L, keyEvent.getEventTime());
                        }
                        map4 = map;
                    }
                    HashMap map7 = map4;
                    int action = keyEvent.getAction();
                    if (action != 0) {
                        z2 = action != 1;
                        j3 = 0;
                        break;
                    }
                    Long l4 = (Long) map7.get(l2);
                    if (!z2) {
                        if (l4 != null) {
                            i2 = 1;
                            str = null;
                            i3 = 2;
                        }
                        j3 = 0;
                        break;
                    }
                    if (l4 == null) {
                        i3 = 1;
                    } else if (keyEvent.getRepeatCount() > 0) {
                        i3 = 3;
                    } else {
                        c(false, l4, l2, keyEvent.getEventTime());
                        i3 = 1;
                    }
                    char cCharValue = this.f194e.a(keyEvent.getUnicodeChar()).charValue();
                    str = cCharValue != 0 ? "" + cCharValue : null;
                    i2 = 1;
                    if (i3 != 3) {
                        d(l2, z2 ? l3 : null);
                    }
                    if (i3 == i2 && (j2 = (J) map5.get(l3)) != null) {
                        j2.f201a = (j2.f201a ? 1 : 0) ^ i2;
                    }
                    x xVar = new x();
                    int source = keyEvent.getSource();
                    if (source == 513) {
                        xVar.f271f = 2;
                    } else if (source == 1025) {
                        xVar.f271f = 3;
                    } else if (source == 16777232) {
                        xVar.f271f = 4;
                    } else if (source != 33554433) {
                        xVar.f271f = 1;
                    } else {
                        xVar.f271f = 5;
                    }
                    xVar.f267a = keyEvent.getEventTime();
                    xVar.b = i3;
                    xVar.f269d = l3.longValue();
                    xVar.f268c = l2.longValue();
                    xVar.f272g = str;
                    xVar.f270e = false;
                    b(xVar, c2);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                I i6 = iArr[i5];
                boolean z5 = (keyEvent.getMetaState() & i6.f200a) != 0;
                long jLongValue = l3.longValue();
                final long jLongValue2 = l2.longValue();
                H[] hArr = i6.b;
                boolean[] zArr = new boolean[2];
                Boolean[] boolArr = new Boolean[2];
                int i7 = 0;
                boolean z6 = false;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    final H h2 = hArr[i7];
                    H[] hArr2 = hArr;
                    boolean zContainsKey2 = map3.containsKey(Long.valueOf(h2.f199a));
                    zArr[i7] = zContainsKey2;
                    Boolean[] boolArr2 = boolArr;
                    if (h2.b == jLongValue) {
                        boolean z7 = keyEvent.getRepeatCount() > 0;
                        int action2 = keyEvent.getAction();
                        if (action2 == 0) {
                            i4 = z7 ? 3 : 1;
                        } else {
                            if (action2 != 1) {
                                throw new AssertionError("Unexpected event type");
                            }
                            i4 = 2;
                        }
                        int iA = p019r.d.a(i4);
                        if (iA != 0) {
                            if (iA == 1) {
                                boolArr2[i7] = Boolean.valueOf(zArr[i7]);
                            } else if (iA == 2) {
                                if (!z5) {
                                    arrayList.add(new A(this, h2, keyEvent, 0));
                                }
                                boolArr2[i7] = Boolean.valueOf(zArr[i7]);
                            }
                            zArr = zArr;
                            i5 = i5;
                            map2 = map3;
                        } else {
                            boolArr2[i7] = Boolean.FALSE;
                            if (!z5) {
                                map2 = map3;
                                arrayList.add(new Runnable() { // from class: K.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        B b = this.b;
                                        b.getClass();
                                        b.c(false, Long.valueOf(h2.b), Long.valueOf(jLongValue2), keyEvent.getEventTime());
                                    }
                                });
                            }
                            z6 = true;
                        }
                        map2 = map3;
                        z6 = true;
                    } else {
                        zArr = zArr;
                        i5 = i5;
                        map2 = map3;
                        z6 = z6 || zContainsKey2;
                    }
                    i7++;
                    zArr = zArr;
                    hArr = hArr2;
                    boolArr = boolArr2;
                    i5 = i5;
                    map3 = map2;
                }
                boolean[] zArr2 = zArr;
                H[] hArr3 = hArr;
                int i9 = i5;
                Boolean[] boolArr3 = boolArr;
                if (z5) {
                    for (int i10 = 0; i10 < 2; i10++) {
                        if (boolArr3[i10] == null) {
                            if (z6) {
                                boolArr3[i10] = Boolean.valueOf(zArr2[i10]);
                            } else {
                                boolArr3[i10] = Boolean.TRUE;
                                z6 = true;
                            }
                        }
                    }
                    if (!z6) {
                        boolArr3[0] = Boolean.TRUE;
                    }
                } else {
                    for (int i11 = 0; i11 < 2; i11++) {
                        if (boolArr3[i11] == null) {
                            boolArr3[i11] = Boolean.FALSE;
                        }
                    }
                }
                for (int i12 = 0; i12 < 2; i12++) {
                    if (zArr2[i12] != boolArr3[i12].booleanValue()) {
                        H h3 = hArr3[i12];
                        c(boolArr3[i12].booleanValue(), Long.valueOf(h3.b), Long.valueOf(h3.f199a), keyEvent.getEventTime());
                    }
                }
                i5 = i9 + 1;
            }
        }
        c(true, Long.valueOf(j3), Long.valueOf(j3), 0L);
        c2.a(true);
    }

    public final void b(x xVar, final C c2) {
        long j2;
        long j3;
        byte[] bytes = null;
        U.e eVar = c2 == null ? null : new U.e() { // from class: K.y
            @Override // U.e
            public final void a(ByteBuffer byteBuffer) {
                Boolean boolValueOf = Boolean.FALSE;
                if (byteBuffer != null) {
                    byteBuffer.rewind();
                    if (byteBuffer.capacity() != 0) {
                        boolValueOf = Boolean.valueOf(byteBuffer.get() != 0);
                    }
                } else {
                    Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                }
                c2.a(boolValueOf.booleanValue());
            }
        };
        try {
            String str = xVar.f272g;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
            }
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + 56);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocateDirect.putLong(length);
            byteBufferAllocateDirect.putLong(xVar.f267a);
            int i2 = xVar.b;
            if (i2 == 1) {
                j2 = 0;
            } else if (i2 == 2) {
                j2 = 1;
            } else {
                if (i2 != 3) {
                    throw null;
                }
                j2 = 2;
            }
            byteBufferAllocateDirect.putLong(j2);
            byteBufferAllocateDirect.putLong(xVar.f268c);
            byteBufferAllocateDirect.putLong(xVar.f269d);
            byteBufferAllocateDirect.putLong(xVar.f270e ? 1L : 0L);
            int i3 = xVar.f271f;
            if (i3 == 1) {
                j3 = 0;
            } else if (i3 == 2) {
                j3 = 1;
            } else if (i3 == 3) {
                j3 = 2;
            } else if (i3 == 4) {
                j3 = 3;
            } else {
                if (i3 != 5) {
                    throw null;
                }
                j3 = 4;
            }
            byteBufferAllocateDirect.putLong(j3);
            if (bytes != null) {
                byteBufferAllocateDirect.put(bytes);
            }
            this.b.a("flutter/keydata", byteBufferAllocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    public final void c(boolean z2, Long l2, Long l3, long j2) {
        x xVar = new x();
        xVar.f267a = j2;
        xVar.b = z2 ? 1 : 2;
        xVar.f269d = l2.longValue();
        xVar.f268c = l3.longValue();
        xVar.f272g = null;
        xVar.f270e = true;
        xVar.f271f = 1;
        if (l3.longValue() != 0 && l2.longValue() != 0) {
            if (!z2) {
                l2 = null;
            }
            d(l3, l2);
        }
        b(xVar, null);
    }

    public final void d(Long l2, Long l3) {
        HashMap map = this.f192c;
        if (l3 != null) {
            if (((Long) map.put(l2, l3)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) map.remove(l2)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}
