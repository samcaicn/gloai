package sun.nio.ch;

import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class NativeDispatcher {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void close(FileDescriptor fileDescriptor) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int read(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract long readv(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int write(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract long writev(FileDescriptor fileDescriptor, long j, int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean needsPositionLock() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int pread(FileDescriptor fd, long address, int len, long position) throws IOException {
        throw new IOException("Operation Unsupported");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int pwrite(FileDescriptor fd, long address, int len, long position) throws IOException {
        throw new IOException("Operation Unsupported");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void preClose(FileDescriptor fd) throws IOException {
    }
}
