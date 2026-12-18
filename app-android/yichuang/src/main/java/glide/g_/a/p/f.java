package glide.g_.a.p;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f<T, Y> {
    public final Map<T, Y> a = new LinkedHashMap(100, 0.75f, true);
    public long b;

    /* renamed from: c, reason: collision with root package name */
    public long f1294c;

    public f(long j) {
        this.b = j;
    }

    public void b() {
        m(0L);
    }

    public final void f() {
        m(this.b);
    }

    @Nullable
    public synchronized Y g(@NonNull T t) {
        return this.a.get(t);
    }

    public synchronized long h() {
        return this.b;
    }

    public int i(@Nullable Y y) {
        return 1;
    }

    public void j(@NonNull T t, @Nullable Y y) {
    }

    @Nullable
    public synchronized Y k(@NonNull T t, @Nullable Y y) {
        long i = i(y);
        if (i >= this.b) {
            j(t, y);
            return null;
        }
        if (y != null) {
            this.f1294c += i;
        }
        Y put = this.a.put(t, y);
        if (put != null) {
            this.f1294c -= i(put);
            if (!put.equals(y)) {
                j(t, put);
            }
        }
        f();
        return put;
    }

    @Nullable
    public synchronized Y l(@NonNull T t) {
        Y remove;
        remove = this.a.remove(t);
        if (remove != null) {
            this.f1294c -= i(remove);
        }
        return remove;
    }

    public synchronized void m(long j) {
        while (this.f1294c > j) {
            Iterator<Map.Entry<T, Y>> it = this.a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f1294c -= i(value);
            T key = next.getKey();
            it.remove();
            j(key, value);
        }
    }
}
