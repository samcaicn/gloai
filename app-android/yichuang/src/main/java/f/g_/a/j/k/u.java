package f.g_.a.j.k;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ResourceCacheKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class u implements f.g_.a.j.c {
    public static final f.g_.a.p.f<Class<?>, byte[]> j = new f.g_.a.p.f<>(50);
    public final f.g_.a.j.k.x.b b;

    /* renamed from: c, reason: collision with root package name */
    public final f.g_.a.j.c f1149c;

    /* renamed from: d, reason: collision with root package name */
    public final f.g_.a.j.c f1150d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1151e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1152f;
    public final Class<?> g;
    public final f.g_.a.j.f h;
    public final f.g_.a.j.i<?> i;

    public u(f.g_.a.j.k.x.b bVar, f.g_.a.j.c cVar, f.g_.a.j.c cVar2, int i, int i2, f.g_.a.j.i<?> iVar, Class<?> cls, f.g_.a.j.f fVar) {
        this.b = bVar;
        this.f1149c = cVar;
        this.f1150d = cVar2;
        this.f1151e = i;
        this.f1152f = i2;
        this.i = iVar;
        this.g = cls;
        this.h = fVar;
    }

    @Override // f.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f1151e).putInt(this.f1152f).array();
        this.f1150d.a(messageDigest);
        this.f1149c.a(messageDigest);
        messageDigest.update(bArr);
        f.g_.a.j.i<?> iVar = this.i;
        if (iVar != null) {
            iVar.a(messageDigest);
        }
        this.h.a(messageDigest);
        messageDigest.update(c());
        this.b.d(bArr);
    }

    public final byte[] c() {
        f.g_.a.p.f<Class<?>, byte[]> fVar = j;
        byte[] g = fVar.g(this.g);
        if (g != null) {
            return g;
        }
        byte[] bytes = this.g.getName().getBytes(f.g_.a.j.c.a);
        fVar.k(this.g, bytes);
        return bytes;
    }

    @Override // f.g_.a.j.c
    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f1152f == uVar.f1152f && this.f1151e == uVar.f1151e && f.g_.a.p.j.c(this.i, uVar.i) && this.g.equals(uVar.g) && this.f1149c.equals(uVar.f1149c) && this.f1150d.equals(uVar.f1150d) && this.h.equals(uVar.h);
    }

    @Override // f.g_.a.j.c
    public int hashCode() {
        int hashCode = (((((this.f1149c.hashCode() * 31) + this.f1150d.hashCode()) * 31) + this.f1151e) * 31) + this.f1152f;
        f.g_.a.j.i<?> iVar = this.i;
        if (iVar != null) {
            hashCode = (hashCode * 31) + iVar.hashCode();
        }
        return (((hashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f1149c + ", signature=" + this.f1150d + ", width=" + this.f1151e + ", height=" + this.f1152f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
