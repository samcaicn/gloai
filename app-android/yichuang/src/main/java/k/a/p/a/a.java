package k.a.p.a;

import java.util.Objects;
import java.util.concurrent.Callable;
import k.a.m;
import k.a.s.e;

/* compiled from: RxAndroidPlugins.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static volatile e<Callable<m>, m> a;
    public static volatile e<m, m> b;

    public static <T, R> R a(e<T, R> eVar, T t2) {
        try {
            return eVar.apply(t2);
        } catch (Throwable th) {
            k.a.r.a.a(th);
            throw null;
        }
    }

    public static m b(e<Callable<m>, m> eVar, Callable<m> callable) {
        m mVar = (m) a(eVar, callable);
        Objects.requireNonNull(mVar, "Scheduler Callable returned null");
        return mVar;
    }

    public static m c(Callable<m> callable) {
        try {
            m call = callable.call();
            if (call != null) {
                return call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            k.a.r.a.a(th);
            throw null;
        }
    }

    public static m d(Callable<m> callable) {
        Objects.requireNonNull(callable, "scheduler == null");
        e<Callable<m>, m> eVar = a;
        if (eVar == null) {
            return c(callable);
        }
        return b(eVar, callable);
    }

    public static m e(m mVar) {
        Objects.requireNonNull(mVar, "scheduler == null");
        e<m, m> eVar = b;
        return eVar == null ? mVar : (m) a(eVar, mVar);
    }
}
