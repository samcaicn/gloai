package java.nio;

import java.util.Objects;
import libcore.io.Memory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteBufferAsCharBuffer extends CharBuffer {
    protected final ByteBuffer bb;
    protected final int byteOffset;
    private final ByteOrder order;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBufferAsCharBuffer(ByteBuffer bb, int mark, int pos, int lim, int cap, int off, ByteOrder order) {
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

    @Override // java.nio.CharBuffer, java.nio.Buffer
    Object base() {
        return this.bb.base();
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new ByteBufferAsCharBuffer(this.bb, -1, 0, rem, rem, ix(pos), this.order);
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new ByteBufferAsCharBuffer(this.bb, -1, 0, length, length, ix(index), this.order);
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer duplicate() {
        return new ByteBufferAsCharBuffer(this.bb, markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    @Override // java.nio.CharBuffer
    public CharBuffer asReadOnlyBuffer() {
        return new ByteBufferAsCharBuffer(this.bb.asReadOnlyBuffer(), markValue(), position(), limit(), capacity(), this.byteOffset, this.order);
    }

    private int ix(int i) {
        return (i << 1) + this.byteOffset;
    }

    @Override // java.nio.CharBuffer
    public char get() {
        return get(nextGetIndex());
    }

    @Override // java.nio.CharBuffer
    public char get(int i) {
        return this.bb.getCharUnchecked(ix(checkIndex(i)));
    }

    @Override // java.nio.CharBuffer
    public CharBuffer get(char[] dst, int off, int length) {
        Objects.checkFromIndexSize(off, length, dst.length);
        if (length > remaining()) {
            throw new BufferUnderflowException();
        }
        this.bb.getUnchecked(ix(this.position), dst, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer get(int index, char[] dst, int off, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, dst.length);
        this.bb.getUnchecked(ix(index), dst, off, length);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.CharBuffer
    public char getUnchecked(int i) {
        return this.bb.getCharUnchecked(ix(i));
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(char x) {
        throwIfReadOnly();
        put(nextPutIndex(), x);
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(int i, char x) {
        throwIfReadOnly();
        this.bb.putCharUnchecked(ix(checkIndex(i)), x);
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(char[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(off, length, src.length);
        if (length > remaining()) {
            throw new BufferOverflowException();
        }
        this.bb.putUnchecked(ix(this.position), src, off, length);
        this.position += length;
        return this;
    }

    @Override // java.nio.CharBuffer
    public CharBuffer put(int index, char[] src, int off, int length) {
        throwIfReadOnly();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(off, length, src.length);
        putUnchecked(index, src, off, length);
        return this;
    }

    private void putUnchecked(int index, char[] src, int off, int length) {
        this.bb.putUnchecked(ix(index), src, off, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.CharBuffer
    public void putBuffer(int pos, CharBuffer src, int srcPos, int n) {
        if (src.hb != null) {
            putUnchecked(pos, src.hb, src.offset + srcPos, n);
        } else if (order() == src.order() && (src instanceof ByteBufferAsCharBuffer)) {
            ByteBufferAsCharBuffer asSrc = (ByteBufferAsCharBuffer) src;
            this.bb.putBuffer(ix(pos), asSrc.bb, asSrc.ix(srcPos), n << 1);
        } else {
            super.putBuffer(pos, src, srcPos, n);
        }
    }

    @Override // java.nio.CharBuffer
    public CharBuffer compact() {
        throwIfReadOnly();
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (!(this.bb instanceof DirectByteBuffer)) {
            System.arraycopy((Object) this.bb.array(), ix(pos), (Object) this.bb.array(), ix(0), rem << 1);
        } else {
            Memory.memmove(this, 0, this, pos << 1, rem << 1);
        }
        position(rem);
        limit(capacity());
        discardMark();
        return this;
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public boolean isDirect() {
        return this.bb.isDirect();
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.CharBuffer
    public String toString(int start, int end) {
        Objects.checkFromToIndex(start, end, limit());
        int len = end - start;
        try {
            char[] ca = new char[len];
            CharBuffer cb = CharBuffer.wrap(ca);
            CharBuffer db = duplicate();
            db.position(start);
            db.limit(end);
            cb.put(db);
            return new String(ca);
        } catch (StringIndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.nio.CharBuffer, java.lang.CharSequence
    public CharBuffer subSequence(int start, int end) {
        int pos = position();
        int lim = limit();
        int pos2 = pos <= lim ? pos : lim;
        int len = lim - pos2;
        Objects.checkFromToIndex(start, end, len);
        return new ByteBufferAsCharBuffer(this.bb, -1, pos2 + start, pos2 + end, capacity(), this.byteOffset, this.order);
    }

    @Override // java.nio.CharBuffer
    public ByteOrder order() {
        return this.order;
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
