package C0;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f114a = 0;

    static {
        Object objJ;
        Object objJ2;
        Exception exc = new Exception();
        String simpleName = p000a.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objJ = i0.b.class.getCanonicalName();
        } catch (Throwable th) {
            objJ = E0.a.j(th);
        }
        if (p008e0.d.a(objJ) != null) {
            objJ = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objJ2 = w.class.getCanonicalName();
        } catch (Throwable th2) {
            objJ2 = E0.a.j(th2);
        }
        if (p008e0.d.a(objJ2) != null) {
            objJ2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
