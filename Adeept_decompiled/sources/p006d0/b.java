package p006d0;

import A.a;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Toast.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f669a;

    public b(a aVar) {
        this.f669a = aVar;
    }

    @Override // android.widget.Toast.Callback
    public final void onToastHidden() {
        super.onToastHidden();
        this.f669a.f3d = null;
    }
}
