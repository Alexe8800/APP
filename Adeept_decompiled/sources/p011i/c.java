package p011i;

import K.AbstractActivityC0009f;
import android.app.NotificationManager;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f728a;

    static {
        new HashSet();
    }

    public c(AbstractActivityC0009f abstractActivityC0009f) {
        this.f728a = (NotificationManager) abstractActivityC0009f.getSystemService("notification");
    }
}
