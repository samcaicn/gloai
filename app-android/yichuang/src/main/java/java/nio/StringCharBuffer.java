package java.nio;

import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class StringCharBuffer extends CharBuffer {
    CharSequence str;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StringCharBuffer(CharSequence s, int start, int end) {
        super(-1, start, end, s.length());
        int n = s.length();
        Objects.checkFromToIndex(start, end, n);
        this.str = s;
        this.isReadOnly = true;
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new StringCharBuffer(this.str, -1, 0, rem, rem, this.offset + pos);
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new StringCharBuffer(this.str, -1, 0, length, length, this.offset + index);
    }

    private StringCharBuffer(CharSequence s, int mark, int pos, int limit, int cap, int offset) {
        super(mark, pos, limit, cap, null, offset);
        this.str = s;
        this.isReadOnly = true;
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public CharBuffer duplicate() {
        return new StringCharBuffer(this.str, markValue(), position(), limit(), capacity(), this.offset);
    }

    @Override // java.nio.CharBuffer
    public CharBuffer asReadOnlyBuffer() {
        return duplicate();
    }

    @Override // java.nio.CharBuffer
    public final char get() {
        return this.str.charAt(nextGetIndex() + this.offset);
    }

    @Override // java.nio.CharBuffer
    public final char get(int index) {
        return this.str.charAt(checkIndex(index) + this.offset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.CharBuffer
    public char getUnchecked(int index) {
        return this.str.charAt(this.offset + index);
    }

    @Override // java.nio.CharBuffer
    public final CharBuffer put(char c) {
        throw new ReadOnlyBufferException();
    }

    @Override // java.nio.CharBuffer
    public final CharBuffer put(int index, char c) {
        throw new ReadOnlyBufferException();
    }

    @Override // java.nio.CharBuffer
    public final CharBuffer compact() {
        throw new ReadOnlyBufferException();
    }

    @Override // java.nio.Buffer
    public final boolean isReadOnly() {
        return true;
    }

    @Override // java.nio.CharBuffer
    final String toString(int start, int end) {
        return this.str.subSequence(this.offset + start, this.offset + end).toString();
    }

    @Override // java.nio.CharBuffer, java.lang.CharSequence
    public final CharBuffer subSequence(int start, int end) {
        try {
            int pos = position();
            return new StringCharBuffer(this.str, -1, pos + checkIndex(start, pos), pos + checkIndex(end, pos), capacity(), this.offset);
        } catch (IllegalArgumentException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.nio.CharBuffer, java.nio.Buffer
    public boolean isDirect() {
        return false;
    }

    @Override // java.nio.CharBuffer
    public ByteOrder order() {
        return ByteOrder.nativeOrder();
    }

    @Override // java.nio.CharBuffer
    ByteOrder charRegionOrder() {
        return null;
    }

    @Override // java.nio.CharBuffer
    boolean isAddressable() {
        return false;
    }

    @Override // java.nio.CharBuffer
    public boolean equals(Object ob) {
        if (this == ob) {
            return true;
        }
        if (!(ob instanceof CharBuffer)) {
            return false;
        }
        CharBuffer that = (CharBuffer) ob;
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        return thisRem >= 0 && thisRem == thatRem && BufferMismatch.mismatch(this, thisPos, that, thatPos, thisRem) < 0;
    }

    @Override // java.nio.CharBuffer, java.lang.Comparable
    public int compareTo(CharBuffer that) {
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        int length = Math.min(thisRem, thatRem);
        if (length < 0) {
            return -1;
        }
        int i = BufferMismatch.mismatch(this, thisPos, that, thatPos, length);
        if (i >= 0) {
            return Character.compare(get(thisPos + i), that.get(thatPos + i));
        }
        return thisRem - thatRem;
    }
}
