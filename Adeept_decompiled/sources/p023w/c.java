package p023w;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f1197c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1198a;
    public final String b;

    public c(String str, String str2) {
        this.f1198a = str;
        this.b = str2;
        f1197c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = a.f1195a;
        String str = this.b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ((!"eng".equals(str2) && !"userdebug".equals(str2)) || !hashSet.contains(str.concat(":dev"))) {
                return false;
            }
        }
        return true;
    }
}
