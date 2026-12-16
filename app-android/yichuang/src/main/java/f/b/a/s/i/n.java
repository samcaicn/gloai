package f.b.a.s.i;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: BaseAnimatableValue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class n<V, O> implements m<V, O> {
    public final List<f.b.a.w.a<V>> a;

    public n(V v) {
        this(Collections.singletonList(new f.b.a.w.a(v)));
    }

    @Override // f.b.a.s.i.m
    public List<f.b.a.w.a<V>> b() {
        return this.a;
    }

    @Override // f.b.a.s.i.m
    public boolean c() {
        return this.a.isEmpty() || (this.a.size() == 1 && this.a.get(0).h());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }

    public n(List<f.b.a.w.a<V>> list) {
        this.a = list;
    }
}
