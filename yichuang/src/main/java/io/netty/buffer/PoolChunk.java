package io.netty.buffer;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class PoolChunk<T> implements PoolChunkMetric {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    public final PoolArena<T> arena;
    private final int chunkSize;
    private final byte[] depthMap;
    private int freeBytes;
    private final int log2ChunkSize;
    private final int maxOrder;
    private final int maxSubpageAllocs;
    public final T memory;
    private final byte[] memoryMap;
    public PoolChunk<T> next;
    public final int offset;
    private final int pageShifts;
    private final int pageSize;
    public PoolChunkList<T> parent;
    public PoolChunk<T> prev;
    private final int subpageOverflowMask;
    private final PoolSubpage<T>[] subpages;
    public final boolean unpooled;
    private final byte unusable;

    public PoolChunk(PoolArena<T> poolArena, T t2, int i2, int i3) {
        this.unpooled = true;
        this.arena = poolArena;
        this.memory = t2;
        this.offset = i3;
        this.memoryMap = null;
        this.depthMap = null;
        this.subpages = null;
        this.subpageOverflowMask = 0;
        this.pageSize = 0;
        this.pageShifts = 0;
        this.maxOrder = 0;
        this.unusable = (byte) (1 + 0);
        this.chunkSize = i2;
        this.log2ChunkSize = log2(i2);
        this.maxSubpageAllocs = 0;
    }

    public PoolChunk(PoolArena<T> poolArena, T t2, int i2, int i3, int i4, int i5, int i6) {
        this.unpooled = false;
        this.arena = poolArena;
        this.memory = t2;
        this.pageSize = i2;
        this.pageShifts = i4;
        this.maxOrder = i3;
        this.chunkSize = i5;
        this.offset = i6;
        this.unusable = (byte) (i3 + 1);
        this.log2ChunkSize = log2(i5);
        this.subpageOverflowMask = ~(i2 - 1);
        this.freeBytes = i5;
        int i7 = 1 << i3;
        this.maxSubpageAllocs = i7;
        byte[] bArr = new byte[i7 << 1];
        this.memoryMap = bArr;
        this.depthMap = new byte[bArr.length];
        int i8 = 1;
        for (int i9 = 0; i9 <= i3; i9++) {
            int i10 = 1 << i9;
            for (int i11 = 0; i11 < i10; i11++) {
                byte b2 = (byte) i9;
                this.memoryMap[i8] = b2;
                this.depthMap[i8] = b2;
                i8++;
            }
        }
        this.subpages = newSubpageArray(this.maxSubpageAllocs);
    }

    private int allocateNode(int i2) {
        int i3 = 1;
        int i4 = -(1 << i2);
        byte value = value(1);
        if (value > i2) {
            return -1;
        }
        while (true) {
            if (value >= i2 && (i3 & i4) != 0) {
                value(i3);
                setValue(i3, this.unusable);
                updateParentsAlloc(i3);
                return i3;
            }
            i3 <<= 1;
            value = value(i3);
            if (value > i2) {
                i3 ^= 1;
                value = value(i3);
            }
        }
    }

    private long allocateRun(int i2) {
        int allocateNode = allocateNode(this.maxOrder - (log2(i2) - this.pageShifts));
        if (allocateNode < 0) {
            return allocateNode;
        }
        this.freeBytes -= runLength(allocateNode);
        return allocateNode;
    }

    private long allocateSubpage(int i2) {
        PoolSubpage<T> findSubpagePoolHead = this.arena.findSubpagePoolHead(i2);
        synchronized (findSubpagePoolHead) {
            int allocateNode = allocateNode(this.maxOrder);
            if (allocateNode < 0) {
                return allocateNode;
            }
            PoolSubpage<T>[] poolSubpageArr = this.subpages;
            int i3 = this.pageSize;
            this.freeBytes -= i3;
            int subpageIdx = subpageIdx(allocateNode);
            PoolSubpage<T> poolSubpage = poolSubpageArr[subpageIdx];
            if (poolSubpage == null) {
                PoolSubpage<T> poolSubpage2 = new PoolSubpage<>(findSubpagePoolHead, this, allocateNode, runOffset(allocateNode), i3, i2);
                poolSubpageArr[subpageIdx] = poolSubpage2;
                poolSubpage = poolSubpage2;
            } else {
                poolSubpage.init(findSubpagePoolHead, i2);
            }
            return poolSubpage.allocate();
        }
    }

    private static int bitmapIdx(long j2) {
        return (int) (j2 >>> 32);
    }

    private byte depth(int i2) {
        return this.depthMap[i2];
    }

    private void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, long j2, int i2, int i3) {
        int memoryMapIdx = memoryMapIdx(j2);
        PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(memoryMapIdx)];
        int runOffset = runOffset(memoryMapIdx);
        int i4 = i2 & View.LAST_APP_AUTOFILL_ID;
        int i5 = poolSubpage.elemSize;
        pooledByteBuf.init(this, j2, runOffset + (i4 * i5) + this.offset, i3, i5, this.arena.parent.threadCache());
    }

    private static int log2(int i2) {
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    private static int memoryMapIdx(long j2) {
        return (int) j2;
    }

    private PoolSubpage<T>[] newSubpageArray(int i2) {
        return new PoolSubpage[i2];
    }

    private int runLength(int i2) {
        return 1 << (this.log2ChunkSize - depth(i2));
    }

    private int runOffset(int i2) {
        return ((1 << depth(i2)) ^ i2) * runLength(i2);
    }

    private void setValue(int i2, byte b2) {
        this.memoryMap[i2] = b2;
    }

    private int subpageIdx(int i2) {
        return i2 ^ this.maxSubpageAllocs;
    }

    private void updateParentsAlloc(int i2) {
        while (i2 > 1) {
            int i3 = i2 >>> 1;
            byte value = value(i2);
            byte value2 = value(i2 ^ 1);
            if (value >= value2) {
                value = value2;
            }
            setValue(i3, value);
            i2 = i3;
        }
    }

    private void updateParentsFree(int i2) {
        int depth = depth(i2) + 1;
        while (i2 > 1) {
            int i3 = i2 >>> 1;
            byte value = value(i2);
            byte value2 = value(i2 ^ 1);
            depth--;
            if (value == depth && value2 == depth) {
                setValue(i3, (byte) (depth - 1));
            } else {
                if (value >= value2) {
                    value = value2;
                }
                setValue(i3, value);
            }
            i2 = i3;
        }
    }

    private int usage(int i2) {
        if (i2 == 0) {
            return 100;
        }
        int i3 = (int) ((i2 * 100) / this.chunkSize);
        if (i3 == 0) {
            return 99;
        }
        return 100 - i3;
    }

    private byte value(int i2) {
        return this.memoryMap[i2];
    }

    public long allocate(int i2) {
        return (this.subpageOverflowMask & i2) != 0 ? allocateRun(i2) : allocateSubpage(i2);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int chunkSize() {
        return this.chunkSize;
    }

    public void destroy() {
        this.arena.destroyChunk(this);
    }

    public void free(long j2) {
        int memoryMapIdx = memoryMapIdx(j2);
        int bitmapIdx = bitmapIdx(j2);
        if (bitmapIdx != 0) {
            PoolSubpage<T> poolSubpage = this.subpages[subpageIdx(memoryMapIdx)];
            PoolSubpage<T> findSubpagePoolHead = this.arena.findSubpagePoolHead(poolSubpage.elemSize);
            synchronized (findSubpagePoolHead) {
                if (poolSubpage.free(findSubpagePoolHead, bitmapIdx & View.LAST_APP_AUTOFILL_ID)) {
                    return;
                }
            }
        }
        this.freeBytes += runLength(memoryMapIdx);
        setValue(memoryMapIdx, depth(memoryMapIdx));
        updateParentsFree(memoryMapIdx);
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int freeBytes() {
        int i2;
        synchronized (this.arena) {
            i2 = this.freeBytes;
        }
        return i2;
    }

    public void initBuf(PooledByteBuf<T> pooledByteBuf, long j2, int i2) {
        int memoryMapIdx = memoryMapIdx(j2);
        int bitmapIdx = bitmapIdx(j2);
        if (bitmapIdx != 0) {
            initBufWithSubpage(pooledByteBuf, j2, bitmapIdx, i2);
        } else {
            value(memoryMapIdx);
            pooledByteBuf.init(this, j2, runOffset(memoryMapIdx) + this.offset, i2, runLength(memoryMapIdx), this.arena.parent.threadCache());
        }
    }

    public void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, long j2, int i2) {
        initBufWithSubpage(pooledByteBuf, j2, bitmapIdx(j2), i2);
    }

    public String toString() {
        int i2;
        synchronized (this.arena) {
            i2 = this.freeBytes;
        }
        return "Chunk(" + Integer.toHexString(System.identityHashCode(this)) + ": " + usage(i2) + "%, " + (this.chunkSize - i2) + '/' + this.chunkSize + ')';
    }

    @Override // io.netty.buffer.PoolChunkMetric
    public int usage() {
        int i2;
        synchronized (this.arena) {
            i2 = this.freeBytes;
        }
        return usage(i2);
    }
}
