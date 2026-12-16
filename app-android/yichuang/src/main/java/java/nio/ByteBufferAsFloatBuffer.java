package java.nio;

import java.util.Objects;
import libcore.io.Memory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteBufferAsFloatBuffer extends FloatBuffer {
    protected final ByteBuffer bb;
    protected final int byteOffset;
    private final ByteOrder order;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBufferAsFloatBuffer(ByteBuffer bb, int mark, int pos, int lim, int cap, int off, ByteOrder order) {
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

    @Override // java.nio.FloatBuffer, java.nio.Buffer
    Object base() {
        return this.bb.base();
    }

    @Override // java.nio.FloatBuffer, java.nio.Buffer
    public FloatBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new ByteBufferAsFloatBuffer(this.bb, -1, 0, rem, rem, ix(pos), this.order);
    }

    @Override // java.nio.FloatBuffer, java.nio.Buffer
    public FloatBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new ByteBufferAsFloatBuffer(this.bb, -1, 0, length, length, ix(index), this.order);
    }

    @Override // java.nio.FloatBuffer, java.nio.Buffer
    public FloatBuffer duplicate() {
        return new ByteBufferAsFloatBuffer(this.bb, markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer asReadOnlyBuffer() {
        return new ByteBufferAsFloatBuffer(this.bb.asReadOnlyBuffer(), markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    private int ix(int i) {
        return (i << 2) + this.byteOffset;
    }

    @Override // java.nio.FloatBuffer
    public float get() {
        return get(nextGetIndex());
    }

    @Override // java.nio.FloatBuffer
    public float get(int i) {
        return this.bb.getFloatUnchecked(ix(checkIndex(i)));
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer get(float[] dst, int off, int length) {
        Objects.checkFromIndexSize(off, length, dst.length);
        if (length > remaining()) {
            throw new BufferUnderflowException();
        }
        this.bb.getUnchecked(ix(this.position), dst, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer get(int index, float[] dst, int off, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, dst.length);
        this.bb.getUnchecked(ix(index), dst, off, length);
        return this;
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer put(float x) {
        throwIfReadOnly();
        put(nextPutIndex(), x);
        return this;
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer put(int i, float x) {
        throwIfReadOnly();
        this.bb.putFloatUnchecked(ix(checkIndex(i)), x);
        return this;
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer put(float[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(off, length, src.length);
        if (length > remaining()) {
            throw new BufferOverflowException();
        }
        this.bb.putUnchecked(ix(this.position), src, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer put(int index, float[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, src.length);
        putUnchecked(index, src, off, length);
        return this;
    }

    private void putUnchecked(int index, float[] src, int off, int length) {
        this.bb.putUnchecked(ix(index), src, off, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.FloatBuffer
    public void putBuffer(int pos, FloatBuffer src, int srcPos, int n) {
        if (src.hb != null) {
            putUnchecked(pos, src.hb, src.offset + srcPos, n);
        } else if (order() == src.order() && (src instanceof ByteBufferAsFloatBuffer)) {
            ByteBufferAsFloatBuffer asSrc = (ByteBufferAsFloatBuffer) src;
            this.bb.putBuffer(ix(pos), asSrc.bb, asSrc.ix(srcPos), n << 2);
        } else {
            super.putBuffer(pos, src, srcPos, n);
        }
    }

    @Override // java.nio.FloatBuffer
    public FloatBuffer compact() {
        throwIfReadOnly();
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (!(this.bb instanceof DirectByteBuffer)) {
            System.arraycopy((Object) this.bb.array(), ix(pos), (Object) this.bb.array(), ix(0), rem << 2);
        } else {
            Memory.memmove(this, 0, this, pos << 2, rem << 2);
        }
        position(rem);
        limit(capacity());
        discardMark();
        return this;
    }

    @Override // java.nio.FloatBuffer, java.nio.Buffer
    public boolean isDirect() {
        return this.bb.isDirect();
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.FloatBuffer
    public ByteOrder order() {
        return this.order;
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
