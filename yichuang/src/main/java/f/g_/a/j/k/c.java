package f.g_.a.j.k;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c implements f.g_.a.j.c {
    public final f.g_.a.j.c b;

    /* renamed from: c, reason: collision with root package name */
    public final f.g_.a.j.c f1107c;

    public c(f.g_.a.j.c cVar, f.g_.a.j.c cVar2) {
        this.b = cVar;
        this.f1107c = cVar2;
    }

    @Override // f.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
        this.f1107c.a(messageDigest);
    }

    @Override // f.g_.a.j.c
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.b.equals(cVar.b) && this.f1107c.equals(cVar.f1107c);
    }

    @Override // f.g_.a.j.c
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.f1107c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.f1107c + '}';
    }
}
