package dagger.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: SetBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class f<T> {
    private final List<T> a;

    private f(int i) {
        this.a = new ArrayList(i);
    }

    public static <T> f<T> a(int i) {
        return new f<>(i);
    }

    public f<T> a(T t) {
        this.a.add(d.a(t, "Set contributions cannot be null"));
        return this;
    }

    public Set<T> a() {
        int size = this.a.size();
        if (size == 0) {
            return Collections.emptySet();
        }
        if (size == 1) {
            return Collections.singleton(this.a.get(0));
        }
        return Collections.unmodifiableSet(new HashSet(this.a));
    }
}
