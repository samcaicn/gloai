package f.b.a.s;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

/* compiled from: LottieCompositionCache.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public static final f b = new f();
    public final LruCache<String, f.b.a.d> a = new LruCache<>(20);

    @VisibleForTesting
    public f() {
    }

    public static f b() {
        return b;
    }

    @Nullable
    public f.b.a.d a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (f.b.a.d) this.a.get(str);
    }

    public void c(@Nullable String str, f.b.a.d dVar) {
        if (str == null) {
            return;
        }
        this.a.put(str, dVar);
    }
}
