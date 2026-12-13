package A;

import B.h;
import C0.x;
import C0.z;
import D0.i;
import K.B;
import K.C;
import K.E;
import K.G;
import K.w;
import O.b;
import O.e;
import T.f;
import T.g;
import T.m;
import U.c;
import U.d;
import U.j;
import U.k;
import U.l;
import U.p;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import com.outsource.robocontrol.R;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h, E, k, c, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f0e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static G f1f;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3d;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.b = i2;
        this.f3d = obj;
        this.f2c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0085 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[RETURN, SYNTHETIC] */
    public static int c(a aVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        int i2;
        String str;
        aVar.getClass();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            String string = jSONArray.getString(i5);
            int[] iArrB = p019r.d.b(4);
            int length = iArrB.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    throw new NoSuchFieldException("No such DeviceOrientation: " + string);
                }
                i2 = iArrB[i6];
                if (i2 == 1) {
                    str = "DeviceOrientation.portraitUp";
                } else if (i2 == 2) {
                    str = "DeviceOrientation.portraitDown";
                } else if (i2 == 3) {
                    str = "DeviceOrientation.landscapeLeft";
                } else {
                    if (i2 != 4) {
                        throw null;
                    }
                    str = "DeviceOrientation.landscapeRight";
                }
                if (str.equals(string)) {
                    break;
                }
                i6++;
            }
            int iA = p019r.d.a(i2);
            if (iA == 0) {
                i3 |= 1;
            } else if (iA == 1) {
                i3 |= 4;
            } else if (iA == 2) {
                i3 |= 2;
            } else if (iA == 3) {
                i3 |= 8;
            }
            if (i4 == 0) {
                i4 = i3;
            }
        }
        if (i3 == 0) {
            return -1;
        }
        switch (i3) {
            case 2:
                return 0;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 6:
            case 7:
            case 9:
            case 12:
            case 13:
            case 14:
                if (i4 == 2) {
                    return 0;
                }
                if (i4 != 4) {
                    if (i4 != 8) {
                        return 1;
                    }
                    return 8;
                }
                return 9;
            case 4:
                return 9;
            case 5:
                return 12;
            case 8:
                return 8;
            case 10:
                return 11;
            case 11:
                return 2;
            case 15:
                return 13;
            default:
                return 1;
        }
    }

    public static ArrayList e(a aVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        g gVar;
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string = jSONArray.getString(i2);
            g[] gVarArrValues = g.values();
            int length = gVarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    throw new NoSuchFieldException("No such SystemUiOverlay: " + string);
                }
                gVar = gVarArrValues[i3];
                if (gVar.b.equals(string)) {
                    break;
                }
                i3++;
            }
            int iOrdinal = gVar.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(g.f383c);
            } else if (iOrdinal == 1) {
                arrayList.add(g.f384d);
            }
        }
        return arrayList;
    }

    public static int g(a aVar, String str) throws NoSuchFieldException {
        String str2;
        aVar.getClass();
        for (int i2 : p019r.d.b(4)) {
            if (i2 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i2 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i2 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i2 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int iA = p019r.d.a(i2);
                if (iA == 0) {
                    return 1;
                }
                if (iA != 1) {
                    return iA != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException("No such SystemUiMode: " + str);
    }

    public static f h(a aVar, JSONObject jSONObject) {
        aVar.getClass();
        return new f(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? z.a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, !jSONObject.isNull("systemNavigationBarIconBrightness") ? z.a(jSONObject.getString("systemNavigationBarIconBrightness")) : 0, !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    public static HashMap j(String str, int i2, int i3, int i4, int i5) {
        HashMap map = new HashMap();
        map.put("text", str);
        map.put("selectionBase", Integer.valueOf(i2));
        map.put("selectionExtent", Integer.valueOf(i3));
        map.put("composingBase", Integer.valueOf(i4));
        map.put("composingExtent", Integer.valueOf(i5));
        return map;
    }

    @Override // K.E
    public void a(KeyEvent keyEvent, C c2) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            c2.a(false);
            return;
        }
        Character chA = ((i) this.f3d).a(keyEvent.getUnicodeChar());
        boolean z2 = action != 0;
        w wVar = new w(0, c2);
        T.c cVar = (T.c) this.f2c;
        HashMap map = new HashMap();
        map.put("type", z2 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chA.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        cVar.f372a.d(map, new w(1, wVar));
    }

    @Override // U.c
    public void b(Object obj) {
        switch (this.b) {
            case 9:
                E.h hVar = (E.h) this.f3d;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) hVar.f172a;
                m mVar = (m) this.f2c;
                concurrentLinkedQueue.remove(mVar);
                if (!((ConcurrentLinkedQueue) hVar.f172a).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(mVar.f418a));
                }
                break;
            default:
                ((M.g) this.f2c).a(((j) ((Q.a) ((a) this.f3d).f3d).f369c).b(obj));
                break;
        }
    }

    @Override // U.k
    public void d(a aVar, T.k kVar) {
        Toast toast;
        switch (this.b) {
            case 4:
                x xVar = (x) this.f3d;
                if (((E.h) xVar.f115c) != null) {
                    String str = (String) aVar.f2c;
                    str.getClass();
                    if (!str.equals("getKeyboardState")) {
                        kVar.b();
                    } else {
                        try {
                            this.f2c = Collections.unmodifiableMap(((B) ((E[]) ((E.h) xVar.f115c).f172a)[0]).f192c);
                        } catch (IllegalStateException e2) {
                            kVar.a("error", e2.getMessage(), null);
                        }
                        kVar.c((Map) this.f2c);
                    }
                } else {
                    kVar.c((Map) this.f2c);
                }
                break;
            default:
                p0.h.e(aVar, "call");
                String str2 = (String) aVar.f2c;
                if (p0.h.a(str2, "showToast")) {
                    String strValueOf = String.valueOf(aVar.i("msg"));
                    String strValueOf2 = String.valueOf(aVar.i("length"));
                    String strValueOf3 = String.valueOf(aVar.i("gravity"));
                    Number number = (Number) aVar.i("bgcolor");
                    Number number2 = (Number) aVar.i("textcolor");
                    Number number3 = (Number) aVar.i("fontSize");
                    String str3 = (String) aVar.i("fontAsset");
                    int i2 = strValueOf3.equals("top") ? 48 : strValueOf3.equals("center") ? 17 : 80;
                    boolean zEquals = strValueOf2.equals("long");
                    Context context = (Context) this.f2c;
                    if (number != null) {
                        Object systemService = context.getSystemService("layout_inflater");
                        p0.h.c(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.toast_custom, (ViewGroup) null);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.text);
                        textView.setText(strValueOf);
                        Drawable drawable = context.getDrawable(R.drawable.corner);
                        p0.h.b(drawable);
                        drawable.setColorFilter(number.intValue(), PorterDuff.Mode.SRC_IN);
                        textView.setBackground(drawable);
                        if (number3 != null) {
                            textView.setTextSize(number3.floatValue());
                        }
                        if (number2 != null) {
                            textView.setTextColor(number2.intValue());
                        }
                        Toast toast2 = new Toast(context);
                        this.f3d = toast2;
                        toast2.setDuration(zEquals ? 1 : 0);
                        if (str3 != null) {
                            AssetManager assets = context.getAssets();
                            p0.h.d(assets, "getAssets(...)");
                            String strB = ((e) E.h.f().f172a).b(str3);
                            p0.h.d(strB, "getLookupKeyForAsset(...)");
                            textView.setTypeface(Typeface.createFromAsset(assets, strB));
                        }
                        Toast toast3 = (Toast) this.f3d;
                        if (toast3 != null) {
                            toast3.setView(viewInflate);
                        }
                    } else {
                        Log.d("KARTHIK", "showToast: " + number + " " + number2 + " " + number3 + " " + str3);
                        Toast toastMakeText = Toast.makeText(context, strValueOf, zEquals ? 1 : 0);
                        this.f3d = toastMakeText;
                        if (Build.VERSION.SDK_INT < 30) {
                            View view = toastMakeText != null ? toastMakeText.getView() : null;
                            p0.h.b(view);
                            View viewFindViewById = view.findViewById(android.R.id.message);
                            p0.h.d(viewFindViewById, "findViewById(...)");
                            TextView textView2 = (TextView) viewFindViewById;
                            if (number3 != null) {
                                textView2.setTextSize(number3.floatValue());
                            }
                            if (number2 != null) {
                                textView2.setTextColor(number2.intValue());
                            }
                            if (str3 != null) {
                                AssetManager assets2 = context.getAssets();
                                p0.h.d(assets2, "getAssets(...)");
                                String strB2 = ((e) E.h.f().f172a).b(str3);
                                p0.h.d(strB2, "getLookupKeyForAsset(...)");
                                textView2.setTypeface(Typeface.createFromAsset(assets2, strB2));
                            }
                        }
                    }
                    try {
                        if (i2 == 17) {
                            Toast toast4 = (Toast) this.f3d;
                            if (toast4 != null) {
                                toast4.setGravity(i2, 0, 0);
                            }
                        } else if (i2 != 48) {
                            Toast toast5 = (Toast) this.f3d;
                            if (toast5 != null) {
                                toast5.setGravity(i2, 0, 100);
                            }
                        } else {
                            Toast toast6 = (Toast) this.f3d;
                            if (toast6 != null) {
                                toast6.setGravity(i2, 0, 100);
                            }
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    if (context instanceof Activity) {
                        p0.h.c(context, "null cannot be cast to non-null type android.app.Activity");
                        ((Activity) context).runOnUiThread(new b(2, this));
                    } else {
                        Toast toast7 = (Toast) this.f3d;
                        if (toast7 != null) {
                            toast7.show();
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 30 && (toast = (Toast) this.f3d) != null) {
                        toast.addCallback(new p006d0.b(this));
                    }
                    kVar.c(Boolean.TRUE);
                } else if (!p0.h.a(str2, "cancel")) {
                    kVar.b();
                } else {
                    Toast toast8 = (Toast) this.f3d;
                    if (toast8 != null) {
                        toast8.cancel();
                        this.f3d = null;
                    }
                    kVar.c(Boolean.TRUE);
                }
                break;
        }
    }

    @Override // U.d
    public void f(ByteBuffer byteBuffer, M.g gVar) {
        switch (this.b) {
            case 12:
                Q.a aVar = (Q.a) this.f3d;
                try {
                    ((U.b) this.f2c).e(((j) aVar.f369c).a(byteBuffer), new a(11, this, gVar));
                } catch (RuntimeException e2) {
                    Log.e("BasicMessageChannel#" + ((String) aVar.f368a), "Failed to handle message", e2);
                    gVar.a(null);
                    return;
                }
                break;
            default:
                E.h hVar = (E.h) this.f3d;
                try {
                    ((k) this.f2c).d(((l) hVar.f173c).e(byteBuffer), new T.k(1, this, gVar));
                } catch (RuntimeException e3) {
                    Log.e("MethodChannel#" + ((String) hVar.b), "Failed to handle method call", e3);
                    gVar.a(((l) hVar.f173c).a(e3.getMessage(), Log.getStackTraceString(e3)));
                }
                break;
        }
    }

    public Object i(String str) {
        Object obj = this.f3d;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        throw new ClassCastException();
    }

    public /* synthetic */ a(int i2, boolean z2) {
        this.b = i2;
    }

    public a(W.a aVar, x xVar) {
        this.b = 15;
        this.f2c = aVar;
        this.f3d = xVar;
        xVar.f115c = new x(24, this);
    }

    public a(T.c cVar) {
        this.b = 2;
        this.f3d = new i();
        this.f2c = cVar;
    }

    public a(x xVar) {
        this.b = 4;
        this.f3d = xVar;
        this.f2c = new HashMap();
    }

    public a(View view, InputMethodManager inputMethodManager, x xVar) {
        this.b = 17;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f3d = view;
        this.f2c = inputMethodManager;
        xVar.f115c = this;
    }

    public a(Object obj, String str) {
        this.b = 13;
        this.f2c = str;
        this.f3d = obj;
    }

    public a(B.b bVar) {
        this.b = 0;
        a aVar = new a(19);
        this.f2c = bVar;
        this.f3d = aVar;
    }

    public a(int i2) {
        this.b = i2;
        switch (i2) {
            case 19:
                this.f2c = new ReentrantLock();
                this.f3d = new LinkedHashMap();
                break;
            default:
                this.f2c = new LongSparseArray();
                this.f3d = new PriorityQueue();
                break;
        }
    }

    public a(M.b bVar, int i2) {
        this.b = i2;
        switch (i2) {
            case 6:
                x xVar = new x(14, this);
                E.h hVar = new E.h(bVar, "flutter/platform", U.i.f441a);
                this.f2c = hVar;
                hVar.k(xVar);
                break;
            case 7:
                x xVar2 = new x(15, this);
                E.h hVar2 = new E.h(bVar, "flutter/platform_views", p.f444a);
                this.f2c = hVar2;
                hVar2.k(xVar2);
                break;
            case 8:
            case 9:
            default:
                x xVar3 = new x(11, this);
                E.h hVar3 = new E.h(bVar, "flutter/localization", U.i.f441a);
                this.f2c = hVar3;
                hVar3.k(xVar3);
                break;
            case 10:
                x xVar4 = new x(22, this);
                E.h hVar4 = new E.h(bVar, "flutter/textinput", U.i.f441a);
                this.f2c = hVar4;
                hVar4.k(xVar4);
                break;
        }
    }

    public a(M.b bVar, PackageManager packageManager) {
        this.b = 8;
        x xVar = new x(16, this);
        this.f2c = packageManager;
        new E.h(bVar, "flutter/processtext", p.f444a).k(xVar);
    }
}
