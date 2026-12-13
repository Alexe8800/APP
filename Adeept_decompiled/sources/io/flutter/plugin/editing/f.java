package io.flutter.plugin.editing;

import T.q;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f794a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f795c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f796d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f797e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f804l;

    public f(q qVar, View view) {
        this.f804l = new d(view, this);
        if (qVar != null) {
            f(qVar);
        }
    }

    public final void a(e eVar) {
        if (this.b > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f794a <= 0) {
            this.f795c.add(eVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f796d.add(eVar);
        }
    }

    public final void b() {
        this.f794a++;
        if (this.b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f794a != 1 || this.f795c.isEmpty()) {
            return;
        }
        this.f799g = toString();
        this.f800h = Selection.getSelectionStart(this);
        this.f801i = Selection.getSelectionEnd(this);
        this.f802j = BaseInputConnection.getComposingSpanStart(this);
        this.f803k = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i2 = this.f794a;
        if (i2 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f795c;
        ArrayList<e> arrayList2 = this.f796d;
        if (i2 == 1) {
            for (e eVar : arrayList2) {
                this.b++;
                eVar.a(true);
                this.b--;
            }
            if (!arrayList.isEmpty()) {
                String.valueOf(arrayList.size());
                d(!toString().equals(this.f799g), (this.f800h == Selection.getSelectionStart(this) && this.f801i == Selection.getSelectionEnd(this)) ? false : true, (this.f802j == BaseInputConnection.getComposingSpanStart(this) && this.f803k == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f794a--;
    }

    public final void d(boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            for (e eVar : this.f795c) {
                this.b++;
                eVar.a(z2);
                this.b--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.b > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f795c.remove(eVar);
        if (this.f794a > 0) {
            this.f796d.remove(eVar);
        }
    }

    public final void f(q qVar) {
        int i2;
        b();
        replace(0, length(), (CharSequence) qVar.f433a);
        int i3 = qVar.b;
        if (i3 >= 0) {
            Selection.setSelection(this, i3, qVar.f434c);
        } else {
            Selection.removeSelection(this);
        }
        int i4 = qVar.f435d;
        if (i4 < 0 || i4 >= (i2 = qVar.f436e)) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f804l.setComposingRegion(i4, i2);
        }
        this.f797e.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i2, int i3, int i4) {
        super.setSpan(obj, i2, i3, i4);
        ArrayList arrayList = this.f797e;
        String string = toString();
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f811e = selectionStart;
        hVar.f812f = selectionEnd;
        hVar.f813g = composingSpanStart;
        hVar.f814h = composingSpanEnd;
        hVar.f808a = string;
        hVar.b = "";
        hVar.f809c = -1;
        hVar.f810d = -1;
        arrayList.add(hVar);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f798f;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.f798f = string;
        return string;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        if (this.b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String string = toString();
        int i6 = i3 - i2;
        boolean z2 = i6 != i5 - i4;
        for (int i7 = 0; i7 < i6 && !z2; i7++) {
            z2 |= charAt(i2 + i7) != charSequence.charAt(i4 + i7);
        }
        if (z2) {
            this.f798f = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilderReplace = super.replace(i2, i3, charSequence, i4, i5);
        ArrayList arrayList = this.f797e;
        int selectionStart2 = Selection.getSelectionStart(this);
        int selectionEnd2 = Selection.getSelectionEnd(this);
        int composingSpanStart2 = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd2 = BaseInputConnection.getComposingSpanEnd(this);
        h hVar = new h();
        hVar.f811e = selectionStart2;
        hVar.f812f = selectionEnd2;
        hVar.f813g = composingSpanStart2;
        hVar.f814h = composingSpanEnd2;
        String string2 = charSequence.toString();
        hVar.f808a = string;
        hVar.b = string2;
        hVar.f809c = i2;
        hVar.f810d = i3;
        arrayList.add(hVar);
        if (this.f794a > 0) {
            return spannableStringBuilderReplace;
        }
        d(z2, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return spannableStringBuilderReplace;
    }
}
