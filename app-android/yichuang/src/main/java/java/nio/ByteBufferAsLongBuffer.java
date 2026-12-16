package java.nio;

import java.util.Objects;
import libcore.io.Memory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteBufferAsLongBuffer extends LongBuffer {
    protected final ByteBuffer bb;
    protected final int byteOffset;
    private final ByteOrder order;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBufferAsLongBuffer(ByteBuffer bb, int mark, int pos, int lim, int cap, int off, ByteOrder order) {
        super(mark, pos, lim, cap);
        this.bb = bb.duplicate();
        this.isReadOnly = bb.isReadOnly;
        if (bb instanceof DirectByteBuffer) {
            this.address = bb.address + off;
        }
        this.bb.order(order);
        this.order = order;
        this.byteOffset = off;
    }

    @Override // java.nio.LongBuffer, java.nio.Buffer
    Object base() {
        return this.bb.base();
    }

    @Override // java.nio.LongBuffer, java.nio.Buffer
    public LongBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new ByteBufferAsLongBuffer(this.bb, -1, 0, rem, rem, ix(pos), this.order);
    }

    @Override // java.nio.LongBuffer, java.nio.Buffer
    public LongBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new ByteBufferAsLongBuffer(this.bb, -1, 0, length, length, ix(index), this.order);
    }

    @Override // java.nio.LongBuffer, java.nio.Buffer
    public LongBuffer duplicate() {
        return new ByteBufferAsLongBuffer(this.bb, markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    @Override // java.nio.LongBuffer
    public LongBuffer asReadOnlyBuffer() {
        return new ByteBufferAsLongBuffer(this.bb.asReadOnlyBuffer(), markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    private int ix(int i) {
        return (i << 3) + this.byteOffset;
    }

    @Override // java.nio.LongBuffer
    public long get() {
        return get(nextGetIndex());
    }

    @Override // java.nio.LongBuffer
    public long get(int i) {
        return this.bb.getLongUnchecked(ix(checkIndex(i)));
    }

    @Override // java.nio.LongBuffer
    public LongBuffer get(long[] dst, int off, int length) {
        Objects.checkFromIndexSize(off, length, dst.length);
        if (length > remaining()) {
            throw new BufferUnderflowException();
        }
        this.bb.getUnchecked(ix(this.position), dst, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.LongBuffer
    public LongBuffer get(int index, long[] dst, int off, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, dst.length);
        this.bb.getUnchecked(ix(index), dst, off, length);
        return this;
    }

    @Override // java.nio.LongBuffer
    public LongBuffer put(long x) {
        throwIfReadOnly();
        put(nextPutIndex(), x);
        return this;
    }

    @Override // java.nio.LongBuffer
    public LongBuffer put(int i, long x) {
        throwIfReadOnly();
        this.bb.putLongUnchecked(ix(checkIndex(i)), x);
        return this;
    }

    @Override // java.nio.LongBuffer
    public LongBuffer put(long[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(off, length, src.length);
        if (length > remaining()) {
            throw new BufferOverflowException();
        }
        this.bb.putUnchecked(ix(this.position), src, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.LongBuffer
    public LongBuffer put(int index, long[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, src.length);
        putUnchecked(index, src, off, length);
        return this;
    }

    private void putUnchecked(int index, long[] src, int off, int length) {
        this.bb.putUnchecked(ix(index), src, off, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.LongBuffer
    public void putBuffer(int pos, LongBuffer src, int srcPos, int n) {
        if (src.hb != null) {
            putUnchecked(pos, src.hb, src.offset + srcPos, n);
        } else if (order() == src.order() && (src instanceof ByteBufferAsLongBuffer)) {
            ByteBufferAsLongBuffer asSrc = (ByteBufferAsLongBuffer) src;
            this.bb.putBuffer(ix(pos), asSrc.bb, asSrc.ix(srcPos), n << 3);
        } else {
            super.putBuffer(pos, src, srcPos, n);
        }
    }

    @Override // java.nio.LongBuffer
    public LongBuffer compact() {
        throwIfReadOnly();
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (!(this.bb instanceof DirectByteBuffer)) {
            System.arraycopy((Object) this.bb.array(), ix(pos), (Object) this.bb.array(), ix(0), rem << 3);
        } else {
            Memory.memmove(this, 0, this, pos << 3, rem << 3);
        }
        position(rem);
        limit(capacity());
        discardMark();
        return this;
    }

    @Override // java.nio.LongBuffer, java.nio.Buffer
    public boolean isDirect() {
        return this.bb.isDirect();
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.LongBuffer
    public ByteOrder order() {
        return this.order;
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
