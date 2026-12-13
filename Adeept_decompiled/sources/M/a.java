package M;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f318a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f319c;

    public a(String str, String str2) {
        this.f318a = str;
        this.b = null;
        this.f319c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f318a.equals(aVar.f318a)) {
            return this.f319c.equals(aVar.f319c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f319c.hashCode() + (this.f318a.hashCode() * 31);
    }

    public final String toString() {
        return "DartEntrypoint( bundle path: " + this.f318a + ", function: " + this.f319c + " )";
    }

    public a(String str, String str2, String str3) {
        this.f318a = str;
        this.b = str2;
        this.f319c = str3;
    }
}
