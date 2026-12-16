package java.nio;

import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class HeapCharBuffer extends CharBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapCharBuffer(int cap, int lim) {
        this(cap, lim, false);
    }

    private HeapCharBuffer(int cap, int lim, boolean isReadOnly) {
        super(-1, 0, lim, cap, new char[cap], 0);
        this.isReadOnly = isReadOnly;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapCharBuffer(char[] buf, int off, int len) {
        this(buf, off, len, false);
    }

    private HeapCharBuffer(char[] buf, int off, int len, boolean isReadOnly) {
        super(-1, off, off + len, buf.length, buf, 0);
        this.isReadOnly = isReadOnly;
    }

    private HeapCharBuffer(char[] buf, int mark, int pos, int lim, int cap, int off, boolean isReadOnly) {
        super(mark, pos, lim, cap, buf, off);
        this.isReadOnly = isReadOnly;
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new HeapCharBuffer(this.hb, -1, 0, rem, rem, pos + this.offset, this.isReadOnly);
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new HeapCharBuffer(this.hb, -1, 0, length, length, index + this.offset, this.isReadOnly);
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer duplicate() {
        return new HeapCharBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, this.isReadOnly);
    }

    @Override // java.nio.CharBuffer
    public CharBuffer asReadOnlyBuffer() {
        return new HeapCharBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, true);
    }

    private int ix(int i) {
        return this.offset + i;
    }

    @Override // java.nio.CharBuffer
    public char get() {
        return this.hb[ix(nextGetIndex())];
    }

    @Override // java.nio.CharBuffer
    public char get(int i) {
        return this.hb[ix(checkIndex(i))];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.CharBuffer
    public char getUnchecked(int i) {
        return this.hb[ix(i)];
    }

    @Override // java.nio.CharBuffer
    public CharBuffer get(char[] dst, int offset, int length) {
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

    @Override // java.nio.CharBuffer
    public CharBuffer get(int index, char[] dst, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        System.arraycopy((Object) this.hb, ix(index), (Object) dst, offset, length);
        return this;
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public boolean isDirect() {
        return false;
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(char x) {
        throwIfReadOnly();
        this.hb[ix(nextPutIndex())] = x;
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(int i, char x) {
        throwIfReadOnly();
        this.hb[ix(checkIndex(i))] = x;
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(char[] src, int offset, int length) {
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

    @Override // java.nio.CharBuffer
    public CharBuffer put(CharBuffer src) {
        checkScope();
        if (src == this) {
            throw createSameBufferException();
        }
        throwIfReadOnly();
        if (src instanceof HeapCharBuffer) {
            HeapCharBuffer sb = (HeapCharBuffer) src;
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

    @Override // java.nio.CharBuffer
    public CharBuffer put(int index, CharBuffer src, int offset, int length) {
        checkScope();
        super.put(index, src, offset, length);
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(int index, char[] src, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        throwIfReadOnly();
        System.arraycopy((Object) src, offset, (Object) this.hb, ix(index), length);
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(String src, int start, int end) {
        checkScope();
        int length = end - start;
        Objects.checkFromIndexSize(start, length, src.length());
        throwIfReadOnly();
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (length > rem) {
            throw new BufferOverflowException();
        }
        src.getChars(start, end, this.hb, ix(pos));
        position(pos + length);
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer compact() {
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

    @Override // java.nio.CharBuffer
    String toString(int start, int end) {
        try {
            return new String(this.hb, this.offset + start, end - start);
        } catch (StringIndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.nio.CharBuffer, java.lang.CharSequence
    public CharBuffer subSequence(int start, int end) {
        int pos = position();
        Objects.checkFromToIndex(start, end, limit() - pos);
        return new HeapCharBuffer(this.hb, -1, pos + start, pos + end, capacity(), this.offset, this.isReadOnly);
    }

    @Override // java.nio.CharBuffer
    public ByteOrder order() {
        return ByteOrder.nativeOrder();
    }

    @Override // java.nio.CharBuffer
    ByteOrder charRegionOrder() {
        return order();
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
