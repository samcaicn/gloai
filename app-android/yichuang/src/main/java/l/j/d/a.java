package l.j.d;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import l.m.b.f;

/* compiled from: IntrinsicsJvm.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> l.j.a<T> a(l.j.a<? super T> aVar) {
        l.j.a<T> intercepted;
        f.f(aVar, "$this$intercepted");
        ContinuationImpl continuationImpl = !(aVar instanceof ContinuationImpl) ? null : aVar;
        return (continuationImpl == null || (intercepted = continuationImpl.intercepted()) == null) ? aVar : intercepted;
    }
}
