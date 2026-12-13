package p017o;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import p013k.b;

/* JADX INFO: loaded from: classes.dex */
public class q {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1053a;

    static {
        k iVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            iVar = new j();
        } else {
            iVar = i2 >= 29 ? new i() : new h();
        }
        iVar.b().f1054a.a().f1054a.b().f1054a.c();
    }

    public q(r rVar) {
        this.f1053a = rVar;
    }

    public r a() {
        return this.f1053a;
    }

    public r b() {
        return this.f1053a;
    }

    public r c() {
        return this.f1053a;
    }

    public a e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return i() == qVar.i() && h() == qVar.h() && Objects.equals(g(), qVar.g()) && Objects.equals(f(), qVar.f()) && Objects.equals(e(), qVar.e());
    }

    public b f() {
        return b.f1025e;
    }

    public b g() {
        return b.f1025e;
    }

    public boolean h() {
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(i()), Boolean.valueOf(h()), g(), f(), e());
    }

    public boolean i() {
        return false;
    }

    public void d(View view) {
    }

    public void j(b[] bVarArr) {
    }

    public void k(r rVar) {
    }

    public void l(b bVar) {
    }
}
