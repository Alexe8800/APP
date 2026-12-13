package C0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends RuntimeException {
    public final transient g0.i b;

    public g(g0.i iVar) {
        this.b = iVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.b.toString();
    }
}
