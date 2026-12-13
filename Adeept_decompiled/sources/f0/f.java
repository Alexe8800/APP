package f0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends E0.a {
    public static List C(Object... objArr) {
        if (objArr.length <= 0) {
            return m.b;
        }
        List listAsList = Arrays.asList(objArr);
        p0.h.d(listAsList, "asList(...)");
        return listAsList;
    }
}
