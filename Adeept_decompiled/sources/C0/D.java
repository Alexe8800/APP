package C0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class D extends RuntimeException {
    public D(String str, String[] strArr, String[] strArr2) {
        super("Could not find '" + str + "'. Looked for: " + Arrays.toString(strArr) + ", but only found: " + Arrays.toString(strArr2) + ".");
    }
}
