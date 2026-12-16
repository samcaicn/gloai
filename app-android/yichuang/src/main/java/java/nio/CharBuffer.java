package java.nio;

import java.io.IOException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CharBuffer extends Buffer implements Comparable<CharBuffer>, Appendable, CharSequence, Readable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long ARRAY_BASE_OFFSET = UNSAFE.arrayBaseOffset(char[].class);
    private static final int ELEMENT_SIZE_SHIFT = 1;
    final char[] hb;
    boolean isReadOnly;
    final int offset;

    public abstract CharBuffer asReadOnlyBuffer();

    abstract ByteOrder charRegionOrder();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer clear() {
        return (CharBuffer) clear();
    }

    public abstract CharBuffer compact();

    @Override // java.nio.Buffer
    public abstract CharBuffer duplicate();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer flip() {
        return (CharBuffer) flip();
    }

    public abstract char get();

    public abstract char get(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract char getUnchecked(int i);

    @Override // java.nio.Buffer
    public abstract boolean isDirect();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer limit(int i) {
        return (CharBuffer) limit(i);
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer mark() {
        return (CharBuffer) mark();
    }

    public abstract ByteOrder order();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer position(int i) {
        return (CharBuffer) position(i);
    }

    public abstract CharBuffer put(char c);

    public abstract CharBuffer put(int i, char c);

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer reset() {
        return (CharBuffer) reset();
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ CharBuffer rewind() {
        return (CharBuffer) rewind();
    }

    @Override // java.nio.Buffer
    public abstract CharBuffer slice();

    @Override // java.nio.Buffer
    public abstract CharBuffer slice(int i, int i2);

    @Override // java.lang.CharSequence
    public abstract CharBuffer subSequence(int i, int i2);

    abstract String toString(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharBuffer(int mark, int pos, int lim, int cap, char[] hb, int offset) {
        super(mark, pos, lim, cap, 1);
        this.hb = hb;
        this.offset = offset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharBuffer(int mark, int pos, int lim, int cap) {
        this(mark, pos, lim, cap, null, 0);
    }

    @Override // java.nio.Buffer
    Object base() {
        return this.hb;
    }

    public static CharBuffer allocate(int capacity) {
        if (capacity < 0) {
            throw createCapacityException(capacity);
        }
        return new HeapCharBuffer(capacity, capacity);
    }

    public static CharBuffer wrap(char[] array, int offset, int length) {
        try {
            return new HeapCharBuffer(array, offset, length);
        } catch (IllegalArgumentException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static CharBuffer wrap(char[] array) {
        return wrap(array, 0, array.length);
    }

    @Override // java.lang.Readable
    public int read(CharBuffer target) throws IOException {
        Objects.requireNonNull(target);
        int limit = limit();
        int pos = position();
        int remaining = limit - pos;
        if (remaining <= 0) {
            return -1;
        }
        int targetRemaining = target.remaining();
        if (targetRemaining <= 0) {
            return 0;
        }
        int n = Math.min(remaining, targetRemaining);
        if (targetRemaining < remaining) {
            limit(pos + n);
        }
        if (n > 0) {
            try {
                target.put(this);
            } finally {
                limit(limit);
            }
        }
        return n;
    }

    public static CharBuffer wrap(CharSequence csq, int start, int end) {
        try {
            return new StringCharBuffer(csq, start, end);
        } catch (IllegalArgumentException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static CharBuffer wrap(CharSequence csq) {
        return wrap(csq, 0, csq.length());
    }

    public CharBuffer get(char[] dst, int offset, int length) {
        Objects.checkFromIndexSize(offset, length, dst.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferUnderflowException();
        }
        getArray(pos, dst, offset, length);
        position(pos + length);
        return this;
    }

    public CharBuffer get(char[] dst) {
        return get(dst, 0, dst.length);
    }

    public CharBuffer get(int index, char[] dst, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        getArray(index, dst, offset, length);
        return this;
    }

    public CharBuffer get(int index, char[] dst) {
        return get(index, dst, 0, dst.length);
    }

    private CharBuffer getArray(int index, char[] dst, int offset, int length) {
        int end = offset + length;
        int i = offset;
        int j = index;
        while (i < end) {
            dst[i] = get(j);
            i++;
            j++;
        }
        return this;
    }

    public CharBuffer put(CharBuffer src) {
        if (src == this) {
            throw createSameBufferException();
        }
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        int srcPos = src.position();
        int srcLim = src.limit();
        int srcRem = srcPos <= srcLim ? srcLim - srcPos : 0;
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        if (srcRem > rem) {
            throw new BufferOverflowException();
        }
        putBuffer(pos, src, srcPos, srcRem);
        position(pos + srcRem);
        src.position(srcPos + srcRem);
        return this;
    }

    public CharBuffer put(int index, CharBuffer src, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.limit());
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        putBuffer(index, src, offset, length);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putBuffer(int pos, CharBuffer src, int srcPos, int n) {
        boolean ascendingOrder;
        if (this.hb != null) {
            if (src.hb != null) {
                System.arraycopy((Object) src.hb, src.offset + srcPos, (Object) this.hb, this.offset + pos, n);
                return;
            } else {
                src.get(srcPos, this.hb, this.offset + pos, n);
                return;
            }
        }
        if (src.hb != null) {
            put(pos, src.hb, src.offset + srcPos, n);
            return;
        }
        int posMax = pos + n;
        Object thisBase = base();
        boolean isDirect = isDirect();
        boolean z = $assertionsDisabled;
        if (isDirect && src.isDirect()) {
            long dstStart = this.address + (pos << 1);
            long srcStart = src.address + (srcPos << 1);
            if (dstStart <= srcStart || (n << 1) + srcStart < dstStart) {
                z = true;
            }
            ascendingOrder = z;
        } else if (thisBase != null && thisBase == src.base()) {
            if (thisBase != this.hb) {
                boolean ascendingOrder2 = this instanceof ByteBufferAsCharBuffer;
                if (ascendingOrder2) {
                    ByteBufferAsCharBuffer asDst = (ByteBufferAsCharBuffer) this;
                    if (src instanceof ByteBufferAsCharBuffer) {
                        ByteBufferAsCharBuffer asSrc = (ByteBufferAsCharBuffer) src;
                        if (thisBase instanceof byte[]) {
                            long dstStart2 = asDst.byteOffset + asDst.bb.offset + (pos << 1);
                            long srcStart2 = asSrc.byteOffset + asSrc.bb.offset + (srcPos << 1);
                            if (dstStart2 <= srcStart2 || (n << 1) + srcStart2 < dstStart2) {
                                z = true;
                            }
                            ascendingOrder = z;
                        }
                    }
                }
                ascendingOrder = true;
            } else {
                int dstStart3 = this.offset + pos;
                int srcStart3 = src.offset + srcPos;
                if (dstStart3 <= srcStart3 || srcStart3 + n < dstStart3) {
                    z = true;
                }
                ascendingOrder = z;
            }
        } else {
            ascendingOrder = true;
        }
        if (ascendingOrder) {
            int i = pos;
            int j = srcPos;
            while (i < posMax) {
                put(i, src.get(j));
                i++;
                j++;
            }
            return;
        }
        int i2 = posMax - 1;
        int j2 = (srcPos + n) - 1;
        while (i2 >= pos) {
            put(i2, src.get(j2));
            i2--;
            j2--;
        }
    }

    public CharBuffer put(char[] src, int offset, int length) {
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        Objects.checkFromIndexSize(offset, length, src.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferOverflowException();
        }
        putArray(pos, src, offset, length);
        position(pos + length);
        return this;
    }

    public final CharBuffer put(char[] src) {
        return put(src, 0, src.length);
    }

    public CharBuffer put(int index, char[] src, int offset, int length) {
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        putArray(index, src, offset, length);
        return this;
    }

    public CharBuffer put(int index, char[] src) {
        return put(index, src, 0, src.length);
    }

    private CharBuffer putArray(int index, char[] src, int offset, int length) {
        int end = offset + length;
        int i = offset;
        int j = index;
        while (i < end) {
            put(j, src[i]);
            i++;
            j++;
        }
        return this;
    }

    public CharBuffer put(String src, int start, int end) {
        Objects.checkFromIndexSize(start, end - start, src.length());
        if (start == end) {
            return this;
        }
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (end - start > remaining()) {
            throw new BufferOverflowException();
        }
        for (int i = start; i < end; i++) {
            put(src.charAt(i));
        }
        return this;
    }

    public final CharBuffer put(String src) {
        return put(src, 0, src.length());
    }

    @Override // java.nio.Buffer
    public final boolean hasArray() {
        if (this.hb == null || this.isReadOnly) {
            return $assertionsDisabled;
        }
        return true;
    }

    @Override // java.nio.Buffer
    public final char[] array() {
        if (this.hb == null) {
            throw new UnsupportedOperationException();
        }
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
        return this.hb;
    }

    @Override // java.nio.Buffer
    public final int arrayOffset() {
        if (this.hb == null) {
            throw new UnsupportedOperationException();
        }
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
        return this.offset;
    }

    @Override // java.nio.Buffer
    public Buffer position(int newPosition) {
        super.position(newPosition);
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer limit(int newLimit) {
        super.limit(newLimit);
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer mark() {
        super.mark();
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer reset() {
        super.reset();
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer clear() {
        super.clear();
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer flip() {
        super.flip();
        return this;
    }

    @Override // java.nio.Buffer
    public Buffer rewind() {
        super.rewind();
        return this;
    }

    boolean isAddressable() {
        return true;
    }

    public int hashCode() {
        int h = 1;
        int p = position();
        for (int i = limit() - 1; i >= p; i--) {
            h = (h * 31) + get(i);
        }
        return h;
    }

    public boolean equals(Object ob) {
        if (this == ob) {
            return true;
        }
        if (!(ob instanceof CharBuffer)) {
            return $assertionsDisabled;
        }
        CharBuffer that = (CharBuffer) ob;
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        if (thisRem < 0 || thisRem != thatRem || BufferMismatch.mismatch(this, thisPos, that, thatPos, thisRem) >= 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    @Override // java.lang.Comparable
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
            return compare(get(thisPos + i), that.get(thatPos + i));
        }
        return thisRem - thatRem;
    }

    private static int compare(char x, char y) {
        return Character.compare(x, y);
    }

    public int mismatch(CharBuffer that) {
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        int length = Math.min(thisRem, thatRem);
        if (length < 0) {
            return -1;
        }
        int r = BufferMismatch.mismatch(this, thisPos, that, thatPos, length);
        return (r != -1 || thisRem == thatRem) ? r : length;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return toString(position(), limit());
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return remaining();
    }

    @Override // java.lang.CharSequence
    public final boolean isEmpty() {
        if (remaining() == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int index) {
        return get(position() + checkIndex(index, 1));
    }

    @Override // java.lang.Appendable
    public CharBuffer append(CharSequence csq) {
        if (csq == null) {
            return put("null");
        }
        return put(csq.toString());
    }

    @Override // java.lang.Appendable
    public CharBuffer append(CharSequence csq, int start, int end) {
        CharSequence cs = csq == null ? "null" : csq;
        return put(cs.subSequence(start, end).toString());
    }

    @Override // java.lang.Appendable
    public CharBuffer append(char c) {
        return put(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Spliterator.OfInt lambda$chars$0() {
        return new CharBufferSpliterator(this);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return StreamSupport.intStream(new Supplier() { // from class: java.nio.CharBuffer$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                Spliterator.OfInt lambda$chars$0;
                lambda$chars$0 = CharBuffer.this.lambda$chars$0();
                return lambda$chars$0;
            }
        }, 16464, $assertionsDisabled);
    }
}
