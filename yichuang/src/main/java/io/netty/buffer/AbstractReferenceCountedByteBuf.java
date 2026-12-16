package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class AbstractReferenceCountedByteBuf extends AbstractByteBuf {
    private static final long REFCNT_FIELD_OFFSET;
    private static final AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> refCntUpdater = AtomicIntegerFieldUpdater.newUpdater(AbstractReferenceCountedByteBuf.class, "refCnt");
    private volatile int refCnt;

    static {
        long j2 = -1;
        try {
            if (PlatformDependent.hasUnsafe()) {
                j2 = PlatformDependent.objectFieldOffset(AbstractReferenceCountedByteBuf.class.getDeclaredField("refCnt"));
            }
        } catch (Throwable unused) {
        }
        REFCNT_FIELD_OFFSET = j2;
    }

    public AbstractReferenceCountedByteBuf(int i2) {
        super(i2);
        this.refCnt = 2;
    }

    private int nonVolatileRawCnt() {
        long j2 = REFCNT_FIELD_OFFSET;
        return j2 != -1 ? PlatformDependent.getInt(this, j2) : refCntUpdater.get(this);
    }

    private static int realRefCnt(int i2) {
        if ((i2 & 1) != 0) {
            return 0;
        }
        return i2 >>> 1;
    }

    private boolean release0(int i2) {
        int nonVolatileRawCnt = nonVolatileRawCnt();
        int liveRealCnt = toLiveRealCnt(nonVolatileRawCnt, i2);
        if (i2 == liveRealCnt) {
            if (refCntUpdater.compareAndSet(this, nonVolatileRawCnt, 1)) {
                deallocate();
                return true;
            }
            return retryRelease0(i2);
        }
        return releaseNonFinal0(i2, nonVolatileRawCnt, liveRealCnt);
    }

    private boolean releaseNonFinal0(int i2, int i3, int i4) {
        if (i2 >= i4 || !refCntUpdater.compareAndSet(this, i3, i3 - (i2 << 1))) {
            return retryRelease0(i2);
        }
        return false;
    }

    private ByteBuf retain0(int i2) {
        int i3 = i2 << 1;
        AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> atomicIntegerFieldUpdater = refCntUpdater;
        int andAdd = atomicIntegerFieldUpdater.getAndAdd(this, i3);
        if ((andAdd & 1) != 0) {
            throw new IllegalReferenceCountException(0, i2);
        }
        if ((andAdd > 0 || andAdd + i3 < 0) && (andAdd < 0 || andAdd + i3 >= andAdd)) {
            return this;
        }
        atomicIntegerFieldUpdater.getAndAdd(this, -i3);
        throw new IllegalReferenceCountException(realRefCnt(andAdd), i2);
    }

    private boolean retryRelease0(int i2) {
        while (true) {
            AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> atomicIntegerFieldUpdater = refCntUpdater;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int liveRealCnt = toLiveRealCnt(i3, i2);
            if (i2 == liveRealCnt) {
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, 1)) {
                    deallocate();
                    return true;
                }
            } else if (i2 < liveRealCnt) {
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - (i2 << 1))) {
                    return false;
                }
            } else {
                throw new IllegalReferenceCountException(liveRealCnt, -i2);
            }
            Thread.yield();
        }
    }

    private static int toLiveRealCnt(int i2, int i3) {
        if ((i2 & 1) == 0) {
            return i2 >>> 1;
        }
        throw new IllegalReferenceCountException(0, -i3);
    }

    public abstract void deallocate();

    @Override // io.netty.buffer.AbstractByteBuf
    public int internalRefCnt() {
        return realRefCnt(nonVolatileRawCnt());
    }

    @Override // io.netty.util.ReferenceCounted
    public int refCnt() {
        return realRefCnt(refCntUpdater.get(this));
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release() {
        return release0(1);
    }

    public final void setRefCnt(int i2) {
        refCntUpdater.set(this, i2 << 1);
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release(int i2) {
        return release0(ObjectUtil.checkPositive(i2, "decrement"));
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf retain() {
        return retain0(1);
    }

    @Override // io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public ByteBuf retain(int i2) {
        return retain0(ObjectUtil.checkPositive(i2, "increment"));
    }
}
