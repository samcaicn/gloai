package sun.nio.ch;

import dalvik.system.BlockGuard;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.channels.SelectableChannel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class FileDispatcherImpl extends FileDispatcher {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void close0(FileDescriptor fileDescriptor) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void closeIntFD(int i) throws IOException;

    static native int force0(FileDescriptor fileDescriptor, boolean z) throws IOException;

    static native int lock0(FileDescriptor fileDescriptor, boolean z, long j, long j2, boolean z2) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void preClose0(FileDescriptor fileDescriptor) throws IOException;

    static native int pread0(FileDescriptor fileDescriptor, long j, int i, long j2) throws IOException;

    static native int pwrite0(FileDescriptor fileDescriptor, long j, int i, long j2) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int read0(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long readv0(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    static native void release0(FileDescriptor fileDescriptor, long j, long j2) throws IOException;

    static native long size0(FileDescriptor fileDescriptor) throws IOException;

    static native int truncate0(FileDescriptor fileDescriptor, long j) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int write0(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long writev0(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    @Override // sun.nio.ch.NativeDispatcher
    int read(FileDescriptor fd, long address, int len) throws IOException {
        BlockGuard.getThreadPolicy().onReadFromDisk();
        return read0(fd, address, len);
    }

    @Override // sun.nio.ch.NativeDispatcher
    int pread(FileDescriptor fd, long address, int len, long position) throws IOException {
        BlockGuard.getThreadPolicy().onReadFromDisk();
        return pread0(fd, address, len, position);
    }

    @Override // sun.nio.ch.NativeDispatcher
    long readv(FileDescriptor fd, long address, int len) throws IOException {
        BlockGuard.getThreadPolicy().onReadFromDisk();
        return readv0(fd, address, len);
    }

    @Override // sun.nio.ch.NativeDispatcher
    int write(FileDescriptor fd, long address, int len) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return write0(fd, address, len);
    }

    @Override // sun.nio.ch.NativeDispatcher
    int pwrite(FileDescriptor fd, long address, int len, long position) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return pwrite0(fd, address, len, position);
    }

    @Override // sun.nio.ch.NativeDispatcher
    long writev(FileDescriptor fd, long address, int len) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return writev0(fd, address, len);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public int force(FileDescriptor fd, boolean metaData) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return force0(fd, metaData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public int truncate(FileDescriptor fd, long size) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return truncate0(fd, size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public long size(FileDescriptor fd) throws IOException {
        BlockGuard.getThreadPolicy().onReadFromDisk();
        return size0(fd);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public int lock(FileDescriptor fd, boolean blocking, long pos, long size, boolean shared) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        return lock0(fd, blocking, pos, size, shared);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public void release(FileDescriptor fd, long pos, long size) throws IOException {
        BlockGuard.getThreadPolicy().onWriteToDisk();
        release0(fd, pos, size);
    }

    @Override // sun.nio.ch.NativeDispatcher
    void close(FileDescriptor fd) throws IOException {
        close0(fd);
    }

    @Override // sun.nio.ch.NativeDispatcher
    void preClose(FileDescriptor fd) throws IOException {
        preClose0(fd);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public FileDescriptor duplicateForMapping(FileDescriptor fd) {
        return new FileDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public boolean canTransferToDirectly(SelectableChannel sc) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // sun.nio.ch.FileDispatcher
    public boolean transferToDirectlyNeedsPositionLock() {
        return false;
    }
}
