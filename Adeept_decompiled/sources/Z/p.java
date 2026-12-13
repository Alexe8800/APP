package Z;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f481a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A.a f482c;

    public /* synthetic */ p(ArrayList arrayList, A.a aVar, int i2) {
        this.f481a = i2;
        this.b = arrayList;
        this.f482c = aVar;
    }

    public final void a(RuntimeException runtimeException) {
        switch (this.f481a) {
            case 0:
                this.f482c.b(E0.a.A(runtimeException));
                break;
            case 1:
                this.f482c.b(E0.a.A(runtimeException));
                break;
            default:
                this.f482c.b(E0.a.A(runtimeException));
                break;
        }
    }

    public final void b(ArrayList arrayList) {
        switch (this.f481a) {
            case 0:
                ArrayList arrayList2 = this.b;
                arrayList2.add(0, arrayList);
                this.f482c.b(arrayList2);
                break;
            case 1:
                ArrayList arrayList3 = this.b;
                arrayList3.add(0, arrayList);
                this.f482c.b(arrayList3);
                break;
            default:
                ArrayList arrayList4 = this.b;
                arrayList4.add(0, arrayList);
                this.f482c.b(arrayList4);
                break;
        }
    }
}
