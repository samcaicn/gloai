package java.io;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import dalvik.annotation.optimization.CriticalNative;
import jdk.internal.access.JavaIOFileDescriptorAccess;
import jdk.internal.access.SharedSecrets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class FileDescriptor {
    public static final long NO_OWNER = 0;
    private boolean append;
    private int descriptor;
    private long ownerId;
    private final Object releaseLock;
    public static final FileDescriptor in = new FileDescriptor(0);
    public static final FileDescriptor out = new FileDescriptor(1);
    public static final FileDescriptor err = new FileDescriptor(2);

    @CriticalNative
    private static native boolean getAppend(int i);

    @CriticalNative
    private static native boolean isSocket(int i);

    public native void sync() throws SyncFailedException;

    public FileDescriptor() {
        this.ownerId = 0L;
        this.releaseLock = new Object();
        this.descriptor = -1;
    }

    private FileDescriptor(int fd) {
        this.ownerId = 0L;
        this.releaseLock = new Object();
        this.descriptor = fd;
        this.append = getAppend(fd);
    }

    static {
        SharedSecrets.setJavaIOFileDescriptorAccess(new JavaIOFileDescriptorAccess() { // from class: java.io.FileDescriptor.1
            @Override // jdk.internal.access.JavaIOFileDescriptorAccess
            public void set(FileDescriptor obj, int fd) {
                obj.descriptor = fd;
            }

            @Override // jdk.internal.access.JavaIOFileDescriptorAccess
            public int get(FileDescriptor obj) {
                return obj.descriptor;
            }

            @Override // jdk.internal.access.JavaIOFileDescriptorAccess
            public boolean getAppend(FileDescriptor fdo) {
                return fdo.append;
            }

            @Override // jdk.internal.access.JavaIOFileDescriptorAccess
            public void setHandle(FileDescriptor obj, long handle) {
                throw new UnsupportedOperationException();
            }

            @Override // jdk.internal.access.JavaIOFileDescriptorAccess
            public long getHandle(FileDescriptor obj) {
                throw new UnsupportedOperationException();
            }
        });
    }

    public boolean valid() {
        return this.descriptor != -1;
    }

    public final int getInt$() {
        return this.descriptor;
    }

    public final void setInt$(int fd) {
        this.descriptor = fd;
        if (fd != -1) {
            this.append = getAppend(fd);
        }
    }

    public void cloneForFork() {
        try {
            int newDescriptor = Os.fcntlInt(this, OsConstants.F_DUPFD_CLOEXEC, 0);
            setInt$(newDescriptor);
        } catch (ErrnoException e) {
            throw new RuntimeException(e);
        }
    }

    public long getOwnerId$() {
        return this.ownerId;
    }

    public void setOwnerId$(long newOwnerId) {
        this.ownerId = newOwnerId;
    }

    public FileDescriptor release$() {
        FileDescriptor result = new FileDescriptor();
        synchronized (this.releaseLock) {
            result.descriptor = this.descriptor;
            result.ownerId = this.ownerId;
            this.descriptor = -1;
            this.ownerId = 0L;
        }
        return result;
    }

    public boolean isSocket$() {
        return isSocket(this.descriptor);
    }
}
