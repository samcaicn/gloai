package java.nio;

import java.io.FileDescriptor;
import java.util.Objects;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class MappedByteBuffer extends ByteBuffer {
    private static byte unused;
    private final FileDescriptor fd;
    private final boolean isSync;

    private native void force0(FileDescriptor fileDescriptor, long j, long j2);

    private native boolean isLoaded0(long j, long j2, long j3);

    private native void load0(long j, long j2);

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer clear() {
        return (ByteBuffer) clear();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer clear() {
        return (MappedByteBuffer) clear();
    }

    @Override // java.nio.ByteBuffer
    public abstract ByteBuffer compact();

    @Override // java.nio.ByteBuffer
    public /* bridge */ /* synthetic */ MappedByteBuffer compact() {
        return (MappedByteBuffer) compact();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public abstract ByteBuffer duplicate();

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public /* bridge */ /* synthetic */ MappedByteBuffer duplicate() {
        return (MappedByteBuffer) duplicate();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer flip() {
        return (ByteBuffer) flip();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer flip() {
        return (MappedByteBuffer) flip();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer limit(int i) {
        return (ByteBuffer) limit(i);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer limit(int i) {
        return (MappedByteBuffer) limit(i);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer mark() {
        return (ByteBuffer) mark();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer mark() {
        return (MappedByteBuffer) mark();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer position(int i) {
        return (ByteBuffer) position(i);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer position(int i) {
        return (MappedByteBuffer) position(i);
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer reset() {
        return (ByteBuffer) reset();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer reset() {
        return (MappedByteBuffer) reset();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ ByteBuffer rewind() {
        return (ByteBuffer) rewind();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final /* bridge */ /* synthetic */ MappedByteBuffer rewind() {
        return (MappedByteBuffer) rewind();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public abstract ByteBuffer slice();

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public /* bridge */ /* synthetic */ MappedByteBuffer slice() {
        return (MappedByteBuffer) slice();
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public abstract MappedByteBuffer slice(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public MappedByteBuffer(int mark, int pos, int lim, int cap, FileDescriptor fd, boolean isSync) {
        super(mark, pos, lim, cap);
        this.fd = fd;
        this.isSync = isSync;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MappedByteBuffer(int mark, int pos, int lim, int cap, byte[] buf, int offset) {
        super(mark, pos, lim, cap, buf, offset);
        this.fd = null;
        this.isSync = false;
    }

    MappedByteBuffer(int mark, int pos, int lim, int cap, boolean isSync) {
        super(mark, pos, lim, cap);
        this.fd = null;
        this.isSync = isSync;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MappedByteBuffer(int mark, int pos, int lim, int cap) {
        super(mark, pos, lim, cap);
        this.fd = null;
        this.isSync = false;
    }

    final boolean isSync() {
        return this.isSync;
    }

    final FileDescriptor fileDescriptor() {
        return this.fd;
    }

    private void checkMapped() {
        if (this.fd == null) {
            throw new UnsupportedOperationException();
        }
    }

    private long mappingOffset() {
        return mappingOffset(this.address);
    }

    private static long mappingOffset(long addr) {
        int ps = Bits.pageSize();
        long offset = addr % ps;
        return offset >= 0 ? offset : ps + offset;
    }

    private long mappingAddress(long mappingOffset) {
        return this.address - mappingOffset;
    }

    private static long mappingAddress(long addr, long mappingOffset) {
        return addr - mappingOffset;
    }

    private long mappingLength(long mappingOffset) {
        return mappingLength(capacity(), mappingOffset);
    }

    private long mappingLength(long length, long mappingOffset) {
        return length + mappingOffset;
    }

    public final boolean isLoaded() {
        checkMapped();
        if (this.address == 0 || capacity() == 0) {
            return true;
        }
        long offset = mappingOffset();
        long length = mappingLength(offset);
        return isLoaded0(mappingAddress(offset), length, Bits.pageCount(length));
    }

    public final MappedByteBuffer load() {
        checkMapped();
        if (this.address == 0 || capacity() == 0) {
            return this;
        }
        long offset = mappingOffset();
        long length = mappingLength(offset);
        load0(mappingAddress(offset), length);
        Unsafe unsafe = Unsafe.getUnsafe();
        int ps = Bits.pageSize();
        long count = Bits.pageCount(length);
        long a = mappingAddress(offset);
        byte x = 0;
        for (int i = 0; i < count; i++) {
            x = (byte) (unsafe.getByte(a) ^ x);
            a += ps;
        }
        int i2 = unused;
        if (i2 != 0) {
            unused = x;
        }
        return this;
    }

    public final MappedByteBuffer force() {
        checkMapped();
        int capacity = capacity();
        if (this.isSync || (this.address != 0 && capacity != 0)) {
            return force(0, capacity);
        }
        return this;
    }

    public final MappedByteBuffer force(int index, int length) {
        if (this.fd == null) {
            return this;
        }
        int capacity = capacity();
        if (this.address != 0 && capacity != 0) {
            Objects.checkFromIndexSize(index, length, capacity);
            long firstByteAddress = this.address + index;
            long offset = mappingOffset(firstByteAddress);
            force0(this.fd, mappingAddress(firstByteAddress, offset), mappingLength(length, offset));
        }
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer position(int newPosition) {
        super.position(newPosition);
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer limit(int newLimit) {
        super.limit(newLimit);
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer mark() {
        super.mark();
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer reset() {
        super.reset();
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer clear() {
        super.clear();
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer flip() {
        super.flip();
        return this;
    }

    @Override // java.nio.ByteBuffer, java.nio.Buffer
    public final Buffer rewind() {
        super.rewind();
        return this;
    }
}
