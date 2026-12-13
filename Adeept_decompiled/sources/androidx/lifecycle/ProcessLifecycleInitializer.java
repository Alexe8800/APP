package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements s.b {
    @Override // s.b
    public final List a() {
        return f0.m.b;
    }

    @Override // s.b
    public final Object b(Context context) {
        p0.h.e(context, "context");
        s.a aVarC = s.a.c(context);
        p0.h.d(aVarC, "getInstance(context)");
        if (!aVarC.b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!j.f520a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            p0.h.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new i());
        }
        r rVar = r.f531i;
        rVar.getClass();
        rVar.f535e = new Handler();
        rVar.f536f.d(f.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        p0.h.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new q(rVar));
        return rVar;
    }
}
