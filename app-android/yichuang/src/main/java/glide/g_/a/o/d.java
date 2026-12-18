package glide.g_.a.o;

import androidx.annotation.NonNull;
import glide.g_.a.p.i;
import java.security.MessageDigest;

/* compiled from: ObjectKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d implements glide.g_.a.j.c {
    public final Object b;

    public d(@NonNull Object obj) {
        i.d(obj);
        this.b = obj;
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(glide.g_.a.j.c.a));
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
