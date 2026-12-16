package l;

import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SafePublicationLazyImpl;
import kotlin.SynchronizedLazyImpl;
import kotlin.UnsafeLazyImpl;

/* compiled from: LazyJVM.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d {
    public static final <T> b<T> a(LazyThreadSafetyMode lazyThreadSafetyMode, l.m.a.a<? extends T> aVar) {
        l.m.b.f.f(lazyThreadSafetyMode, RtspHeaders.Values.MODE);
        l.m.b.f.f(aVar, "initializer");
        int i2 = c.a[lazyThreadSafetyMode.ordinal()];
        if (i2 == 1) {
            return new SynchronizedLazyImpl(aVar, (Object) null, 2, (l.m.b.d) null);
        }
        if (i2 == 2) {
            return new SafePublicationLazyImpl(aVar);
        }
        if (i2 == 3) {
            return new UnsafeLazyImpl(aVar);
        }
        throw new NoWhenBranchMatchedException();
    }
}
