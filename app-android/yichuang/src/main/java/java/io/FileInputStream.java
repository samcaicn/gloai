package java.io;

import android.system.OsConstants;
import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.BlockGuard;
import dalvik.system.CloseGuard;
import java.nio.channels.FileChannel;
import libcore.io.IoBridge;
import libcore.io.IoTracker;
import libcore.io.IoUtils;
import sun.nio.ch.FileChannelImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FileInputStream extends InputStream {
    private static final int DEFAULT_BUFFER_SIZE = 8192;
    private volatile FileChannel channel;
    private final Object closeLock;
    private volatile boolean closed;

    @ReachabilitySensitive
    private final FileDescriptor fd;

    @ReachabilitySensitive
    private final CloseGuard guard;
    private final boolean isFdOwner;
    private final String path;
    private final IoTracker tracker;

    private native int available0() throws IOException;

    private native long length0() throws IOException;

    private native long position0() throws IOException;

    private native long skip0(long j) throws IOException, UseManualSkipException;

    public FileInputStream(String name) throws FileNotFoundException {
        this(name != null ? new File(name) : null);
    }

    public FileInputStream(File file) throws FileNotFoundException {
        this.closeLock = new Object();
        this.guard = CloseGuard.get();
        this.tracker = new IoTracker();
        String name = file != null ? file.getPath() : null;
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkRead(name);
        }
        if (name == null) {
            throw new NullPointerException();
        }
        if (file.isInvalid()) {
            throw new FileNotFoundException("Invalid file path");
        }
        this.fd = IoBridge.open(name, OsConstants.O_RDONLY);
        this.isFdOwner = true;
        this.path = name;
        IoUtils.setFdOwner(this.fd, this);
        this.guard.open("close");
    }

    public FileInputStream(FileDescriptor fdObj) {
        this(fdObj, false);
    }

    public FileInputStream(FileDescriptor fdObj, boolean isFdOwner) {
        this.closeLock = new Object();
        this.guard = CloseGuard.get();
        this.tracker = new IoTracker();
        if (fdObj == null) {
            throw new NullPointerException("fdObj == null");
        }
        this.fd = fdObj;
        this.path = null;
        this.isFdOwner = isFdOwner;
        if (isFdOwner) {
            IoUtils.setFdOwner(this.fd, this);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] b = new byte[1];
        if (read(b, 0, 1) != -1) {
            return b[0] & Character.DIRECTIONALITY_UNDEFINED;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] b) throws IOException {
        return read(b, 0, b.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        if (this.closed && len > 0) {
            throw new IOException("Stream Closed");
        }
        this.tracker.trackIo(len, IoTracker.Mode.READ);
        return IoBridge.read(this.fd, b, off, len);
    }

    private long length() throws IOException {
        return length0();
    }

    private long position() throws IOException {
        return position0();
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        if (this.closed) {
            throw new IOException("Stream Closed");
        }
        try {
            BlockGuard.getThreadPolicy().onReadFromDisk();
            return skip0(n);
        } catch (UseManualSkipException e) {
            return super.skip(n);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class UseManualSkipException extends Exception {
        private UseManualSkipException() {
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.closed) {
            throw new IOException("Stream Closed");
        }
        return available0();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        synchronized (this.closeLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.guard.close();
            FileChannel fc = this.channel;
            if (fc != null) {
                fc.close();
            }
            if (this.isFdOwner) {
                IoBridge.closeAndSignalBlockedThreads(this.fd);
            }
        }
    }

    public final FileDescriptor getFD() throws IOException {
        if (this.fd != null) {
            return this.fd;
        }
        throw new IOException();
    }

    public FileChannel getChannel() {
        FileChannel fc = this.channel;
        if (fc == null) {
            synchronized (this) {
                fc = this.channel;
                if (fc == null) {
                    FileChannel open = FileChannelImpl.open(this.fd, this.path, true, false, this);
                    fc = open;
                    this.channel = open;
                    if (this.closed) {
                        try {
                            fc.close();
                        } catch (IOException ioe) {
                            throw new InternalError(ioe);
                        }
                    }
                }
            }
        }
        return fc;
    }

    protected void finalize() throws IOException {
        if (this.guard != null) {
            this.guard.warnIfOpen();
        }
        if (this.fd != null && this.fd != FileDescriptor.in) {
            close();
        }
    }
}
