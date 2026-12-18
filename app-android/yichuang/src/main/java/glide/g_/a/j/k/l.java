package glide.g_.a.j.k;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: EngineKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l implements glide.g_.a.j.c {
    public final Object b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1133c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1134d;

    /* renamed from: e, reason: collision with root package name */
    public final Class<?> f1135e;

    /* renamed from: f, reason: collision with root package name */
    public final Class<?> f1136f;
    public final glide.g_.a.j.c g;
    public final Map<Class<?>, glide.g_.a.j.i<?>> h;
    public final glide.g_.a.j.f i;
    public int j;

    public l(Object obj, glide.g_.a.j.c cVar, int i, int i2, Map<Class<?>, glide.g_.a.j.i<?>> map, Class<?> cls, Class<?> cls2, glide.g_.a.j.f fVar) {
        glide.g_.a.p.i.d(obj);
        this.b = obj;
        glide.g_.a.p.i.e(cVar, "Signature must not be null");
        this.g = cVar;
        this.f1133c = i;
        this.f1134d = i2;
        glide.g_.a.p.i.d(map);
        this.h = map;
        glide.g_.a.p.i.e(cls, "Resource class must not be null");
        this.f1135e = cls;
        glide.g_.a.p.i.e(cls2, "Transcode class must not be null");
        this.f1136f = cls2;
        glide.g_.a.p.i.d(fVar);
        this.i = fVar;
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.b.equals(lVar.b) && this.g.equals(lVar.g) && this.f1134d == lVar.f1134d && this.f1133c == lVar.f1133c && this.h.equals(lVar.h) && this.f1135e.equals(lVar.f1135e) && this.f1136f.equals(lVar.f1136f) && this.i.equals(lVar.i);
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        if (this.j == 0) {
            int hashCode = this.b.hashCode();
            this.j = hashCode;
            int hashCode2 = (hashCode * 31) + this.g.hashCode();
            this.j = hashCode2;
            int i = (hashCode2 * 31) + this.f1133c;
            this.j = i;
            int i2 = (i * 31) + this.f1134d;
            this.j = i2;
            int hashCode3 = (i2 * 31) + this.h.hashCode();
            this.j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f1135e.hashCode();
            this.j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f1136f.hashCode();
            this.j = hashCode5;
            this.j = (hashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.f1133c + ", height=" + this.f1134d + ", resourceClass=" + this.f1135e + ", transcodeClass=" + this.f1136f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
