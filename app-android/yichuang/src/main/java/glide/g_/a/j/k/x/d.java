package glide.g_.a.j.k.x;

import glide.g_.a.j.k.x.m;
import java.util.Queue;

/* compiled from: BaseKeyPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class d<T extends m> {
    public final Queue<T> a = glide.g_.a.p.j.e(20);

    public abstract T a();

    public T b() {
        T poll = this.a.poll();
        return poll == null ? a() : poll;
    }

    public void c(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
