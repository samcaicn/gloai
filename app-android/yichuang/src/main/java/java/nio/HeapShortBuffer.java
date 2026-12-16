package java.nio;

import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class HeapShortBuffer extends ShortBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapShortBuffer(int cap, int lim) {
        this(cap, lim, false);
    }

    private HeapShortBuffer(int cap, int lim, boolean isReadOnly) {
        super(-1, 0, lim, cap, new short[cap], 0);
        this.isReadOnly = isReadOnly;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapShortBuffer(short[] buf, int off, int len) {
        this(buf, off, len, false);
    }

    private HeapShortBuffer(short[] buf, int off, int len, boolean isReadOnly) {
        super(-1, off, off + len, buf.length, buf, 0);
        this.isReadOnly = isReadOnly;
    }

    private HeapShortBuffer(short[] buf, int mark, int pos, int lim, int cap, int off, boolean isReadOnly) {
        super(mark, pos, lim, cap, buf, off);
        this.isReadOnly = isReadOnly;
    }

    @Override // java.nio.ShortBuffer, java.nio.Buffer
    public ShortBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new HeapShortBuffer(this.hb, -1, 0, rem, rem, pos + this.offset, this.isReadOnly);
    }

    @Override // java.nio.ShortBuffer, java.nio.Buffer
    public ShortBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new HeapShortBuffer(this.hb, -1, 0, length, length, index + this.offset, this.isReadOnly);
    }

    @Override // java.nio.ShortBuffer, java.nio.Buffer
    public ShortBuffer duplicate() {
        return new HeapShortBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, this.isReadOnly);
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer asReadOnlyBuffer() {
        return new HeapShortBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, true);
    }

    private int ix(int i) {
        return this.offset + i;
    }

    @Override // java.nio.ShortBuffer
    public short get() {
        return this.hb[ix(nextGetIndex())];
    }

    @Override // java.nio.ShortBuffer
    public short get(int i) {
        return this.hb[ix(checkIndex(i))];
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer get(short[] dst, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(offset, length, dst.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferUnderflowException();
        }
        System.arraycopy((Object) this.hb, ix(pos), (Object) dst, offset, length);
        position(pos + length);
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer get(int index, short[] dst, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        System.arraycopy((Object) this.hb, ix(index), (Object) dst, offset, length);
        return this;
    }

    @Override // java.nio.ShortBuffer, java.nio.Buffer
    public boolean isDirect() {
        return false;
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(short x) {
        throwIfReadOnly();
        this.hb[ix(nextPutIndex())] = x;
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(int i, short x) {
        throwIfReadOnly();
        this.hb[ix(checkIndex(i))] = x;
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(short[] src, int offset, int length) {
        throwIfReadOnly();
        checkScope();
        Objects.checkFromIndexSize(offset, length, src.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferOverflowException();
        }
        System.arraycopy((Object) src, offset, (Object) this.hb, ix(pos), length);
        position(pos + length);
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(ShortBuffer src) {
        checkScope();
        if (src == this) {
            throw createSameBufferException();
        }
        throwIfReadOnly();
        if (src instanceof HeapShortBuffer) {
            HeapShortBuffer sb = (HeapShortBuffer) src;
            int n = sb.remaining();
            if (n > remaining()) {
                throw new BufferOverflowException();
            }
            System.arraycopy((Object) sb.hb, sb.ix(sb.position()), (Object) this.hb, ix(position()), n);
            sb.position(sb.position() + n);
            position(position() + n);
        } else if (src.isDirect()) {
            int n2 = src.remaining();
            if (n2 > remaining()) {
                throw new BufferOverflowException();
            }
            src.get(this.hb, ix(position()), n2);
            position(position() + n2);
        } else {
            super.put(src);
        }
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(int index, ShortBuffer src, int offset, int length) {
        checkScope();
        super.put(index, src, offset, length);
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer put(int index, short[] src, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        throwIfReadOnly();
        System.arraycopy((Object) src, offset, (Object) this.hb, ix(index), length);
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ShortBuffer compact() {
        throwIfReadOnly();
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        System.arraycopy((Object) this.hb, ix(pos), (Object) this.hb, ix(0), rem);
        position(rem);
        limit(capacity());
        discardMark();
        return this;
    }

    @Override // java.nio.ShortBuffer
    public ByteOrder order() {
        return ByteOrder.nativeOrder();
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
