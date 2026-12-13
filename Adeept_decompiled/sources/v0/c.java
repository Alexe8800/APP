package v0;

import f0.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public static List A(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return m.b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return E0.a.p(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
