package p009f;

import androidx.lifecycle.k;
import androidx.lifecycle.m;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f685e;

    public c(k kVar, m mVar) {
        this.b = kVar;
        this.f683c = mVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.b.equals(cVar.b) && this.f683c.equals(cVar.f683c);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f683c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.b.hashCode() ^ this.f683c.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.b + "=" + this.f683c;
    }
}
