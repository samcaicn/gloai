package f.b_.a.q.c;

import androidx.annotation.Nullable;
import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p<K, A> extends a<K, A> {
    public final A i;

    public p(f.b_.a.w.c<A> cVar) {
        this(cVar, null);
    }

    @Override // f.b_.a.q.c.a
    public float c() {
        return 1.0f;
    }

    @Override // f.b_.a.q.c.a
    public A h() {
        f.b_.a.w.c<A> cVar = this.f707e;
        A a = this.i;
        return cVar.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // f.b_.a.q.c.a
    public A i(f.b_.a.w.a<K> aVar, float f2) {
        return h();
    }

    @Override // f.b_.a.q.c.a
    public void j() {
        if (this.f707e != null) {
            super.j();
        }
    }

    public p(f.b_.a.w.c<A> cVar, @Nullable A a) {
        super(Collections.emptyList());
        m(cVar);
        this.i = a;
    }
}
