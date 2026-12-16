package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;

/* compiled from: MpscChunkedAtomicArrayQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class MpscChunkedAtomicArrayQueueColdProducerFields<E> extends BaseMpscLinkedAtomicArrayQueue<E> {
    public final long maxQueueCapacity;

    public MpscChunkedAtomicArrayQueueColdProducerFields(int i2, int i3) {
        super(i2);
        RangeUtil.checkGreaterThanOrEqual(i3, 4, "maxCapacity");
        RangeUtil.checkLessThan(Pow2.roundToPowerOfTwo(i2), Pow2.roundToPowerOfTwo(i3), "initialCapacity");
        this.maxQueueCapacity = Pow2.roundToPowerOfTwo(i3) << 1;
    }
}
