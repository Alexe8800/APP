package p0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements f, Serializable {
    public final int b;

    public i(int i2) {
        this.b = i2;
    }

    @Override // p0.f
    public final int f() {
        return this.b;
    }

    public final String toString() {
        l.f1071a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        h.d(string, "renderLambdaToString(...)");
        return string;
    }
}
