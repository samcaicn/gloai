package c.a.concurrent.lock;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AtomicInt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"value", "", "Lbytekn/foundation/concurrent/lock/AtomicInt;", "getValue", "(Lbytekn/foundation/concurrent/lock/AtomicInt;)I", "setValue", "(Lbytekn/foundation/concurrent/lock/AtomicInt;I)V", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {
    public static final int a(AtomicInt atomicInt) {
        l.d(atomicInt, "$this$value");
        return atomicInt.a();
    }

    public static final void a(AtomicInt atomicInt, int i) {
        l.d(atomicInt, "$this$value");
        atomicInt.a(i);
    }
}
