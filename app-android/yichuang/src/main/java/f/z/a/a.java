package f.z.a;

import com.trello.rxlifecycle2.OutsideLifecycleException;
import k.a.s.e;
import k.a.s.f;

/* compiled from: Functions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public static final e<Throwable, Boolean> a = new C0242a();
    public static final f<Boolean> b = new b();

    /* compiled from: Functions.java */
    /* renamed from: f.z.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0242a implements e<Throwable, Boolean> {
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Throwable th) {
            if (th instanceof OutsideLifecycleException) {
                return Boolean.TRUE;
            }
            k.a.r.a.a(th);
            throw null;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b implements f<Boolean> {
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Boolean bool) {
            return bool.booleanValue();
        }
    }
}
