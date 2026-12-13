package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f882a;
    public z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f883c;

    public r(Context context, z zVar, Context context2) {
        super(context);
        this.f882a = zVar;
        this.f883c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i2 = 0; i2 < stackTrace.length && i2 < 11; i2++) {
            if (stackTrace[i2].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i2].getMethodName().equals("<init>")) {
                return this.f883c.getSystemService(str);
            }
        }
        if (this.b == null) {
            this.b = this.f882a;
        }
        return this.b;
    }
}
