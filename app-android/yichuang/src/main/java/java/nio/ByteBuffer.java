package java.nio;

import java.nio.DirectByteBuffer;
import java.util.Objects;
import libcore.io.Memory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class ByteBuffer extends Buffer implements Comparable<ByteBuffer> {
    private static final long ARRAY_BASE_OFFSET = UNSAFE.arrayBaseOffset(byte[].class);
    private static final int ELEMENT_SIZE_SHIFT = 0;
    boolean bigEndian;
    final byte[] hb;
    boolean isReadOnly;
    boolean nativeByteOrder;
    final int offset;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte _get(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void _put(int i, byte b);

    public abstract CharBuffer asCharBuffer();

    public abstract DoubleBuffer asDoubleBuffer();

    public abstract FloatBuffer asFloatBuffer();

    public abstract IntBuffer asIntBuffer();

    public abstract LongBuffer asLongBuffer();

    public abstract ByteBuffer asReadOnlyBuffer();

    public abstract ShortBuffer asShortBuffer();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer clear() {
        return (ByteBuffer) clear();
    }

    public abstract ByteBuffer compact();

    @Override // java.nio.Buffer
    public abstract ByteBuffer duplicate();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer flip() {
        return (ByteBuffer) flip();
    }

    public abstract byte get();

    public abstract byte get(int i);

    public abstract char getChar();

    public abstract char getChar(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract char getCharUnchecked(int i);

    public abstract double getDouble();

    public abstract double getDouble(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract double getDoubleUnchecked(int i);

    public abstract float getFloat();

    public abstract float getFloat(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract float getFloatUnchecked(int i);

    public abstract int getInt();

    public abstract int getInt(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getIntUnchecked(int i);

    public abstract long getLong();

    public abstract long getLong(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract long getLongUnchecked(int i);

    public abstract short getShort();

    public abstract short getShort(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract short getShortUnchecked(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, char[] cArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, double[] dArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, float[] fArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, int[] iArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, long[] jArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void getUnchecked(int i, short[] sArr, int i2, int i3);

    @Override // java.nio.Buffer
    public abstract boolean isDirect();

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer limit(int i) {
        return (ByteBuffer) limit(i);
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer mark() {
        return (ByteBuffer) mark();
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer position(int i) {
        return (ByteBuffer) position(i);
    }

    public abstract ByteBuffer put(byte b);

    public abstract ByteBuffer put(int i, byte b);

    public abstract ByteBuffer putChar(char c);

    public abstract ByteBuffer putChar(int i, char c);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putCharUnchecked(int i, char c);

    public abstract ByteBuffer putDouble(double d);

    public abstract ByteBuffer putDouble(int i, double d);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putDoubleUnchecked(int i, double d);

    public abstract ByteBuffer putFloat(float f);

    public abstract ByteBuffer putFloat(int i, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putFloatUnchecked(int i, float f);

    public abstract ByteBuffer putInt(int i);

    public abstract ByteBuffer putInt(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putIntUnchecked(int i, int i2);

    public abstract ByteBuffer putLong(int i, long j);

    public abstract ByteBuffer putLong(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putLongUnchecked(int i, long j);

    public abstract ByteBuffer putShort(int i, short s);

    public abstract ByteBuffer putShort(short s);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putShortUnchecked(int i, short s);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, char[] cArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, double[] dArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, float[] fArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, int[] iArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, long[] jArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void putUnchecked(int i, short[] sArr, int i2, int i3);

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer reset() {
        return (ByteBuffer) reset();
    }

    @Override // java.nio.Buffer
    public /* bridge */ /* synthetic */ ByteBuffer rewind() {
        return (ByteBuffer) rewind();
    }

    @Override // java.nio.Buffer
    public abstract ByteBuffer slice();

    @Override // java.nio.Buffer
    public abstract ByteBuffer slice(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer(int mark, int pos, int lim, int cap, byte[] hb, int offset) {
        super(mark, pos, lim, cap, 0);
        this.bigEndian = true;
        this.nativeByteOrder = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        this.hb = hb;
        this.offset = offset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer(int mark, int pos, int lim, int cap) {
        this(mark, pos, lim, cap, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.Buffer
    public Object base() {
        return this.hb;
    }

    public static ByteBuffer allocateDirect(int capacity) {
        DirectByteBuffer.MemoryRef memoryRef = new DirectByteBuffer.MemoryRef(capacity);
        return new DirectByteBuffer(capacity, memoryRef);
    }

    public static ByteBuffer allocate(int capacity) {
        if (capacity < 0) {
            throw createCapacityException(capacity);
        }
        return new HeapByteBuffer(capacity, capacity);
    }

    public static ByteBuffer wrap(byte[] array, int offset, int length) {
        try {
            return new HeapByteBuffer(array, offset, length);
        } catch (IllegalArgumentException e) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static ByteBuffer wrap(byte[] array) {
        return wrap(array, 0, array.length);
    }

    public ByteBuffer get(byte[] dst, int offset, int length) {
        Objects.checkFromIndexSize(offset, length, dst.length);
        int pos = position();
        if (length > limit() - pos) {
            throw new BufferUnderflowException();
        }
        getArray(pos, dst, offset, length);
        position(pos + length);
        return this;
    }

    public ByteBuffer get(byte[] dst) {
        return get(dst, 0, dst.length);
    }

    public ByteBuffer get(int index, byte[] dst, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        getArray(index, dst, offset, length);
        return this;
    }

    public ByteBuffer get(int index, byte[] dst) {
        return get(index, dst, 0, dst.length);
    }

    private ByteBuffer getArray(int index, byte[] dst, int offset, int length) {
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

    public ByteBuffer put(ByteBuffer src) {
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

    public ByteBuffer put(int index, ByteBuffer src, int offset, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.limit());
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        putBuffer(index, src, offset, length);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putBuffer(int pos, ByteBuffer src, int srcPos, int n) {
        int dstOffset;
        if (this.hb != null && src.hb != null) {
            System.arraycopy((Object) src.hb, src.offset + srcPos, (Object) this.hb, this.offset + pos, n);
            return;
        }
        Object srcObject = src.isDirect() ? src : src.hb;
        int srcOffset = srcPos;
        if (!src.isDirect()) {
            srcOffset += src.offset;
        }
        Object dstObject = isDirect() ? this : this.hb;
        if (!isDirect()) {
            int dstOffset2 = pos + this.offset;
            dstOffset = dstOffset2;
        } else {
            dstOffset = pos;
        }
        Memory.memmove(dstObject, dstOffset, srcObject, srcOffset, n);
    }

    public ByteBuffer put(byte[] src, int offset, int length) {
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

    public final ByteBuffer put(byte[] src) {
        return put(src, 0, src.length);
    }

    public ByteBuffer put(int index, byte[] src, int offset, int length) {
        if (isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        putArray(index, src, offset, length);
        return this;
    }

    public ByteBuffer put(int index, byte[] src) {
        return put(index, src, 0, src.length);
    }

    private ByteBuffer putArray(int index, byte[] src, int offset, int length) {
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
    public final byte[] array() {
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
            h = (h * 31) + get(i);
        }
        return h;
    }

    public boolean equals(Object ob) {
        if (this == ob) {
            return true;
        }
        if (!(ob instanceof ByteBuffer)) {
            return false;
        }
        ByteBuffer that = (ByteBuffer) ob;
        int thisPos = position();
        int thisRem = limit() - thisPos;
        int thatPos = that.position();
        int thatRem = that.limit() - thatPos;
        return thisRem >= 0 && thisRem == thatRem && BufferMismatch.mismatch(this, thisPos, that, thatPos, thisRem) < 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(ByteBuffer that) {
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

    private static int compare(byte x, byte y) {
        return Byte.compare(x, y);
    }

    public int mismatch(ByteBuffer that) {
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

    public final ByteOrder order() {
        return this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN;
    }

    public final ByteBuffer order(ByteOrder bo) {
        this.bigEndian = bo == ByteOrder.BIG_ENDIAN;
        this.nativeByteOrder = this.bigEndian == (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN);
        return this;
    }

    public final int alignmentOffset(int index, int unitSize) {
        if (index < 0) {
            throw new IllegalArgumentException("Index less than zero: " + index);
        }
        if (unitSize < 1 || ((unitSize - 1) & unitSize) != 0) {
            throw new IllegalArgumentException("Unit size not a power of two: " + unitSize);
        }
        if (unitSize > 8 && !isDirect()) {
            throw new UnsupportedOperationException("Unit size unsupported for non-direct buffers: " + unitSize);
        }
        long baseAddress = isDirect() ? this.address : ARRAY_BASE_OFFSET + this.offset;
        long elementAddress = index + baseAddress;
        return (int) ((unitSize - 1) & elementAddress);
    }

    public final ByteBuffer alignedSlice(int unitSize) {
        int aligned_pos;
        int pos = position();
        int lim = limit();
        int pos_mod = alignmentOffset(pos, unitSize);
        int lim_mod = alignmentOffset(lim, unitSize);
        if (pos_mod > 0) {
            aligned_pos = (unitSize - pos_mod) + pos;
        } else {
            aligned_pos = pos;
        }
        int aligned_lim = lim - lim_mod;
        if (aligned_pos > lim || aligned_lim < pos) {
            aligned_lim = pos;
            aligned_pos = pos;
        }
        return slice(aligned_pos, aligned_lim - aligned_pos);
    }

    public boolean isAccessible() {
        return true;
    }

    public void setAccessible(boolean value) {
        throw new UnsupportedOperationException();
    }
}
