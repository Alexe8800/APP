package p002b0;

import android.util.Log;
import o0.l;
import p0.i;
import p008e0.c;
import p008e0.d;
import p008e0.g;

/* JADX INFO: renamed from: b0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0024i extends i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f630c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0024i(long j2) {
        super(1);
        this.f630c = j2;
    }

    @Override // o0.l
    public final Object h(Object obj) {
        if (((d) obj).b instanceof c) {
            Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + this.f630c);
        }
        return g.f676a;
    }
}
