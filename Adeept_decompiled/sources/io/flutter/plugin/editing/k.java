package io.flutter.plugin.editing;

import C0.x;
import K.AbstractC0004a;
import T.o;
import T.q;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.platform.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f818a;
    public final InputMethodManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A.a f820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f821e = new j(1, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray f823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputConnection f826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f829m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q f830n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f831o;

    public k(View view, A.a aVar, x xVar, n nVar) {
        this.f818a = view;
        this.f824h = new f(null, view);
        this.b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.f819c = AbstractC0004a.e(view.getContext().getSystemService(AbstractC0004a.k()));
        } else {
            this.f819c = null;
        }
        if (i2 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f829m = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
        }
        this.f820d = aVar;
        aVar.f3d = new x(29, this);
        ((E.h) aVar.f2c).g("TextInputClient.requestExistingInputState", null, null);
        this.f827k = nVar;
        nVar.f863f = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r10 == r0.f436e) goto L38;
     */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z2) {
        AutofillManager autofillManager;
        if (z2) {
            String string = this.f824h.toString();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = this.f819c) != null && this.f823g != null) {
                autofillManager.notifyValueChanged(this.f818a, ((String) this.f822f.f428j.f368a).hashCode(), AutofillValue.forText(string));
            }
        }
        f fVar = this.f824h;
        fVar.getClass();
        int selectionStart = Selection.getSelectionStart(fVar);
        f fVar2 = this.f824h;
        fVar2.getClass();
        int selectionEnd = Selection.getSelectionEnd(fVar2);
        f fVar3 = this.f824h;
        fVar3.getClass();
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(fVar3);
        f fVar4 = this.f824h;
        fVar4.getClass();
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(fVar4);
        f fVar5 = this.f824h;
        fVar5.getClass();
        ArrayList arrayList = fVar5.f797e;
        ArrayList<h> arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (this.f830n != null) {
            if (this.f824h.toString().equals(this.f830n.f433a)) {
                q qVar = this.f830n;
                if (selectionStart == qVar.b) {
                    if (selectionEnd == qVar.f434c) {
                        if (composingSpanStart == qVar.f435d) {
                        }
                    }
                }
            }
            this.f824h.toString();
            boolean z3 = this.f822f.f423e;
            A.a aVar = this.f820d;
            if (z3) {
                int i2 = this.f821e.b;
                aVar.getClass();
                arrayList2.size();
                HashMap map = new HashMap();
                JSONArray jSONArray = new JSONArray();
                for (h hVar : arrayList2) {
                    hVar.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("oldText", hVar.f808a.toString());
                        jSONObject.put("deltaText", hVar.b.toString());
                        jSONObject.put("deltaStart", hVar.f809c);
                        jSONObject.put("deltaEnd", hVar.f810d);
                        jSONObject.put("selectionBase", hVar.f811e);
                        jSONObject.put("selectionExtent", hVar.f812f);
                        jSONObject.put("composingBase", hVar.f813g);
                        jSONObject.put("composingExtent", hVar.f814h);
                    } catch (JSONException e2) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + e2);
                    }
                    jSONArray.put(jSONObject);
                }
                map.put("deltas", jSONArray);
                ((E.h) aVar.f2c).g("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i2), map), null);
                this.f824h.f797e.clear();
            } else {
                int i3 = this.f821e.b;
                String string2 = this.f824h.toString();
                aVar.getClass();
                ((E.h) aVar.f2c).g("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i3), A.a.j(string2, selectionStart, selectionEnd, composingSpanStart, composingSpanEnd)), null);
            }
            this.f830n = new q(this.f824h.toString(), selectionStart, selectionEnd, composingSpanStart, composingSpanEnd);
            return;
        }
        this.f824h.f797e.clear();
    }

    public final void b(int i2) {
        j jVar = this.f821e;
        int i3 = jVar.f817a;
        if ((i3 == 3 || i3 == 4) && jVar.b == i2) {
            this.f821e = new j(1, 0);
            d();
            View view = this.f818a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f825i = false;
        }
    }

    public final void c() {
        this.f827k.f863f = null;
        this.f820d.f3d = null;
        d();
        this.f824h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f829m;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        o oVar;
        Q.a aVar;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f819c) == null || (oVar = this.f822f) == null || (aVar = oVar.f428j) == null || this.f823g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f818a, ((String) aVar.f368a).hashCode());
    }

    public final void e(o oVar) {
        Q.a aVar;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (oVar == null || (aVar = oVar.f428j) == null) {
            this.f823g = null;
            return;
        }
        SparseArray sparseArray = new SparseArray();
        this.f823g = sparseArray;
        o[] oVarArr = oVar.f430l;
        if (oVarArr == null) {
            sparseArray.put(((String) aVar.f368a).hashCode(), oVar);
            return;
        }
        for (o oVar2 : oVarArr) {
            Q.a aVar2 = oVar2.f428j;
            if (aVar2 != null) {
                SparseArray sparseArray2 = this.f823g;
                String str = (String) aVar2.f368a;
                sparseArray2.put(str.hashCode(), oVar2);
                this.f819c.notifyValueChanged(this.f818a, str.hashCode(), AutofillValue.forText(((q) aVar2.f369c).f433a));
            }
        }
    }
}
