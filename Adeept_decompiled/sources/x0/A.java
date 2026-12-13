package x0;

/* JADX INFO: loaded from: classes.dex */
public final class A implements H {
    public final boolean b;

    public A(boolean z2) {
        this.b = z2;
    }

    @Override // x0.H
    public final boolean b() {
        return this.b;
    }

    @Override // x0.H
    public final U c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.b ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
