package C0;

import K.AbstractActivityC0009f;
import K.G;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x implements U.d, U.f, U.b, U.k {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f115c;

    public /* synthetic */ x(int i2) {
        this.b = i2;
    }

    public static boolean j(int i2) {
        return (48 <= i2 && i2 <= 57) || i2 == 35 || i2 == 42;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void k(A.a aVar, T.k kVar) {
        byte b;
        int i2;
        T.e eVarA;
        ClipDescription primaryClipDescription;
        A.a aVar2 = (A.a) this.f115c;
        if (((io.flutter.plugin.platform.m) aVar2.f3d) == null) {
            return;
        }
        String str = (String) aVar.f2c;
        try {
            boolean zHasMimeType = false;
            switch (str.hashCode()) {
                case -1501580720:
                    if (!str.equals("SystemNavigator.setFrameworkHandlesBack")) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case -931781241:
                    if (!str.equals("Share.invoke")) {
                        b = -1;
                    } else {
                        b = 14;
                    }
                    break;
                case -766342101:
                    if (!str.equals("SystemNavigator.pop")) {
                        b = -1;
                    } else {
                        b = 10;
                    }
                    break;
                case -720677196:
                    if (!str.equals("Clipboard.setData")) {
                        b = -1;
                    } else {
                        b = 12;
                    }
                    break;
                case -577225884:
                    if (!str.equals("SystemChrome.setSystemUIChangeListener")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case -548468504:
                    if (!str.equals("SystemChrome.setApplicationSwitcherDescription")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -247230243:
                    if (!str.equals("HapticFeedback.vibrate")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case -215273374:
                    if (!str.equals("SystemSound.play")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 241845679:
                    if (!str.equals("SystemChrome.restoreSystemUIOverlays")) {
                        b = -1;
                    } else {
                        b = 7;
                    }
                    break;
                case 875995648:
                    if (!str.equals("Clipboard.hasStrings")) {
                        b = -1;
                    } else {
                        b = 13;
                    }
                    break;
                case 1128339786:
                    if (!str.equals("SystemChrome.setEnabledSystemUIMode")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case 1390477857:
                    if (!str.equals("SystemChrome.setSystemUIOverlayStyle")) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case 1514180520:
                    if (!str.equals("Clipboard.getData")) {
                        b = -1;
                    } else {
                        b = 11;
                    }
                    break;
                case 1674312266:
                    if (!str.equals("SystemChrome.setEnabledSystemUIOverlays")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 2119655719:
                    if (!str.equals("SystemChrome.setPreferredOrientations")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            Object obj = aVar.f3d;
            switch (b) {
                case 0:
                    try {
                        int iC = z.c((String) obj);
                        io.flutter.plugin.platform.f fVar = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a;
                        if (iC == 1) {
                            fVar.f841a.getWindow().getDecorView().playSoundEffect(0);
                        } else {
                            fVar.getClass();
                        }
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException e2) {
                        kVar.a("error", e2.getMessage(), null);
                        return;
                    }
                case 1:
                    try {
                        ((io.flutter.plugin.platform.m) aVar2.f3d).l(z.b((String) obj));
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException e3) {
                        kVar.a("error", e3.getMessage(), null);
                        return;
                    }
                case 2:
                    try {
                        ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).f841a.setRequestedOrientation(A.a.c(aVar2, (JSONArray) obj));
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e4) {
                        kVar.a("error", e4.getMessage(), null);
                        return;
                    }
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i3 = jSONObject.getInt("primaryColor");
                        if (i3 != 0) {
                            i3 |= -16777216;
                        }
                        String string = jSONObject.getString("label");
                        io.flutter.plugin.platform.m mVar = (io.flutter.plugin.platform.m) aVar2.f3d;
                        int i4 = Build.VERSION.SDK_INT;
                        AbstractActivityC0009f abstractActivityC0009f = ((io.flutter.plugin.platform.f) mVar.f857a).f841a;
                        if (i4 < 28) {
                            abstractActivityC0009f.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i3));
                        } else {
                            abstractActivityC0009f.setTaskDescription(B.p.c(string, i3));
                        }
                        kVar.c(null);
                        return;
                    } catch (JSONException e5) {
                        kVar.a("error", e5.getMessage(), null);
                        return;
                    }
                case 4:
                    try {
                        ((io.flutter.plugin.platform.m) aVar2.f3d).k(A.a.e(aVar2, (JSONArray) obj));
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e6) {
                        kVar.a("error", e6.getMessage(), null);
                        return;
                    }
                case 5:
                    try {
                        int iG = A.a.g(aVar2, (String) obj);
                        io.flutter.plugin.platform.f fVar2 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a;
                        fVar2.getClass();
                        if (iG == 1) {
                            i2 = 1798;
                        } else if (iG == 2) {
                            i2 = 3846;
                        } else {
                            if (iG != 3) {
                                if (iG == 4 && Build.VERSION.SDK_INT >= 29) {
                                    i2 = 1792;
                                }
                                kVar.c(null);
                                return;
                            }
                            i2 = 5894;
                        }
                        fVar2.f844e = i2;
                        fVar2.b();
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e7) {
                        kVar.a("error", e7.getMessage(), null);
                        return;
                    }
                case 6:
                    io.flutter.plugin.platform.f fVar3 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a;
                    View decorView = fVar3.f841a.getWindow().getDecorView();
                    decorView.setOnSystemUiVisibilityChangeListener(new io.flutter.plugin.platform.e(fVar3, decorView));
                    kVar.c(null);
                    return;
                case 7:
                    ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).b();
                    kVar.c(null);
                    return;
                case 8:
                    try {
                        ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).a(A.a.h(aVar2, (JSONObject) obj));
                        kVar.c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e8) {
                        kVar.a("error", e8.getMessage(), null);
                        return;
                    }
                case 9:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    AbstractActivityC0009f abstractActivityC0009f2 = ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).f842c;
                    if (abstractActivityC0009f2 != null) {
                        abstractActivityC0009f2.h(zBooleanValue);
                    }
                    kVar.c(null);
                    return;
                case 10:
                    io.flutter.plugin.platform.f fVar4 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a;
                    AbstractActivityC0009f abstractActivityC0009f3 = fVar4.f842c;
                    fVar4.f841a.finish();
                    kVar.c(null);
                    return;
                case 11:
                    String str2 = (String) obj;
                    if (str2 != null) {
                        try {
                            eVarA = T.e.a(str2);
                        } catch (NoSuchFieldException unused) {
                            kVar.a("error", "No such clipboard content format: ".concat(str2), null);
                            eVarA = null;
                        }
                        break;
                    } else {
                        eVarA = null;
                    }
                    CharSequence charSequenceF = ((io.flutter.plugin.platform.m) aVar2.f3d).f(eVarA);
                    if (charSequenceF == null) {
                        kVar.c(null);
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("text", charSequenceF);
                    kVar.c(jSONObject2);
                    return;
                case 12:
                    ((ClipboardManager) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).f841a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj).getString("text")));
                    kVar.c(null);
                    return;
                case 13:
                    ClipboardManager clipboardManager = (ClipboardManager) ((io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a).f841a.getSystemService("clipboard");
                    if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("value", zHasMimeType);
                    kVar.c(jSONObject3);
                    return;
                case 14:
                    io.flutter.plugin.platform.f fVar5 = (io.flutter.plugin.platform.f) ((io.flutter.plugin.platform.m) aVar2.f3d).f857a;
                    fVar5.getClass();
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", (String) obj);
                    fVar5.f841a.startActivity(Intent.createChooser(intent, null));
                    kVar.c(null);
                    return;
                default:
                    kVar.b();
                    return;
            }
        } catch (JSONException e9) {
            kVar.a("error", "JSON error: " + e9.getMessage(), null);
        }
        kVar.a("error", "JSON error: " + e9.getMessage(), null);
    }

    @Override // U.f
    public void a(String str, ByteBuffer byteBuffer, U.e eVar) {
        ((M.j) this.f115c).a(str, byteBuffer, eVar);
    }

    @Override // U.f
    public void b(String str, U.d dVar, H.a aVar) {
        ((M.j) this.f115c).b(str, dVar, aVar);
    }

    @Override // U.f
    public H.a c() {
        return ((M.j) this.f115c).e(new U.i());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:143:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:219:0x046c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // U.k
    public void d(A.a aVar, T.k kVar) {
        Bundle bundle;
        char c2 = 0;
        z = false;
        boolean z2 = false;
        c2 = 0;
        switch (this.b) {
            case 9:
                ((H.a) this.f115c).getClass();
                return;
            case 10:
            case 13:
            case 19:
            default:
                A.a aVar2 = (A.a) this.f115c;
                if (((x) aVar2.f3d) == null) {
                    return;
                }
                String str = (String) aVar.f2c;
                str.getClass();
                Object obj = aVar.f3d;
                switch (str) {
                    case "TextInput.setPlatformViewClient":
                        try {
                            JSONObject jSONObject = (JSONObject) obj;
                            int i2 = jSONObject.getInt("platformViewId");
                            boolean zOptBoolean = jSONObject.optBoolean("usesVirtualDisplay", false);
                            io.flutter.plugin.editing.k kVar2 = (io.flutter.plugin.editing.k) ((x) aVar2.f3d).f115c;
                            if (zOptBoolean) {
                                View view = kVar2.f818a;
                                view.requestFocus();
                                kVar2.f821e = new io.flutter.plugin.editing.j(3, i2);
                                kVar2.b.restartInput(view);
                                kVar2.f825i = false;
                            } else {
                                kVar2.getClass();
                                kVar2.f821e = new io.flutter.plugin.editing.j(4, i2);
                                kVar2.f826j = null;
                            }
                            kVar.c(null);
                            return;
                        } catch (JSONException e2) {
                            kVar.a("error", e2.getMessage(), null);
                            return;
                        }
                    case "TextInput.setEditingState":
                        try {
                            ((x) aVar2.f3d).n(T.q.a((JSONObject) obj));
                            kVar.c(null);
                            return;
                        } catch (JSONException e3) {
                            kVar.a("error", e3.getMessage(), null);
                            return;
                        }
                    case "TextInput.setClient":
                        try {
                            JSONArray jSONArray = (JSONArray) obj;
                            ((x) aVar2.f3d).l(jSONArray.getInt(0), T.o.a(jSONArray.getJSONObject(1)));
                            kVar.c(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e4) {
                            kVar.a("error", e4.getMessage(), null);
                            return;
                        }
                    case "TextInput.hide":
                        io.flutter.plugin.editing.k kVar3 = (io.flutter.plugin.editing.k) ((x) aVar2.f3d).f115c;
                        if (kVar3.f821e.f817a == 4) {
                            kVar3.d();
                        } else {
                            kVar3.d();
                            kVar3.b.hideSoftInputFromWindow(kVar3.f818a.getApplicationWindowToken(), 0);
                        }
                        kVar.c(null);
                        return;
                    case "TextInput.show":
                        io.flutter.plugin.editing.k kVar4 = (io.flutter.plugin.editing.k) ((x) aVar2.f3d).f115c;
                        View view2 = kVar4.f818a;
                        T.o oVar = kVar4.f822f;
                        InputMethodManager inputMethodManager = kVar4.b;
                        if (oVar == null || oVar.f425g.f431a != 11) {
                            view2.requestFocus();
                            inputMethodManager.showSoftInput(view2, 0);
                        } else {
                            kVar4.d();
                            inputMethodManager.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                        }
                        kVar.c(null);
                        return;
                    case "TextInput.sendAppPrivateCommand":
                        try {
                            JSONObject jSONObject2 = (JSONObject) obj;
                            String string = jSONObject2.getString("action");
                            String string2 = jSONObject2.getString("data");
                            if (string2 == null || string2.isEmpty()) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("data", string2);
                            }
                            io.flutter.plugin.editing.k kVar5 = (io.flutter.plugin.editing.k) ((x) aVar2.f3d).f115c;
                            kVar5.b.sendAppPrivateCommand(kVar5.f818a, string, bundle);
                            kVar.c(null);
                            return;
                        } catch (JSONException e5) {
                            kVar.a("error", e5.getMessage(), null);
                            return;
                        }
                    case "TextInput.setEditableSizeAndTransform":
                        try {
                            JSONObject jSONObject3 = (JSONObject) obj;
                            double d2 = jSONObject3.getDouble("width");
                            double d3 = jSONObject3.getDouble("height");
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                            double[] dArr = new double[16];
                            for (int i3 = 0; i3 < 16; i3++) {
                                dArr[i3] = jSONArray2.getDouble(i3);
                            }
                            ((x) aVar2.f3d).m(d2, d3, dArr);
                            kVar.c(null);
                            return;
                        } catch (JSONException e6) {
                            kVar.a("error", e6.getMessage(), null);
                            return;
                        }
                    case "TextInput.finishAutofillContext":
                        x xVar = (x) aVar2.f3d;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (Build.VERSION.SDK_INT >= 26) {
                            AutofillManager autofillManager = ((io.flutter.plugin.editing.k) xVar.f115c).f819c;
                            if (autofillManager != null) {
                                if (zBooleanValue) {
                                    autofillManager.commit();
                                } else {
                                    autofillManager.cancel();
                                }
                            }
                        } else {
                            xVar.getClass();
                        }
                        kVar.c(null);
                        return;
                    case "TextInput.clearClient":
                        io.flutter.plugin.editing.k kVar6 = (io.flutter.plugin.editing.k) ((x) aVar2.f3d).f115c;
                        if (kVar6.f821e.f817a != 3) {
                            kVar6.f824h.e(kVar6);
                            kVar6.d();
                            kVar6.f822f = null;
                            kVar6.e(null);
                            kVar6.f821e = new io.flutter.plugin.editing.j(1, 0);
                            kVar6.f828l = null;
                        }
                        kVar.c(null);
                        return;
                    case "TextInput.requestAutofill":
                        x xVar2 = (x) aVar2.f3d;
                        int i4 = Build.VERSION.SDK_INT;
                        io.flutter.plugin.editing.k kVar7 = (io.flutter.plugin.editing.k) xVar2.f115c;
                        if (i4 < 26) {
                            kVar7.getClass();
                        } else if (kVar7.f819c != null && kVar7.f823g != null) {
                            String str2 = (String) kVar7.f822f.f428j.f368a;
                            int[] iArr = new int[2];
                            View view3 = kVar7.f818a;
                            view3.getLocationOnScreen(iArr);
                            Rect rect = new Rect(kVar7.f828l);
                            rect.offset(iArr[0], iArr[1]);
                            kVar7.f819c.notifyViewEntered(view3, str2.hashCode(), rect);
                        }
                        kVar.c(null);
                        return;
                    default:
                        kVar.b();
                        return;
                }
            case 11:
                A.a aVar3 = (A.a) this.f115c;
                if (((x) aVar3.f3d) == null) {
                    return;
                }
                String str3 = (String) aVar.f2c;
                str3.getClass();
                if (!str3.equals("Localization.getStringResource")) {
                    kVar.b();
                    return;
                }
                JSONObject jSONObject4 = (JSONObject) aVar.f3d;
                try {
                    kVar.c(((x) aVar3.f3d).i(jSONObject4.getString("key"), jSONObject4.has("locale") ? jSONObject4.getString("locale") : null));
                    return;
                } catch (JSONException e7) {
                    kVar.a("error", e7.getMessage(), null);
                    return;
                }
            case 12:
                x xVar3 = (x) this.f115c;
                if (((x) xVar3.f115c) == null) {
                    return;
                }
                String str4 = (String) aVar.f2c;
                try {
                    if (str4.hashCode() == -1307105544 && str4.equals("activateSystemCursor")) {
                        try {
                            ((x) xVar3.f115c).h((String) ((HashMap) aVar.f3d).get("kind"));
                            kVar.c(Boolean.TRUE);
                        } catch (Exception e8) {
                            kVar.a("error", "Error when setting cursors: " + e8.getMessage(), null);
                        }
                    }
                    return;
                } catch (Exception e9) {
                    kVar.a("error", "Unhandled error: " + e9.getMessage(), null);
                    return;
                }
            case 14:
                k(aVar, kVar);
                return;
            case 15:
                A.a aVar4 = (A.a) this.f115c;
                if (((io.flutter.plugin.platform.m) aVar4.f3d) == null) {
                    return;
                }
                String str5 = (String) aVar.f2c;
                str5.getClass();
                Object obj2 = aVar.f3d;
                switch (str5) {
                    case "create":
                        Map map = (Map) obj2;
                        boolean z3 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
                        ByteBuffer byteBufferWrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
                        try {
                            if (z3) {
                                T.h hVar = new T.h(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 3, byteBufferWrap);
                                io.flutter.plugin.platform.n nVar = (io.flutter.plugin.platform.n) ((io.flutter.plugin.platform.m) aVar4.f3d).f857a;
                                nVar.getClass();
                                io.flutter.plugin.platform.n.d(19);
                                io.flutter.plugin.platform.n.a(nVar, hVar);
                                nVar.b(hVar, false);
                                io.flutter.plugin.platform.n.d(19);
                                kVar.c(null);
                                return;
                            }
                            if (map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue()) {
                                c2 = 1;
                            }
                            long jD = ((io.flutter.plugin.platform.m) aVar4.f3d).d(new T.h(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), c2 != 0 ? 2 : 1, byteBufferWrap));
                            if (jD != -2) {
                                kVar.c(Long.valueOf(jD));
                                return;
                            } else {
                                if (c2 == 0) {
                                    throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                                }
                                kVar.c(null);
                                return;
                            }
                        } catch (IllegalStateException e10) {
                            kVar.a("error", Log.getStackTraceString(e10), null);
                            return;
                        }
                    case "offset":
                        Map map2 = (Map) obj2;
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).g(((Integer) map2.get("id")).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e11) {
                            kVar.a("error", Log.getStackTraceString(e11), null);
                            return;
                        }
                    case "resize":
                        Map map3 = (Map) obj2;
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).i(new T.i(((Integer) map3.get("id")).intValue(), ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue()), new K.w(2, kVar));
                            return;
                        } catch (IllegalStateException e12) {
                            kVar.a("error", Log.getStackTraceString(e12), null);
                            return;
                        }
                    case "clearFocus":
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).c(((Integer) obj2).intValue());
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e13) {
                            kVar.a("error", Log.getStackTraceString(e13), null);
                            return;
                        }
                    case "synchronizeToNativeViewHierarchy":
                        try {
                            ((io.flutter.plugin.platform.n) ((io.flutter.plugin.platform.m) aVar4.f3d).f857a).f873q = ((Boolean) obj2).booleanValue();
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e14) {
                            kVar.a("error", Log.getStackTraceString(e14), null);
                            return;
                        }
                    case "touch":
                        List list = (List) obj2;
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).h(new T.j(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e15) {
                            kVar.a("error", Log.getStackTraceString(e15), null);
                            return;
                        }
                    case "setDirection":
                        Map map4 = (Map) obj2;
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).j(((Integer) map4.get("id")).intValue(), ((Integer) map4.get("direction")).intValue());
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e16) {
                            kVar.a("error", Log.getStackTraceString(e16), null);
                            return;
                        }
                    case "dispose":
                        try {
                            ((io.flutter.plugin.platform.m) aVar4.f3d).e(((Integer) ((Map) obj2).get("id")).intValue());
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e17) {
                            kVar.a("error", Log.getStackTraceString(e17), null);
                            return;
                        }
                    default:
                        kVar.b();
                        return;
                }
            case 16:
                A.a aVar5 = (A.a) this.f115c;
                if (((X.a) aVar5.f3d) == null) {
                    return;
                }
                String str6 = (String) aVar.f2c;
                Object obj3 = aVar.f3d;
                str6.getClass();
                if (str6.equals("ProcessText.processTextAction")) {
                    try {
                        ArrayList arrayList = (ArrayList) obj3;
                        ((X.a) aVar5.f3d).h((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), kVar);
                        return;
                    } catch (IllegalStateException e18) {
                        kVar.a("error", e18.getMessage(), null);
                        return;
                    }
                }
                if (!str6.equals("ProcessText.queryTextActions")) {
                    kVar.b();
                    return;
                }
                try {
                    kVar.c(((X.a) aVar5.f3d).i());
                    return;
                } catch (IllegalStateException e19) {
                    kVar.a("error", e19.getMessage(), null);
                    return;
                }
            case 17:
                String str7 = (String) aVar.f2c;
                str7.getClass();
                T.l lVar = (T.l) this.f115c;
                if (!str7.equals("get")) {
                    if (!str7.equals("put")) {
                        kVar.b();
                        return;
                    } else {
                        lVar.b = (byte[]) aVar.f3d;
                        kVar.c(null);
                        return;
                    }
                }
                lVar.f416f = true;
                if (lVar.f415e || !lVar.f412a) {
                    kVar.c(T.l.a(lVar.b));
                    return;
                } else {
                    lVar.f414d = kVar;
                    return;
                }
            case 18:
                x xVar4 = (x) this.f115c;
                if (((A.a) xVar4.f115c) == null) {
                    return;
                }
                String str8 = (String) aVar.f2c;
                str8.getClass();
                switch (str8) {
                    case "Scribe.isFeatureAvailable":
                        try {
                            A.a aVar6 = (A.a) xVar4.f115c;
                            if (Build.VERSION.SDK_INT < 34) {
                                aVar6.getClass();
                            } else if (((InputMethodManager) aVar6.f2c).isStylusHandwritingAvailable()) {
                                z2 = true;
                            }
                            kVar.c(Boolean.valueOf(z2));
                            return;
                        } catch (IllegalStateException e20) {
                            kVar.a("error", e20.getMessage(), null);
                            return;
                        }
                    case "Scribe.startStylusHandwriting":
                        if (Build.VERSION.SDK_INT < 33) {
                            kVar.a("error", "Requires API level 33 or higher.", null);
                            return;
                        }
                        try {
                            A.a aVar7 = (A.a) xVar4.f115c;
                            ((InputMethodManager) aVar7.f2c).startStylusHandwriting((View) aVar7.f3d);
                            kVar.c(null);
                            return;
                        } catch (IllegalStateException e21) {
                            kVar.a("error", e21.getMessage(), null);
                            return;
                        }
                    case "Scribe.isStylusHandwritingAvailable":
                        if (Build.VERSION.SDK_INT < 34) {
                            kVar.a("error", "Requires API level 34 or higher.", null);
                            return;
                        }
                        try {
                            kVar.c(Boolean.valueOf(((InputMethodManager) ((A.a) xVar4.f115c).f2c).isStylusHandwritingAvailable()));
                            return;
                        } catch (IllegalStateException e22) {
                            kVar.a("error", e22.getMessage(), null);
                            return;
                        }
                    default:
                        kVar.b();
                        return;
                }
            case 20:
                x xVar5 = (x) this.f115c;
                if (((io.flutter.plugin.editing.g) xVar5.f115c) == null) {
                    return;
                }
                String str9 = (String) aVar.f2c;
                Object obj4 = aVar.f3d;
                str9.getClass();
                if (!str9.equals("SpellCheck.initiateSpellCheck")) {
                    kVar.b();
                    return;
                }
                try {
                    ArrayList arrayList2 = (ArrayList) obj4;
                    ((io.flutter.plugin.editing.g) xVar5.f115c).a((String) arrayList2.get(0), (String) arrayList2.get(1), kVar);
                    return;
                } catch (IllegalStateException e23) {
                    kVar.a("error", e23.getMessage(), null);
                    return;
                }
        }
    }

    @Override // U.b
    public void e(Object obj, A.a aVar) {
        E.h hVar = (E.h) this.f115c;
        if (((io.flutter.view.b) hVar.f173c) == null) {
            aVar.b(null);
            return;
        }
        HashMap map = (HashMap) obj;
        String str = (String) map.get("type");
        HashMap map2 = (HashMap) map.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) map2.get("message");
                if (str2 != null) {
                    io.flutter.view.b bVar = (io.flutter.view.b) hVar.f173c;
                    if (Build.VERSION.SDK_INT < 28) {
                        io.flutter.view.k kVar = (io.flutter.view.k) bVar.f903a;
                        AccessibilityEvent accessibilityEventD = kVar.d(0, 32);
                        accessibilityEventD.getText().add(str2);
                        kVar.h(accessibilityEventD);
                    } else {
                        bVar.getClass();
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    ((io.flutter.view.k) ((io.flutter.view.b) hVar.f173c).f903a).f983a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    io.flutter.view.b bVar2 = (io.flutter.view.b) hVar.f173c;
                    ((io.flutter.view.k) bVar2.f903a).g(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    io.flutter.view.b bVar3 = (io.flutter.view.b) hVar.f173c;
                    ((io.flutter.view.k) bVar3.f903a).g(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    io.flutter.view.b bVar4 = (io.flutter.view.b) hVar.f173c;
                    ((io.flutter.view.k) bVar4.f903a).g(num3.intValue(), 2);
                    break;
                }
                break;
        }
        aVar.b(null);
    }

    @Override // U.d
    public void f(ByteBuffer byteBuffer, M.g gVar) {
        U.q.b.getClass();
        U.q.c(byteBuffer);
        ((M.b) this.f115c).getClass();
    }

    @Override // U.f
    public void g(String str, U.d dVar) {
        ((M.j) this.f115c).b(str, dVar, null);
    }

    public void h(String str) {
        A.a aVar = (A.a) this.f115c;
        W.a aVar2 = (W.a) aVar.f2c;
        if (A.a.f1f == null) {
            G g2 = new G();
            g2.put("alias", 1010);
            g2.put("allScroll", 1013);
            g2.put("basic", 1000);
            g2.put("cell", 1006);
            g2.put("click", 1002);
            g2.put("contextMenu", 1001);
            g2.put("copy", 1011);
            g2.put("forbidden", 1012);
            g2.put("grab", 1020);
            g2.put("grabbing", 1021);
            g2.put("help", 1003);
            g2.put("move", 1013);
            g2.put("none", 0);
            g2.put("noDrop", 1012);
            g2.put("precise", 1007);
            g2.put("text", 1008);
            g2.put("resizeColumn", 1014);
            g2.put("resizeDown", 1015);
            g2.put("resizeUpLeft", 1016);
            g2.put("resizeDownRight", 1017);
            g2.put("resizeLeft", 1014);
            g2.put("resizeLeftRight", 1014);
            g2.put("resizeRight", 1014);
            g2.put("resizeRow", 1015);
            g2.put("resizeUp", 1015);
            g2.put("resizeUpDown", 1015);
            g2.put("resizeUpLeft", 1017);
            g2.put("resizeUpRight", 1016);
            g2.put("resizeUpLeftDownRight", 1017);
            g2.put("resizeUpRightDownLeft", 1016);
            g2.put("verticalText", 1009);
            g2.put("wait", 1004);
            g2.put("zoomIn", 1018);
            g2.put("zoomOut", 1019);
            A.a.f1f = g2;
        }
        aVar2.setPointerIcon(PointerIcon.getSystemIcon(((K.t) ((W.a) aVar.f2c)).getContext(), ((Integer) A.a.f1f.getOrDefault(str, 1000)).intValue()));
    }

    public String i(String str, String str2) {
        V.a aVar = (V.a) this.f115c;
        Context contextCreateConfigurationContext = aVar.b;
        AbstractActivityC0009f abstractActivityC0009f = aVar.b;
        if (str2 != null) {
            Locale localeA = V.a.a(str2);
            Configuration configuration = new Configuration(abstractActivityC0009f.getResources().getConfiguration());
            configuration.setLocale(localeA);
            contextCreateConfigurationContext = abstractActivityC0009f.createConfigurationContext(configuration);
        }
        int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", abstractActivityC0009f.getPackageName());
        if (identifier != 0) {
            return contextCreateConfigurationContext.getResources().getString(identifier);
        }
        return null;
    }

    public void l(int i2, T.o oVar) {
        io.flutter.plugin.editing.k kVar = (io.flutter.plugin.editing.k) this.f115c;
        kVar.d();
        kVar.f822f = oVar;
        kVar.f821e = new io.flutter.plugin.editing.j(2, i2);
        kVar.f824h.e(kVar);
        Q.a aVar = oVar.f428j;
        kVar.f824h = new io.flutter.plugin.editing.f(aVar != null ? (T.q) aVar.f369c : null, kVar.f818a);
        kVar.e(oVar);
        kVar.f825i = true;
        if (kVar.f821e.f817a == 3) {
            kVar.f831o = false;
        }
        kVar.f828l = null;
        kVar.f824h.a(kVar);
    }

    public void m(double d2, double d3, double[] dArr) {
        io.flutter.plugin.editing.k kVar = (io.flutter.plugin.editing.k) this.f115c;
        kVar.getClass();
        double[] dArr2 = new double[4];
        boolean z2 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d4 = dArr[12];
        double d5 = dArr[15];
        double d6 = d4 / d5;
        dArr2[1] = d6;
        dArr2[0] = d6;
        double d7 = dArr[13] / d5;
        dArr2[3] = d7;
        dArr2[2] = d7;
        io.flutter.plugin.editing.i iVar = new io.flutter.plugin.editing.i(z2, dArr, dArr2);
        iVar.a(d2, 0.0d);
        iVar.a(d2, d3);
        iVar.a(0.0d, d3);
        double d8 = kVar.f818a.getContext().getResources().getDisplayMetrics().density;
        kVar.f828l = new Rect((int) (dArr2[0] * d8), (int) (dArr2[2] * d8), (int) Math.ceil(dArr2[1] * d8), (int) Math.ceil(dArr2[3] * d8));
    }

    public void n(T.q qVar) {
        T.q qVar2;
        int i2;
        int i3;
        io.flutter.plugin.editing.k kVar = (io.flutter.plugin.editing.k) this.f115c;
        View view = kVar.f818a;
        if (!kVar.f825i && (qVar2 = kVar.f830n) != null && (i2 = qVar2.f435d) >= 0 && (i3 = qVar2.f436e) > i2) {
            int i4 = i3 - i2;
            int i5 = qVar.f436e;
            int i6 = qVar.f435d;
            boolean z2 = true;
            if (i4 == i5 - i6) {
                int i7 = 0;
                while (true) {
                    if (i7 >= i4) {
                        z2 = false;
                        break;
                    } else if (qVar2.f433a.charAt(i7 + i2) != qVar.f433a.charAt(i7 + i6)) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            kVar.f825i = z2;
        }
        kVar.f830n = qVar;
        kVar.f824h.f(qVar);
        if (kVar.f825i) {
            kVar.b.restartInput(view);
            kVar.f825i = false;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "<" + ((String) this.f115c) + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x(int i2, Object obj) {
        this.b = i2;
        this.f115c = obj;
    }

    public x(M.b bVar, int i2) {
        this.b = i2;
        switch (i2) {
            case 19:
                new E.h(bVar, "flutter/scribe", U.i.f441a).k(new x(18, this));
                break;
            case 20:
            default:
                new E.h(bVar, "flutter/mousecursor", U.p.f444a).k(new x(12, this));
                break;
            case 21:
                new E.h(bVar, "flutter/spellcheck", U.p.f444a).k(new x(20, this));
                break;
        }
    }

    public x(U.f fVar) {
        this.b = 10;
        new E.h(fVar, "flutter/keyboard", U.p.f444a).k(new A.a(this));
    }
}
