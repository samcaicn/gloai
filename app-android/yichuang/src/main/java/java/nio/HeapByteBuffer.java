package java.nio;

import java.util.Objects;
import libcore.io.Memory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class HeapByteBuffer extends ByteBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapByteBuffer(int cap, int lim) {
        this(cap, lim, false);
    }

    private HeapByteBuffer(int cap, int lim, boolean isReadOnly) {
        super(-1, 0, lim, cap, new byte[cap], 0);
        this.isReadOnly = isReadOnly;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HeapByteBuffer(byte[] buf, int off, int len) {
        this(buf, off, len, false);
    }

    private HeapByteBuffer(byte[] buf, int off, int len, boolean isReadOnly) {
        super(-1, off, off + len, buf.length, buf, 0);
        this.isReadOnly = isReadOnly;
    }

    private HeapByteBuffer(byte[] buf, int mark, int pos, int lim, int cap, int off, boolean isReadOnly) {
        super(mark, pos, lim, cap, buf, off);
        this.isReadOnly = isReadOnly;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public ByteBuffer slice() {
        int pos = position();
        int lim = limit();
        int rem = pos <= lim ? lim - pos : 0;
        return new HeapByteBuffer(this.hb, -1, 0, rem, rem, pos + this.offset, this.isReadOnly);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public ByteBuffer slice(int index, int length) {
        Objects.checkFromIndexSize(index, length, limit());
        return new HeapByteBuffer(this.hb, -1, 0, length, length, index + this.offset, this.isReadOnly);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public ByteBuffer duplicate() {
        return new HeapByteBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, this.isReadOnly);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer asReadOnlyBuffer() {
        return new HeapByteBuffer(this.hb, markValue(), position(), limit(), capacity(), this.offset, true);
    }

    private int ix(int i) {
        return this.offset + i;
    }

    private long byteOffset(long i) {
        return this.address + i;
    }

    @Override // java.nio.ByteBuffer
    public byte get() {
        return this.hb[ix(nextGetIndex())];
    }

    @Override // java.nio.ByteBuffer
    public byte get(int i) {
        return this.hb[ix(checkIndex(i))];
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer get(byte[] dst, int offset, int length) {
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

    @Override // java.nio.ByteBuffer
    public ByteBuffer get(int index, byte[] dst, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, dst.length);
        System.arraycopy((Object) this.hb, ix(index), (Object) dst, offset, length);
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public boolean isDirect() {
        return false;
    }

    @Override // java.nio.Buffer
    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(byte x) {
        throwIfReadOnly();
        this.hb[ix(nextPutIndex())] = x;
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(int i, byte x) {
        throwIfReadOnly();
        this.hb[ix(checkIndex(i))] = x;
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(byte[] src, int offset, int length) {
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

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(ByteBuffer src) {
        checkScope();
        super.put(src);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(int index, ByteBuffer src, int offset, int length) {
        checkScope();
        super.put(index, src, offset, length);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer put(int index, byte[] src, int offset, int length) {
        checkScope();
        Objects.checkFromIndexSize(index, length, limit());
        Objects.checkFromIndexSize(offset, length, src.length);
        throwIfReadOnly();
        System.arraycopy((Object) src, offset, (Object) this.hb, ix(index), length);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer compact() {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public byte _get(int i) {
        return this.hb[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void _put(int i, byte b) {
        throwIfReadOnly();
        this.hb[i] = b;
    }

    @Override // java.nio.ByteBuffer
    public char getChar() {
        return Bits.getChar(this, ix(nextGetIndex(2)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public char getChar(int i) {
        return Bits.getChar(this, ix(checkIndex(i, 2)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putChar(char x) {
        throwIfReadOnly();
        Bits.putChar(this, ix(nextPutIndex(2)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public char getCharUnchecked(int i) {
        return Bits.getChar(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, char[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 2, this.hb, ix(pos), 2, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putChar(int i, char x) {
        throwIfReadOnly();
        Bits.putChar(this, ix(checkIndex(i, 2)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putCharUnchecked(int i, char x) {
        Bits.putChar(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, char[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 2, src, srcOffset, 2, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public CharBuffer asCharBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 1;
        return new ByteBufferAsCharBuffer(this, -1, 0, size, size, pos, order());
    }

    @Override // java.nio.ByteBuffer
    public short getShort() {
        return Bits.getShort(this, ix(nextGetIndex(2)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public short getShort(int i) {
        return Bits.getShort(this, ix(checkIndex(i, 2)), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public short getShortUnchecked(int i) {
        return Bits.getShort(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, short[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 2, this.hb, ix(pos), 2, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putShort(short x) {
        throwIfReadOnly();
        Bits.putShort(this, ix(nextPutIndex(2)), x, this.bigEndian);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putShort(int i, short x) {
        Bits.putShort(this, ix(checkIndex(i, 2)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putShortUnchecked(int i, short x) {
        Bits.putShort(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, short[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 2, src, srcOffset, 2, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ShortBuffer asShortBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 1;
        return new ByteBufferAsShortBuffer(this, -1, 0, size, size, pos, order());
    }

    @Override // java.nio.ByteBuffer
    public int getInt() {
        return Bits.getInt(this, ix(nextGetIndex(4)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public int getInt(int i) {
        return Bits.getInt(this, ix(checkIndex(i, 4)), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public int getIntUnchecked(int i) {
        return Bits.getInt(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, int[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 4, this.hb, ix(pos), 4, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putInt(int x) {
        throwIfReadOnly();
        Bits.putInt(this, ix(nextPutIndex(4)), x, this.bigEndian);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putInt(int i, int x) {
        throwIfReadOnly();
        Bits.putInt(this, ix(checkIndex(i, 4)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putIntUnchecked(int i, int x) {
        Bits.putInt(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, int[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 4, src, srcOffset, 4, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public IntBuffer asIntBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 2;
        return new ByteBufferAsIntBuffer(this, -1, 0, size, size, pos, order());
    }

    @Override // java.nio.ByteBuffer
    public long getLong() {
        return Bits.getLong(this, ix(nextGetIndex(8)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public long getLong(int i) {
        return Bits.getLong(this, ix(checkIndex(i, 8)), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public long getLongUnchecked(int i) {
        return Bits.getLong(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, long[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 8, this.hb, ix(pos), 8, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putLong(long x) {
        throwIfReadOnly();
        Bits.putLong(this, ix(nextPutIndex(8)), x, this.bigEndian);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putLong(int i, long x) {
        throwIfReadOnly();
        Bits.putLong(this, ix(checkIndex(i, 8)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putLongUnchecked(int i, long x) {
        Bits.putLong(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, long[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 8, src, srcOffset, 8, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public LongBuffer asLongBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 3;
        return new ByteBufferAsLongBuffer(this, -1, 0, size, size, pos, order());
    }

    @Override // java.nio.ByteBuffer
    public float getFloat() {
        return Bits.getFloat(this, ix(nextGetIndex(4)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public float getFloat(int i) {
        return Bits.getFloat(this, ix(checkIndex(i, 4)), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public float getFloatUnchecked(int i) {
        return Bits.getFloat(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, float[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 4, this.hb, ix(pos), 4, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putFloat(float x) {
        throwIfReadOnly();
        Bits.putFloat(this, ix(nextPutIndex(4)), x, this.bigEndian);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putFloat(int i, float x) {
        throwIfReadOnly();
        Bits.putFloat(this, ix(checkIndex(i, 4)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putFloatUnchecked(int i, float x) {
        Bits.putFloat(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, float[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 4, src, srcOffset, 4, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public FloatBuffer asFloatBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 2;
        return new ByteBufferAsFloatBuffer(this, -1, 0, size, size, pos, order());
    }

    @Override // java.nio.ByteBuffer
    public double getDouble() {
        return Bits.getDouble(this, ix(nextGetIndex(8)), this.bigEndian);
    }

    @Override // java.nio.ByteBuffer
    public double getDouble(int i) {
        return Bits.getDouble(this, ix(checkIndex(i, 8)), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public double getDoubleUnchecked(int i) {
        return Bits.getDouble(this, ix(i), this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void getUnchecked(int pos, double[] dst, int dstOffset, int length) {
        Memory.unsafeBulkGet(dst, dstOffset, length * 8, this.hb, ix(pos), 8, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putDouble(double x) {
        throwIfReadOnly();
        Bits.putDouble(this, ix(nextPutIndex(8)), x, this.bigEndian);
        return this;
    }

    @Override // java.nio.ByteBuffer
    public ByteBuffer putDouble(int i, double x) {
        throwIfReadOnly();
        Bits.putDouble(this, ix(checkIndex(i, 8)), x, this.bigEndian);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putDoubleUnchecked(int i, double x) {
        Bits.putDouble(this, ix(i), x, this.bigEndian);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.nio.ByteBuffer
    public void putUnchecked(int pos, double[] src, int srcOffset, int length) {
        Memory.unsafeBulkPut(this.hb, ix(pos), length * 8, src, srcOffset, 8, !this.nativeByteOrder);
    }

    @Override // java.nio.ByteBuffer
    public DoubleBuffer asDoubleBuffer() {
        int pos = position();
        int size = (limit() - pos) >> 3;
        return new ByteBufferAsDoubleBuffer(this, -1, 0, size, size, pos, order());
    }

    private void throwIfReadOnly() {
        if (this.isReadOnly) {
            throw new ReadOnlyBufferException();
        }
    }
}
