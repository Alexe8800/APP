package io.flutter.view;

import C0.x;
import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f982z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f983a;
    public final E.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.n f986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public h f995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h f996o;
    public final ArrayList p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x f999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1000t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1001u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f1002v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f1003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f1004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final K.r f1005y;

    public k(View view, E.h hVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.n nVar) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f988g = new HashMap();
        this.f989h = new HashMap();
        this.f993l = 0;
        this.p = new ArrayList();
        this.f997q = 0;
        this.f998r = 0;
        this.f1000t = false;
        this.f1001u = false;
        this.f1002v = new b(this);
        c cVar = new c(this);
        this.f1003w = cVar;
        K.r rVar = new K.r(this, new Handler(), 1);
        this.f1005y = rVar;
        this.f983a = view;
        this.b = hVar;
        this.f984c = accessibilityManager;
        this.f987f = contentResolver;
        this.f985d = accessibilityViewEmbedder;
        this.f986e = nVar;
        cVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(cVar);
        d dVar = new d(this, accessibilityManager);
        this.f1004x = dVar;
        dVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(dVar);
        rVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, rVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            int i2 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i2 == Integer.MAX_VALUE || i2 < 300) {
                this.f993l &= -9;
            } else {
                this.f993l |= 8;
            }
            ((FlutterJNI) hVar.b).setAccessibilityFeatures(this.f993l);
        }
        nVar.f865h.f832a = this;
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f985d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f992k = recordFlutterId;
            this.f994m = null;
            return true;
        }
        if (eventType == 128) {
            this.f996o = null;
            return true;
        }
        if (eventType == 32768) {
            this.f991j = recordFlutterId;
            this.f990i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f992k = null;
        this.f991j = null;
        return true;
    }

    public final f b(int i2) {
        HashMap map = this.f989h;
        f fVar = (f) map.get(Integer.valueOf(i2));
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f();
        fVar2.f929c = -1;
        fVar2.b = i2;
        fVar2.f928a = 267386881 + i2;
        map.put(Integer.valueOf(i2), fVar2);
        return fVar2;
    }

    public final h c(int i2) {
        HashMap map = this.f988g;
        h hVar = (h) map.get(Integer.valueOf(i2));
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this);
        hVar2.b = i2;
        map.put(Integer.valueOf(i2), hVar2);
        return hVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        String str;
        int i3;
        int i4;
        int i5;
        i(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f985d;
        if (i2 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i2);
        }
        HashMap map = this.f988g;
        View view = this.f983a;
        if (i2 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            }
            return accessibilityNodeInfoObtain;
        }
        h hVar = (h) map.get(Integer.valueOf(i2));
        if (hVar == null) {
            return null;
        }
        int i6 = hVar.f963i;
        io.flutter.plugin.platform.n nVar = this.f986e;
        if (i6 != -1 && nVar.m(i6)) {
            View viewG = nVar.g(hVar.f963i);
            if (viewG == null) {
                return null;
            }
            return accessibilityViewEmbedder.getRootNode(viewG, hVar.b, hVar.f955Y);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i2);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 24) {
            accessibilityNodeInfoObtain2.setImportantForAccessibility((hVar.h(12) || (h.b(hVar) == null && hVar.f958d == 0)) ? false : true);
        }
        accessibilityNodeInfoObtain2.setViewIdResourceName("");
        String str2 = hVar.f969o;
        if (str2 != null) {
            accessibilityNodeInfoObtain2.setViewIdResourceName(str2);
        }
        accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoObtain2.setClassName("android.view.View");
        accessibilityNodeInfoObtain2.setSource(view, i2);
        accessibilityNodeInfoObtain2.setFocusable(hVar.j());
        h hVar2 = this.f994m;
        if (hVar2 != null) {
            accessibilityNodeInfoObtain2.setFocused(hVar2.b == i2);
        }
        h hVar3 = this.f990i;
        if (hVar3 != null) {
            accessibilityNodeInfoObtain2.setAccessibilityFocused(hVar3.b == i2);
        }
        if (hVar.h(5)) {
            accessibilityNodeInfoObtain2.setPassword(hVar.h(11));
            if (!hVar.h(21)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
            }
            accessibilityNodeInfoObtain2.setEditable(!hVar.h(21));
            int i8 = hVar.f961g;
            if (i8 != -1 && (i5 = hVar.f962h) != -1) {
                accessibilityNodeInfoObtain2.setTextSelection(i8, i5);
            }
            h hVar4 = this.f990i;
            if (hVar4 != null && hVar4.b == i2) {
                accessibilityNodeInfoObtain2.setLiveRegion(1);
            }
            if (h.a(hVar, e.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (h.a(hVar, e.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 = 1;
            }
            if (h.a(hVar, e.MOVE_CURSOR_FORWARD_BY_WORD)) {
                accessibilityNodeInfoObtain2.addAction(256);
                i4 |= 2;
            }
            if (h.a(hVar, e.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                accessibilityNodeInfoObtain2.addAction(512);
                i4 |= 2;
            }
            accessibilityNodeInfoObtain2.setMovementGranularities(i4);
            if (hVar.f959e >= 0) {
                String str3 = hVar.f971r;
                accessibilityNodeInfoObtain2.setMaxTextLength(((str3 == null ? 0 : str3.length()) - hVar.f960f) + hVar.f959e);
            }
        }
        if (h.a(hVar, e.SET_SELECTION)) {
            accessibilityNodeInfoObtain2.addAction(131072);
        }
        if (h.a(hVar, e.COPY)) {
            accessibilityNodeInfoObtain2.addAction(16384);
        }
        if (h.a(hVar, e.CUT)) {
            accessibilityNodeInfoObtain2.addAction(65536);
        }
        if (h.a(hVar, e.PASTE)) {
            accessibilityNodeInfoObtain2.addAction(32768);
        }
        if (h.a(hVar, e.SET_TEXT)) {
            accessibilityNodeInfoObtain2.addAction(2097152);
        }
        if (hVar.h(4) || hVar.h(23)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
        }
        if (hVar.h(15)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.ImageView");
        }
        if (h.a(hVar, e.DISMISS)) {
            accessibilityNodeInfoObtain2.setDismissable(true);
            accessibilityNodeInfoObtain2.addAction(1048576);
        }
        h hVar5 = hVar.f946O;
        if (hVar5 != null) {
            accessibilityNodeInfoObtain2.setParent(view, hVar5.b);
        } else {
            accessibilityNodeInfoObtain2.setParent(view);
        }
        int i9 = hVar.f933A;
        if (i9 != -1 && i7 >= 22) {
            accessibilityNodeInfoObtain2.setTraversalAfter(view, i9);
        }
        Rect rect = hVar.f955Y;
        h hVar6 = hVar.f946O;
        if (hVar6 != null) {
            Rect rect2 = hVar6.f955Y;
            Rect rect3 = new Rect(rect);
            rect3.offset(-rect2.left, -rect2.top);
            accessibilityNodeInfoObtain2.setBoundsInParent(rect3);
        } else {
            accessibilityNodeInfoObtain2.setBoundsInParent(rect);
        }
        Rect rect4 = new Rect(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect4.offset(iArr[0], iArr[1]);
        accessibilityNodeInfoObtain2.setBoundsInScreen(rect4);
        accessibilityNodeInfoObtain2.setVisibleToUser(true);
        accessibilityNodeInfoObtain2.setEnabled(!hVar.h(7) || hVar.h(8));
        if (h.a(hVar, e.TAP)) {
            if (hVar.S != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, hVar.S.f931e));
                accessibilityNodeInfoObtain2.setClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(16);
                accessibilityNodeInfoObtain2.setClickable(true);
            }
        } else if (hVar.h(24)) {
            accessibilityNodeInfoObtain2.addAction(16);
            accessibilityNodeInfoObtain2.setClickable(true);
        }
        if (h.a(hVar, e.LONG_PRESS)) {
            if (hVar.f950T != null) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, hVar.f950T.f931e));
                accessibilityNodeInfoObtain2.setLongClickable(true);
            } else {
                accessibilityNodeInfoObtain2.addAction(32);
                accessibilityNodeInfoObtain2.setLongClickable(true);
            }
        }
        e eVar = e.SCROLL_LEFT;
        boolean zA = h.a(hVar, eVar);
        e eVar2 = e.SCROLL_DOWN;
        e eVar3 = e.SCROLL_UP;
        e eVar4 = e.SCROLL_RIGHT;
        if (zA || h.a(hVar, eVar3) || h.a(hVar, eVar4) || h.a(hVar, eVar2)) {
            accessibilityNodeInfoObtain2.setScrollable(true);
            if (hVar.h(19)) {
                if (h.a(hVar, eVar) || h.a(hVar, eVar4)) {
                    if (j(hVar)) {
                        accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(0, hVar.f964j, false));
                    } else {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                    }
                } else if (j(hVar)) {
                    accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(hVar.f964j, 0, false));
                } else {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                }
            }
            if (h.a(hVar, eVar) || h.a(hVar, eVar3)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (h.a(hVar, eVar4) || h.a(hVar, eVar2)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        e eVar5 = e.INCREASE;
        boolean zA2 = h.a(hVar, eVar5);
        e eVar6 = e.DECREASE;
        if (zA2 || h.a(hVar, eVar6)) {
            accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
            if (h.a(hVar, eVar5)) {
                accessibilityNodeInfoObtain2.addAction(4096);
            }
            if (h.a(hVar, eVar6)) {
                accessibilityNodeInfoObtain2.addAction(8192);
            }
        }
        if (hVar.h(16)) {
            accessibilityNodeInfoObtain2.setLiveRegion(1);
        }
        if (hVar.h(5)) {
            accessibilityNodeInfoObtain2.setText(h.e(hVar.f971r, hVar.f972s));
            if (i7 >= 28) {
                CharSequence[] charSequenceArr = {h.e(hVar.p, hVar.f970q), h.e(hVar.f977x, hVar.f978y)};
                int i10 = 0;
                CharSequence charSequence = null;
                for (int i11 = 2; i10 < i11; i11 = 2) {
                    CharSequence charSequenceConcat = charSequenceArr[i10];
                    if (charSequenceConcat == null || charSequenceConcat.length() <= 0) {
                        i3 = 1;
                    } else {
                        if (charSequence == null || charSequence.length() == 0) {
                            i3 = 1;
                        } else {
                            i3 = 1;
                            charSequenceConcat = TextUtils.concat(charSequence, ", ", charSequenceConcat);
                        }
                        charSequence = charSequenceConcat;
                    }
                    i10 += i3;
                }
                accessibilityNodeInfoObtain2.setHintText(charSequence);
            }
        } else if (!hVar.h(12)) {
            CharSequence charSequenceB = h.b(hVar);
            if (i7 < 28 && hVar.f979z != null) {
                charSequenceB = ((Object) (charSequenceB != null ? charSequenceB : "")) + "\n" + hVar.f979z;
            }
            if (charSequenceB != null) {
                accessibilityNodeInfoObtain2.setContentDescription(charSequenceB);
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 28 && (str = hVar.f979z) != null) {
            accessibilityNodeInfoObtain2.setTooltipText(str);
        }
        boolean z2 = true;
        boolean zH = hVar.h(1);
        boolean zH2 = hVar.h(17);
        if (!zH && !zH2) {
            z2 = false;
        }
        accessibilityNodeInfoObtain2.setCheckable(z2);
        if (zH) {
            accessibilityNodeInfoObtain2.setChecked(hVar.h(2));
            if (hVar.h(9)) {
                accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
            } else {
                accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
            }
        } else if (zH2) {
            accessibilityNodeInfoObtain2.setChecked(hVar.h(18));
            accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
        }
        accessibilityNodeInfoObtain2.setSelected(hVar.h(3));
        if (i12 >= 28) {
            accessibilityNodeInfoObtain2.setHeading(hVar.h(10));
        }
        h hVar7 = this.f990i;
        if (hVar7 == null || hVar7.b != i2) {
            accessibilityNodeInfoObtain2.addAction(64);
        } else {
            accessibilityNodeInfoObtain2.addAction(128);
        }
        ArrayList<f> arrayList = hVar.f949R;
        if (arrayList != null) {
            for (f fVar : arrayList) {
                accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(fVar.f928a, fVar.f930d));
            }
        }
        for (h hVar8 : hVar.f947P) {
            if (!hVar8.h(14)) {
                int i13 = hVar8.f963i;
                if (i13 != -1) {
                    View viewG2 = nVar.g(i13);
                    if (!nVar.m(hVar8.f963i)) {
                        accessibilityNodeInfoObtain2.addChild(viewG2);
                    }
                }
                accessibilityNodeInfoObtain2.addChild(view, hVar8.b);
            }
        }
        return accessibilityNodeInfoObtain2;
    }

    public final AccessibilityEvent d(int i2, int i3) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        View view = this.f983a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i2);
        return accessibilityEventObtain;
    }

    public final boolean e(MotionEvent motionEvent, boolean z2) {
        h hVarI;
        if (!this.f984c.isTouchExplorationEnabled()) {
            return false;
        }
        HashMap map = this.f988g;
        if (map.isEmpty()) {
            return false;
        }
        h hVarI2 = ((h) map.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z2);
        if (hVarI2 != null && hVarI2.f963i != -1) {
            if (z2) {
                return false;
            }
            return this.f985d.onAccessibilityHoverEvent(hVarI2.b, motionEvent);
        }
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (!map.isEmpty() && (hVarI = ((h) map.get(0)).i(new float[]{x2, y2, 0.0f, 1.0f}, z2)) != this.f996o) {
                if (hVarI != null) {
                    g(hVarI.b, 128);
                }
                h hVar = this.f996o;
                if (hVar != null) {
                    g(hVar.b, 256);
                }
                this.f996o = hVarI;
            }
        } else {
            if (motionEvent.getAction() != 10) {
                motionEvent.toString();
                return false;
            }
            h hVar2 = this.f996o;
            if (hVar2 != null) {
                g(hVar2.b, 256);
                this.f996o = null;
            }
        }
        return true;
    }

    public final boolean f(h hVar, int i2, Bundle bundle, boolean z2) {
        int i3;
        int i4 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z3 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i5 = hVar.f961g;
        int i6 = hVar.f962h;
        if (i6 >= 0 && i5 >= 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 4) {
                        if (i4 == 8 || i4 == 16) {
                            if (z2) {
                                hVar.f962h = hVar.f971r.length();
                            } else {
                                hVar.f962h = 0;
                            }
                        }
                    } else if (z2 && i6 < hVar.f971r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(hVar.f971r.substring(hVar.f962h));
                        if (matcher.find()) {
                            hVar.f962h += matcher.start(1);
                        } else {
                            hVar.f962h = hVar.f971r.length();
                        }
                    } else if (!z2 && hVar.f962h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(hVar.f971r.substring(0, hVar.f962h));
                        if (matcher2.find()) {
                            hVar.f962h = matcher2.start(1);
                        } else {
                            hVar.f962h = 0;
                        }
                    }
                } else if (z2 && i6 < hVar.f971r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(hVar.f971r.substring(hVar.f962h));
                    matcher3.find();
                    if (matcher3.find()) {
                        hVar.f962h += matcher3.start(1);
                    } else {
                        hVar.f962h = hVar.f971r.length();
                    }
                } else if (!z2 && hVar.f962h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(hVar.f971r.substring(0, hVar.f962h));
                    if (matcher4.find()) {
                        hVar.f962h = matcher4.start(1);
                    }
                }
            } else if (z2 && i6 < hVar.f971r.length()) {
                hVar.f962h++;
            } else if (!z2 && (i3 = hVar.f962h) > 0) {
                hVar.f962h = i3 - 1;
            }
            if (!z3) {
                hVar.f961g = hVar.f962h;
            }
        }
        if (i5 != hVar.f961g || i6 != hVar.f962h) {
            String str = hVar.f971r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventD = d(hVar.b, 8192);
            accessibilityEventD.getText().add(str);
            accessibilityEventD.setFromIndex(hVar.f961g);
            accessibilityEventD.setToIndex(hVar.f962h);
            accessibilityEventD.setItemCount(str.length());
            h(accessibilityEventD);
        }
        E.h hVar2 = this.b;
        if (i4 == 1) {
            if (z2) {
                e eVar = e.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (h.a(hVar, eVar)) {
                    hVar2.c(i2, eVar, Boolean.valueOf(z3));
                    return true;
                }
            }
            if (!z2) {
                e eVar2 = e.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (h.a(hVar, eVar2)) {
                    hVar2.c(i2, eVar2, Boolean.valueOf(z3));
                    return true;
                }
            }
        } else if (i4 == 2) {
            if (z2) {
                e eVar3 = e.MOVE_CURSOR_FORWARD_BY_WORD;
                if (h.a(hVar, eVar3)) {
                    hVar2.c(i2, eVar3, Boolean.valueOf(z3));
                    return true;
                }
            }
            if (!z2) {
                e eVar4 = e.MOVE_CURSOR_BACKWARD_BY_WORD;
                if (h.a(hVar, eVar4)) {
                    hVar2.c(i2, eVar4, Boolean.valueOf(z3));
                    return true;
                }
            }
        } else if (i4 == 4 || i4 == 8 || i4 == 16) {
            return true;
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i2) {
        if (i2 == 1) {
            h hVar = this.f994m;
            if (hVar != null) {
                return createAccessibilityNodeInfo(hVar.b);
            }
            Integer num = this.f992k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i2 != 2) {
            return null;
        }
        h hVar2 = this.f990i;
        if (hVar2 != null) {
            return createAccessibilityNodeInfo(hVar2.b);
        }
        Integer num2 = this.f991j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final void g(int i2, int i3) {
        if (this.f984c.isEnabled()) {
            h(d(i2, i3));
        }
    }

    public final void h(AccessibilityEvent accessibilityEvent) {
        if (this.f984c.isEnabled()) {
            View view = this.f983a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void i(boolean z2) {
        if (this.f1000t == z2) {
            return;
        }
        this.f1000t = z2;
        if (z2) {
            this.f993l |= 1;
        } else {
            this.f993l &= -2;
        }
        ((FlutterJNI) this.b.b).setAccessibilityFeatures(this.f993l);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:16:0x001b  */
    /* JADX WARN: Code duplicated, block: B:18:0x001f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029 A[LOOP:1: B:17:0x001d->B:21:0x0029, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0027 A[SYNTHETIC] */
    public final boolean j(h hVar) {
        h hVar2;
        h hVar3;
        if (hVar.f964j > 0) {
            h hVar4 = this.f990i;
            h hVar5 = null;
            if (hVar4 != null) {
                h hVar6 = hVar4.f946O;
                while (true) {
                    if (hVar6 == null) {
                        hVar6 = null;
                        break;
                    }
                    if (hVar6 == hVar) {
                        break;
                    }
                    hVar6 = hVar6.f946O;
                }
                if (hVar6 == null) {
                    hVar2 = this.f990i;
                    if (hVar2 != null) {
                        for (hVar3 = hVar2.f946O; hVar3 != null; hVar3 = hVar3.f946O) {
                            if (hVar3.h(19)) {
                                hVar5 = hVar3;
                                break;
                            }
                        }
                        if (hVar5 != null) {
                        }
                    }
                }
            } else {
                hVar2 = this.f990i;
                if (hVar2 != null) {
                    while (hVar3 != null) {
                        if (hVar3.h(19)) {
                            hVar5 = hVar3;
                            break;
                        }
                    }
                    if (hVar5 != null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i2, int i3, Bundle bundle) {
        if (i2 >= 65536) {
            boolean zPerformAction = this.f985d.performAction(i2, i3, bundle);
            if (zPerformAction && i3 == 128) {
                this.f991j = null;
            }
            return zPerformAction;
        }
        HashMap map = this.f988g;
        h hVar = (h) map.get(Integer.valueOf(i2));
        if (hVar == null) {
            return false;
        }
        e eVar = e.INCREASE;
        e eVar2 = e.DECREASE;
        E.h hVar2 = this.b;
        switch (i3) {
            case 16:
                hVar2.b(i2, e.TAP);
                return true;
            case 32:
                hVar2.b(i2, e.LONG_PRESS);
                return true;
            case 64:
                if (this.f990i == null) {
                    this.f983a.invalidate();
                }
                this.f990i = hVar;
                hVar2.b(i2, e.DID_GAIN_ACCESSIBILITY_FOCUS);
                HashMap map2 = new HashMap();
                map2.put("type", "didGainFocus");
                map2.put("nodeId", Integer.valueOf(hVar.b));
                ((Q.a) hVar2.f172a).d(map2, null);
                g(i2, 32768);
                if (h.a(hVar, eVar) || h.a(hVar, eVar2)) {
                    g(i2, 4);
                }
                return true;
            case 128:
                h hVar3 = this.f990i;
                if (hVar3 != null && hVar3.b == i2) {
                    this.f990i = null;
                }
                Integer num = this.f991j;
                if (num != null && num.intValue() == i2) {
                    this.f991j = null;
                }
                hVar2.b(i2, e.DID_LOSE_ACCESSIBILITY_FOCUS);
                g(i2, 65536);
                return true;
            case 256:
                return f(hVar, i2, bundle, true);
            case 512:
                return f(hVar, i2, bundle, false);
            case 4096:
                e eVar3 = e.SCROLL_UP;
                if (h.a(hVar, eVar3)) {
                    hVar2.b(i2, eVar3);
                } else {
                    e eVar4 = e.SCROLL_LEFT;
                    if (h.a(hVar, eVar4)) {
                        hVar2.b(i2, eVar4);
                    } else {
                        if (!h.a(hVar, eVar)) {
                            return false;
                        }
                        hVar.f971r = hVar.f973t;
                        hVar.f972s = hVar.f974u;
                        g(i2, 4);
                        hVar2.b(i2, eVar);
                    }
                }
                return true;
            case 8192:
                e eVar5 = e.SCROLL_DOWN;
                if (h.a(hVar, eVar5)) {
                    hVar2.b(i2, eVar5);
                } else {
                    e eVar6 = e.SCROLL_RIGHT;
                    if (h.a(hVar, eVar6)) {
                        hVar2.b(i2, eVar6);
                    } else {
                        if (!h.a(hVar, eVar2)) {
                            return false;
                        }
                        hVar.f971r = hVar.f975v;
                        hVar.f972s = hVar.f976w;
                        g(i2, 4);
                        hVar2.b(i2, eVar2);
                    }
                }
                return true;
            case 16384:
                hVar2.b(i2, e.COPY);
                return true;
            case 32768:
                hVar2.b(i2, e.PASTE);
                return true;
            case 65536:
                hVar2.b(i2, e.CUT);
                return true;
            case 131072:
                HashMap map3 = new HashMap();
                if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                    map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                    map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                } else {
                    map3.put("base", Integer.valueOf(hVar.f962h));
                    map3.put("extent", Integer.valueOf(hVar.f962h));
                }
                hVar2.c(i2, e.SET_SELECTION, map3);
                h hVar4 = (h) map.get(Integer.valueOf(i2));
                hVar4.f961g = ((Integer) map3.get("base")).intValue();
                hVar4.f962h = ((Integer) map3.get("extent")).intValue();
                return true;
            case 1048576:
                hVar2.b(i2, e.DISMISS);
                return true;
            case 2097152:
                String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                hVar2.c(i2, e.SET_TEXT, string);
                hVar.f971r = string;
                hVar.f972s = null;
                return true;
            case R.id.accessibilityActionShowOnScreen:
                hVar2.b(i2, e.SHOW_ON_SCREEN);
                return true;
            default:
                f fVar = (f) this.f989h.get(Integer.valueOf(i3 - 267386881));
                if (fVar == null) {
                    return false;
                }
                hVar2.c(i2, e.CUSTOM_ACTION, Integer.valueOf(fVar.b));
                return true;
        }
    }
}
