package w0;

import java.util.Collection;
import java.util.Iterator;
import p0.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends f {
    public static final int A(CharSequence charSequence) {
        h.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static boolean B(CharSequence charSequence) {
        h.e(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable cVar = new t0.c(0, charSequence.length() - 1, 1);
        if ((cVar instanceof Collection) && ((Collection) cVar).isEmpty()) {
            return true;
        }
        Iterator it = cVar.iterator();
        while (((t0.b) it).f1180d) {
            char cCharAt = charSequence.charAt(((t0.b) it).a());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static String C(String str, String str2) {
        h.e(str2, "delimiter");
        h.e(str2, "string");
        int iIndexOf = str.indexOf(str2, 0);
        if (iIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iIndexOf, str.length());
        h.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String D(String str, String str2) {
        h.e(str, "<this>");
        h.e(str2, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, A(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        h.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
