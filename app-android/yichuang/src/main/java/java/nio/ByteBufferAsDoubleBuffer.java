package java.nio;

import java.util.Objects;
import libcore.io.Memory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteBufferAsDoubleBuffer extends DoubleBuffer {
    protected final ByteBuffer bb;
    protected final int byteOffset;
    private final ByteOrder order;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBufferAsDoubleBuffer(ByteBuffer bb, int mark, int pos, int lim, int cap, int off, ByteOrder order) {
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

    @Override // java.nio.DoubleBuffer, java.nio.Buffer
    Object base() {
        return this.bb.base();
    }

    @Override // java.nio.DoubleBuffer, java.nio.Buffer
    public DoubleBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new ByteBufferAsDoubleBuffer(this.bb, -1, 0, rem, rem, ix(pos), this.order);
    }

    @Override // java.nio.DoubleBuffer, java.nio.Buffer
    public DoubleBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new ByteBufferAsDoubleBuffer(this.bb, -1, 0, length, length, ix(index), this.order);
    }

    @Override // java.nio.DoubleBuffer, java.nio.Buffer
    public DoubleBuffer duplicate() {
        return new ByteBufferAsDoubleBuffer(this.bb, markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer asReadOnlyBuffer() {
        return new ByteBufferAsDoubleBuffer(this.bb.asReadOnlyBuffer(), markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    private int ix(int i) {
        return (i << 3) + this.byteOffset;
    }

    @Override // java.nio.DoubleBuffer
    public double get() {
        return get(nextGetIndex());
    }

    @Override // java.nio.DoubleBuffer
    public double get(int i) {
        return this.bb.getDoubleUnchecked(ix(checkIndex(i)));
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer get(double[] dst, int off, int length) {
        Objects.checkFromIndexSize(off, length, dst.length);
        if (length > remaining()) {
            throw new BufferUnderflowException();
        }
        this.bb.getUnchecked(ix(this.position), dst, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer get(int index, double[] dst, int off, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, dst.length);
        this.bb.getUnchecked(ix(index), dst, off, length);
        return this;
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer put(double x) {
        throwIfReadOnly();
        put(nextPutIndex(), x);
        return this;
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer put(int i, double x) {
        throwIfReadOnly();
        this.bb.putDoubleUnchecked(ix(checkIndex(i)), x);
        return this;
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer put(double[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(off, length, src.length);
        if (length > remaining()) {
            throw new BufferOverflowException();
        }
        this.bb.putUnchecked(ix(this.position), src, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer put(int index, double[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, src.length);
        putUnchecked(index, src, off, length);
        return this;
    }

    private void putUnchecked(int index, double[] src, int off, int length) {
        this.bb.putUnchecked(ix(index), src, off, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.DoubleBuffer
    public void putBuffer(int pos, DoubleBuffer src, int srcPos, int n) {
        if (src.hb != null) {
            putUnchecked(pos, src.hb, src.offset + srcPos, n);
        } else if (order() == src.order() && (src instanceof ByteBufferAsDoubleBuffer)) {
            ByteBufferAsDoubleBuffer asSrc = (ByteBufferAsDoubleBuffer) src;
            this.bb.putBuffer(ix(pos), asSrc.bb, asSrc.ix(srcPos), n << 3);
        } else {
            super.putBuffer(pos, src, srcPos, n);
        }
    }

    @Override // java.nio.DoubleBuffer
    public DoubleBuffer compact() {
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

    @Override // java.nio.DoubleBuffer, java.nio.Buffer
    public boolean isDirect() {
        return this.bb.isDirect();
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.DoubleBuffer
    public ByteOrder order() {
        return this.order;
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
