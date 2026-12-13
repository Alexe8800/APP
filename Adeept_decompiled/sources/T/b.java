package T;

import android.window.BackEvent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E.h f371a;

    public b(M.b bVar, int i2) {
        switch (i2) {
            case 1:
                H.a aVar = new H.a(8);
                E.h hVar = new E.h(bVar, "flutter/navigation", U.i.f441a);
                this.f371a = hVar;
                hVar.k(aVar);
                break;
            default:
                H.a aVar2 = new H.a(6);
                E.h hVar2 = new E.h(bVar, "flutter/backgesture", U.p.f444a);
                this.f371a = hVar2;
                hVar2.k(aVar2);
                break;
        }
    }

    public static HashMap a(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }
}
