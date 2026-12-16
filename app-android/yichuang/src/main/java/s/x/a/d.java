package s.x.a;

import java.util.Objects;
import javax.annotation.Nullable;
import s.r;

/* compiled from: Result.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d<T> {
    public d(@Nullable r<T> rVar, @Nullable Throwable th) {
    }

    public static <T> d<T> a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new d<>(null, th);
    }

    public static <T> d<T> b(r<T> rVar) {
        Objects.requireNonNull(rVar, "response == null");
        return new d<>(rVar, null);
    }
}
