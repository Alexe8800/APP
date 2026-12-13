package V;

import C0.x;
import E.h;
import K.AbstractActivityC0009f;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A.a f446a;
    public final AbstractActivityC0009f b;

    public a(AbstractActivityC0009f abstractActivityC0009f, A.a aVar) {
        x xVar = new x(23, this);
        this.b = abstractActivityC0009f;
        this.f446a = aVar;
        aVar.f3d = xVar;
    }

    public static Locale a(String str) {
        String str2;
        String[] strArrSplit = str.replace('_', '-').split("-", -1);
        String str3 = strArrSplit[0];
        String str4 = "";
        int i2 = 1;
        if (strArrSplit.length <= 1 || strArrSplit[1].length() != 4) {
            str2 = "";
        } else {
            str2 = strArrSplit[1];
            i2 = 2;
        }
        if (strArrSplit.length > i2 && strArrSplit[i2].length() >= 2 && strArrSplit[i2].length() <= 3) {
            str4 = strArrSplit[i2];
        }
        return new Locale(str3, str4, str2);
    }

    public final void b(Configuration configuration) {
        ArrayList<Locale> arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList locales = configuration.getLocales();
            int size = locales.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(locales.get(i2));
            }
        } else {
            arrayList.add(configuration.locale);
        }
        A.a aVar = this.f446a;
        ArrayList arrayList2 = new ArrayList();
        for (Locale locale : arrayList) {
            locale.getLanguage();
            locale.getCountry();
            locale.getVariant();
            arrayList2.add(locale.getLanguage());
            arrayList2.add(locale.getCountry());
            arrayList2.add(locale.getScript());
            arrayList2.add(locale.getVariant());
        }
        ((h) aVar.f2c).g("setLocale", arrayList2, null);
    }
}
