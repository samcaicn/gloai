package java.nio;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class FloatBuffer extends Buffer implements Comparable<FloatBuffer> {
    private static final long ARRAY_BASE_OFFSET = UNSAFE.arrayBaseOffset(float[].class);
    private static final int ELEMENT_SIZE_SHIFT = 2;
    final float[] hb;
    boolean isReadOnly;
    final int offset;

    public abstract FloatBuffer asReadOnlyBuffer();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer clear() {
        return (FloatBuffer) clear();
    }

    public abstract FloatBuffer compact();

    @Override // java.nio.Buffer
    public abstract FloatBuffer duplicate();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer flip() {
        return (FloatBuffer) flip();
    }

    public abstract float get();

    public abstract float get(int i);

    @Override // java.nio.Buffer
    public abstract boolean isDirect();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer limit(int i) {
        return (FloatBuffer) limit(i);
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer mark() {
        return (FloatBuffer) mark();
    }

    public abstract ByteOrder order();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer position(int i) {
        return (FloatBuffer) position(i);
    }

    public abstract FloatBuffer put(float f);

    public abstract FloatBuffer put(int i, float f);

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer reset() {
        return (FloatBuffer) reset();
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ FloatBuffer rewind() {
        return (FloatBuffer) rewind();
    }

    @Override // java.nio.Buffer
    public abstract FloatBuffer slice();

    @Override // java.nio.Buffer
    public abstract FloatBuffer slice(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatBuffer(int mark, int pos, int lim, int cap, float[] hb, int offset) {
        super(mark, pos, lim, cap, 2);
        this.hb = hb;
        this.offset = offset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatBuffer(int mark, int pos, int lim, int cap) {
        this(mark, pos, lim, cap, null, 0);
    }

    @Override // java.nio.Buffer
    Object base() {
        return this.hb;
    }

    public static FloatBuffer allocate(int capacity) {
        if (capacity < 0) {
            throw createCapacityException(capacity);
        }
        return new HeapFloatBuffer(capacity, capacity);
    }

    public static FloatBuffer wrap(float[] array, int offset, int length) {
        try {
            return new HeapFloatBuffer(array, offset, length);
        } catch (IllegalArgumentException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static FloatBuffer wrap(float[] array) {
        return wrap(array, 0, array.length);
    }

    public FloatBuffer get(float[] dst, int offset, int length) {
        Objects.checkFromIndexSize(offset, length, dst.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferUnderflowException();
        }
        getArray(pos, dst, offset, length);
        position(pos + length);
        return this;
    }

    public FloatBuffer get(float[] dst) {
        return get(dst, 0, dst.length);
    }

    public FloatBuffer get(int index, float[] dst, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        getArray(index, dst, offset, length);
        return this;
    }

    public FloatBuffer get(int index, float[] dst) {
        return get(index, dst, 0, dst.length);
    }

    private FloatBuffer getArray(int index, float[] dst, int offset, int length) {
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

    public FloatBuffer put(FloatBuffer src) {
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

    public FloatBuffer put(int index, FloatBuffer src, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.limit());
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        putBuffer(index, src, offset, length);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putBuffer(int pos, FloatBuffer src, int srcPos, int n) {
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
        if (isDirect() && src.isDirect()) {
            long dstStart = this.address + (pos << 2);
            long srcStart = src.address + (srcPos << 2);
            ascendingOrder = dstStart <= srcStart || (((long) n) << 2) + srcStart < dstStart;
        } else if (thisBase != null && thisBase == src.base()) {
            if (thisBase != this.hb) {
                if (this instanceof ByteBufferAsFloatBuffer) {
                    ByteBufferAsFloatBuffer asDst = (ByteBufferAsFloatBuffer) this;
                    if (src instanceof ByteBufferAsFloatBuffer) {
                        ByteBufferAsFloatBuffer asSrc = (ByteBufferAsFloatBuffer) src;
                        if (thisBase instanceof byte[]) {
                            long dstStart2 = asDst.byteOffset + asDst.bb.offset + (pos << 2);
                            long srcStart2 = asSrc.byteOffset + asSrc.bb.offset + (srcPos << 2);
                            ascendingOrder = dstStart2 <= srcStart2 || (((long) n) << 2) + srcStart2 < dstStart2;
                        }
                    }
                }
                ascendingOrder = true;
            } else {
                int dstStart3 = this.offset + pos;
                int srcStart3 = src.offset + srcPos;
                ascendingOrder = dstStart3 <= srcStart3 || srcStart3 + n < dstStart3;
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

    public FloatBuffer put(float[] src, int offset, int length) {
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

    public final FloatBuffer put(float[] src) {
        return put(src, 0, src.length);
    }

    public FloatBuffer put(int index, float[] src, int offset, int length) {
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        putArray(index, src, offset, length);
        return this;
    }

    public FloatBuffer put(int index, float[] src) {
        return put(index, src, 0, src.length);
    }

    private FloatBuffer putArray(int index, float[] src, int offset, int length) {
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

    @Override // java.nio.Buffer
    public final boolean hasArray() {
        return (this.hb == null || this.isReadOnly) ? false : true;
    }

    @Override // java.nio.Buffer
    public final float[] array() {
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

    public String toString() {
        return getClass().getName() + "[pos=" + position() + " lim=" + limit() + " cap=" + capacity() + "]";
    }

    public int hashCode() {
        int h = 1;
        int p = position();
        for (int i = limit() - 1; i >= p; i--) {
            h = (h * 31) + ((int) get(i));
        }
        return h;
    }

    public boolean equals(Object ob) {
        if (this == ob) {
            return true;
        }
        if (!(ob instanceof FloatBuffer)) {
            return false;
        }
        FloatBuffer that = (FloatBuffer) ob;
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        return thisRem >= 0 && thisRem == thatRem && BufferMismatch.mismatch(this, thisPos, that, thatPos, thisRem) < 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(FloatBuffer that) {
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

    private static int compare(float x, float y) {
        if (x < y) {
            return -1;
        }
        if (x > y) {
            return 1;
        }
        if (x == y) {
            return 0;
        }
        if (Float.isNaN(x)) {
            return Float.isNaN(y) ? 0 : 1;
        }
        return -1;
    }

    public int mismatch(FloatBuffer that) {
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
}
