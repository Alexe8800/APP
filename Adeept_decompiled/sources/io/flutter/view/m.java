package io.flutter.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1011a;
    public final int b;

    public m(View view, int i2) {
        this.f1011a = view;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.b == mVar.b && this.f1011a.equals(mVar.f1011a);
    }

    public final int hashCode() {
        return ((this.f1011a.hashCode() + 31) * 31) + this.b;
    }
}
