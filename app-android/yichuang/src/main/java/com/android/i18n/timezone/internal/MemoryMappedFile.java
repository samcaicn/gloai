package com.android.i18n.timezone.internal;

import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class MemoryMappedFile implements AutoCloseable {
    private final long address;
    private boolean closed;
    private final int size;

    public MemoryMappedFile(long address, long size) {
        this.address = address;
        if (size < 0 || size > 2147483647L) {
            throw new IllegalArgumentException("Unsupported file size=" + size);
        }
        this.size = (int) size;
    }

    public static MemoryMappedFile mmapRO(String path) throws ErrnoException {
        FileDescriptor fd = Os.open(path, 0, 0);
        try {
            long size = Os.fstat(fd).st_size;
            long address = Os.mmap(0L, size, 1, 1, fd, 0L);
            return new MemoryMappedFile(address, size);
        } finally {
            Os.close(fd);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws ErrnoException {
        if (!this.closed) {
            this.closed = true;
            Os.munmap(this.address, this.size);
        }
    }

    public boolean isClosed() {
        return this.closed;
    }

    public BufferIterator bigEndianIterator() {
        return new NioBufferIterator(this, this.address, this.size, ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN);
    }

    public BufferIterator littleEndianIterator() {
        return new NioBufferIterator(this, this.address, this.size, ByteOrder.nativeOrder() != ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void checkNotClosed() {
        if (this.closed) {
            throw new IllegalStateException("MemoryMappedFile is closed");
        }
    }

    public int size() {
        checkNotClosed();
        return this.size;
    }
}
