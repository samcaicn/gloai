package c.a.concurrent;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SharedRefrence.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"4\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0000\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"value", "T", "Lbytekn/foundation/concurrent/SharedReference;", "getValue", "(Lbytekn/foundation/concurrent/SharedReference;)Ljava/lang/Object;", "setValue", "(Lbytekn/foundation/concurrent/SharedReference;Ljava/lang/Object;)V", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {
    public static final <T> T a(SharedReference<T> sharedReference) {
        l.d(sharedReference, "$this$value");
        return sharedReference.a();
    }

    public static final <T> void a(SharedReference<T> sharedReference, T t) {
        l.d(sharedReference, "$this$value");
        sharedReference.a(t);
    }
}
