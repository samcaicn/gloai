package java.nio;

import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class HeapIntBuffer extends IntBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapIntBuffer(int cap, int lim) {
        this(cap, lim, false);
    }

    private HeapIntBuffer(int cap, int lim, boolean isReadOnly) {
        super(-1, 0, lim, cap, new int[cap], 0);
        this.isReadOnly = isReadOnly;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapIntBuffer(int[] buf, int off, int len) {
        this(buf, off, len, false);
    }

    private HeapIntBuffer(int[] buf, int off, int len, boolean isReadOnly) {
        super(-1, off, off + len, buf.length, buf, 0);
        this.isReadOnly = isReadOnly;
    }

    private HeapIntBuffer(int[] buf, int mark, int pos, int lim, int cap, int off, boolean isReadOnly) {
        super(mark, pos, lim, cap, buf, off);
        this.isReadOnly = isReadOnly;
    }

    @Override // java.nio.IntBuffer, java.nio.Buffer
    public IntBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new HeapIntBuffer(this.hb, -1, 0, rem, rem, pos + this.offset, this.isReadOnly);
    }

    @Override // java.nio.IntBuffer, java.nio.Buffer
    public IntBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new HeapIntBuffer(this.hb, -1, 0, length, length, index + this.offset, this.isReadOnly);
    }

    @Override // java.nio.IntBuffer, java.nio.Buffer
    public IntBuffer duplicate() {
        return new HeapIntBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, this.isReadOnly);
    }

    @Override // java.nio.IntBuffer
    public IntBuffer asReadOnlyBuffer() {
        return new HeapIntBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, true);
    }

    private int ix(int i) {
        return this.offset + i;
    }

    @Override // java.nio.IntBuffer
    public int get() {
        return this.hb[ix(nextGetIndex())];
    }

    @Override // java.nio.IntBuffer
    public int get(int i) {
        return this.hb[ix(checkIndex(i))];
    }

    @Override // java.nio.IntBuffer
    public IntBuffer get(int[] dst, int offset, int length) {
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

    @Override // java.nio.IntBuffer
    public IntBuffer get(int index, int[] dst, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        System.arraycopy((Object) this.hb, ix(index), (Object) dst, offset, length);
        return this;
    }

    @Override // java.nio.IntBuffer, java.nio.Buffer
    public boolean isDirect() {
        return false;
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.IntBuffer
    public IntBuffer put(int x) {
        throwIfReadOnly();
        this.hb[ix(nextPutIndex())] = x;
        return this;
    }

    @Override // java.nio.IntBuffer
    public IntBuffer put(int i, int x) {
        throwIfReadOnly();
        this.hb[ix(checkIndex(i))] = x;
        return this;
    }

    @Override // java.nio.IntBuffer
    public IntBuffer put(int[] src, int offset, int length) {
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

    @Override // java.nio.IntBuffer
    public IntBuffer put(IntBuffer src) {
        checkScope();
        if (src == this) {
            throw createSameBufferException();
        }
        throwIfReadOnly();
        if (src instanceof HeapIntBuffer) {
            HeapIntBuffer sb = (HeapIntBuffer) src;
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

    @Override // java.nio.IntBuffer
    public IntBuffer put(int index, IntBuffer src, int offset, int length) {
        checkScope();
        super.put(index, src, offset, length);
        return this;
    }

    @Override // java.nio.IntBuffer
    public IntBuffer put(int index, int[] src, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        throwIfReadOnly();
        System.arraycopy((Object) src, offset, (Object) this.hb, ix(index), length);
        return this;
    }

    @Override // java.nio.IntBuffer
    public IntBuffer compact() {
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

    @Override // java.nio.IntBuffer
    public ByteOrder order() {
        return ByteOrder.nativeOrder();
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
