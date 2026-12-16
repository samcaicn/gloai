package f.z.a;

import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;
import k.a.g;
import k.a.s.e;

/* compiled from: RxLifecycle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: RxLifecycle.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a<R> implements k.a.s.b<R, R, Boolean> {
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(R r, R r2) {
            return Boolean.valueOf(r2.equals(r));
        }
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> b<T> a(@Nonnull g<R> gVar) {
        return new b<>(gVar);
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> b<T> b(@Nonnull g<R> gVar, @Nonnull e<R, R> eVar) {
        f.z.a.e.a.a(gVar, "lifecycle == null");
        f.z.a.e.a.a(eVar, "correspondingEvents == null");
        return a(c(gVar.z(), eVar));
    }

    public static <R> g<Boolean> c(g<R> gVar, e<R, R> eVar) {
        return g.c(gVar.F(1L).t(eVar), gVar.C(1L), new a()).w(f.z.a.a.a).m(f.z.a.a.b);
    }
}
