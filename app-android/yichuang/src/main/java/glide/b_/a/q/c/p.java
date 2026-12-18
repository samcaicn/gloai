package glide.b_.a.q.c;

import androidx.annotation.Nullable;
import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p<K, A> extends a<K, A> {
    public final A i;

    public p(glide.b_.a.w.c<A> cVar) {
        this(cVar, null);
    }

    @Override // glide.b_.a.q.c.a
    public float c() {
        return 1.0f;
    }

    @Override // glide.b_.a.q.c.a
    public A h() {
        glide.b_.a.w.c<A> cVar = this.f707e;
        A a = this.i;
        return cVar.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // glide.b_.a.q.c.a
    public A i(glide.b_.a.w.a<K> aVar, float f2) {
        return h();
    }

    @Override // glide.b_.a.q.c.a
    public void j() {
        if (this.f707e != null) {
            super.j();
        }
    }

    public p(glide.b_.a.w.c<A> cVar, @Nullable A a) {
        super(Collections.emptyList());
        m(cVar);
        this.i = a;
    }
}
