package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class p extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f880a;
    public final View b;

    public p(Context context, a aVar, View view) {
        super(context);
        this.f880a = aVar;
        this.b = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.k kVar = this.f880a.f832a;
        if (kVar == null) {
            return false;
        }
        return kVar.a(this.b, view, accessibilityEvent);
    }
}
