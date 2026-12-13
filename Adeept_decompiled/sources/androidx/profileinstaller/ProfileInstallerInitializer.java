package androidx.profileinstaller;

import H.a;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;
import p002b0.RunnableC0036v;
import p019r.k;
import s.b;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // s.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // s.b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new a(18);
        }
        k.a(new RunnableC0036v(1, this, context.getApplicationContext()));
        return new a(18);
    }
}
