package glide.z_.a;

import javax.annotation.ParametersAreNonnullByDefault;
import k.a.g;
import k.a.j;
import k.a.k;

/* compiled from: LifecycleTransformer.java */
@ParametersAreNonnullByDefault
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b<T> implements k<T, T> {
    public final g<?> a;

    public b(g<?> gVar) {
        glide.z_.a.e.a.a(gVar, "observable == null");
        this.a = gVar;
    }

    public j<T> a(g<T> gVar) {
        return gVar.G(this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((b) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.a + '}';
    }
}
