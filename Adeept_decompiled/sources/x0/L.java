package x0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class L extends CancellationException {
    public final transient T b;

    public L(String str, Throwable th, T t2) {
        super(str);
        this.b = t2;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof L) {
                L l2 = (L) obj;
                if (!p0.h.a(l2.getMessage(), getMessage()) || !p0.h.a(l2.b, this.b) || !p0.h.a(l2.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        p0.h.b(message);
        int iHashCode = (this.b.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.b;
    }
}
