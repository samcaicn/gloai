package sun.nio.ch;

import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.BlockGuard;
import dalvik.system.CloseGuard;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.NonReadableChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.OverlappingFileLockException;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipUtils;
import jdk.internal.access.JavaIOFileDescriptorAccess;
import jdk.internal.access.SharedSecrets;
import sun.misc.Cleaner;
import sun.security.action.GetPropertyAction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FileChannelImpl extends FileChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long MAPPED_TRANSFER_SIZE = 8388608;
    private static final int MAP_PV = 2;
    private static final int MAP_RO = 0;
    private static final int MAP_RW = 1;
    private static final int TRANSFER_SIZE = 8192;
    private static boolean isSharedFileLockTable;
    private static volatile boolean propertyChecked;

    @ReachabilitySensitive
    public final FileDescriptor fd;
    private volatile FileLockTable fileLockTable;
    private final Object parent;
    private final String path;
    private final boolean readable;
    private final boolean writable;
    private static final JavaIOFileDescriptorAccess fdAccess = SharedSecrets.getJavaIOFileDescriptorAccess();
    private static volatile boolean transferSupported = true;
    private static volatile boolean pipeSupported = true;
    private static volatile boolean fileSupported = true;
    private static final long allocationGranularity = initIDs();
    private final NativeThreadSet threads = new NativeThreadSet(2);
    private final Object positionLock = new Object();

    @ReachabilitySensitive
    private final CloseGuard guard = CloseGuard.get();
    private final FileDispatcher nd = new FileDispatcherImpl();

    private static native long initIDs();

    private native long map0(int i, long j, long j2) throws IOException;

    private native long position0(FileDescriptor fileDescriptor, long j);

    private native long transferTo0(FileDescriptor fileDescriptor, long j, long j2, FileDescriptor fileDescriptor2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int unmap0(long j, long j2);

    private FileChannelImpl(FileDescriptor fd, String path, boolean readable, boolean writable, Object parent) {
        this.fd = fd;
        this.readable = readable;
        this.writable = writable;
        this.parent = parent;
        this.path = path;
        if (fd != null && fd.valid()) {
            this.guard.open("close");
        }
    }

    public static FileChannel open(FileDescriptor fd, String path, boolean readable, boolean writable, Object parent) {
        return new FileChannelImpl(fd, path, readable, writable, parent);
    }

    private void ensureOpen() throws IOException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
    }

    @Override // java.nio.channels.spi.AbstractInterruptibleChannel
    protected void implCloseChannel() throws IOException {
        this.guard.close();
        if (this.fileLockTable != null) {
            for (FileLock fl : this.fileLockTable.removeAll()) {
                synchronized (fl) {
                    if (fl.isValid()) {
                        this.nd.release(this.fd, fl.position(), fl.size());
                        ((FileLockImpl) fl).invalidate();
                    }
                }
            }
        }
        this.threads.signalAndWait();
        if (this.parent != null) {
            ((Closeable) this.parent).close();
        } else {
            this.nd.close(this.fd);
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.guard != null) {
                this.guard.warnIfOpen();
            }
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer dst) throws IOException {
        ensureOpen();
        if (!this.readable) {
            throw new NonReadableChannelException();
        }
        synchronized (this.positionLock) {
            int n = 0;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (!isOpen()) {
                    return 0;
                }
                do {
                    n = IOUtil.read(this.fd, dst, -1L, this.nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                int normalize = IOStatus.normalize(n);
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
        if (offset < 0 || length < 0 || offset > dsts.length - length) {
            throw new IndexOutOfBoundsException();
        }
        ensureOpen();
        if (!this.readable) {
            throw new NonReadableChannelException();
        }
        synchronized (this.positionLock) {
            long n = 0;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (!isOpen()) {
                    return 0L;
                }
                do {
                    n = IOUtil.read(this.fd, dsts, offset, length, this.nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                long normalize = IOStatus.normalize(n);
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer src) throws IOException {
        ensureOpen();
        if (!this.writable) {
            throw new NonWritableChannelException();
        }
        synchronized (this.positionLock) {
            int n = 0;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (!isOpen()) {
                    return 0;
                }
                do {
                    n = IOUtil.write(this.fd, src, -1L, this.nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                int normalize = IOStatus.normalize(n);
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.GatheringByteChannel
    public long write(ByteBuffer[] srcs, int offset, int length) throws IOException {
        if (offset < 0 || length < 0 || offset > srcs.length - length) {
            throw new IndexOutOfBoundsException();
        }
        ensureOpen();
        if (!this.writable) {
            throw new NonWritableChannelException();
        }
        synchronized (this.positionLock) {
            long n = 0;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (!isOpen()) {
                    return 0L;
                }
                do {
                    n = IOUtil.write(this.fd, srcs, offset, length, this.nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                long normalize = IOStatus.normalize(n);
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.threads.remove(ti);
                if (n <= 0) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public long position() throws IOException {
        ensureOpen();
        synchronized (this.positionLock) {
            long p = -1;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (isOpen()) {
                    boolean append = fdAccess.getAppend(this.fd);
                    if (append) {
                        BlockGuard.getThreadPolicy().onWriteToDisk();
                    }
                    do {
                        p = append ? this.nd.size(this.fd) : position0(this.fd, -1L);
                        if (p != -3) {
                            break;
                        }
                    } while (isOpen());
                    return IOStatus.normalize(p);
                }
                this.threads.remove(ti);
                if (-1 <= -1) {
                    z = false;
                }
                end(z);
                return 0L;
            } finally {
                this.threads.remove(ti);
                if (p <= -1) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public FileChannel position(long newPosition) throws IOException {
        ensureOpen();
        if (newPosition < 0) {
            throw new IllegalArgumentException();
        }
        synchronized (this.positionLock) {
            long p = -1;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (isOpen()) {
                    BlockGuard.getThreadPolicy().onReadFromDisk();
                    do {
                        p = position0(this.fd, newPosition);
                        if (p != -3) {
                            break;
                        }
                    } while (isOpen());
                    return this;
                }
                this.threads.remove(ti);
                if (-1 <= -1) {
                    z = false;
                }
                end(z);
                return null;
            } finally {
                this.threads.remove(ti);
                if (p <= -1) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public long size() throws IOException {
        ensureOpen();
        synchronized (this.positionLock) {
            long s = -1;
            int ti = -1;
            boolean z = true;
            try {
                begin();
                ti = this.threads.add();
                if (!isOpen()) {
                    return -1L;
                }
                do {
                    s = this.nd.size(this.fd);
                    if (s != -3) {
                        break;
                    }
                } while (isOpen());
                long normalize = IOStatus.normalize(s);
                this.threads.remove(ti);
                if (s <= -1) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.threads.remove(ti);
                if (s <= -1) {
                    z = false;
                }
                end(z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0092, code lost:
    
        if (r20 < r15) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        r5 = r19.nd.truncate(r19.fd, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009e, code lost:
    
        if (r5 != (-3)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
    
        if (isOpen() != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00aa, code lost:
    
        if (isOpen() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        r19.threads.remove(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b2, code lost:
    
        if (r5 <= (-1)) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b4, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b7, code lost:
    
        end(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bb, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        r11 = sun.nio.ch.FileChannelImpl.$assertionsDisabled;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00be, code lost:
    
        if (r6 <= r20) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c0, code lost:
    
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c2, code lost:
    
        r11 = position0(r19.fd, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00cb, code lost:
    
        if (r11 != (-3)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d1, code lost:
    
        if (isOpen() != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00d4, code lost:
    
        r19.threads.remove(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d9, code lost:
    
        if (r5 <= (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00db, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00de, code lost:
    
        end(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00e2, code lost:
    
        return r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00dd, code lost:
    
        r11 = sun.nio.ch.FileChannelImpl.$assertionsDisabled;
     */
    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.nio.channels.FileChannel truncate(long r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.nio.ch.FileChannelImpl.truncate(long):java.nio.channels.FileChannel");
    }

    @Override // java.nio.channels.FileChannel
    public void force(boolean metaData) throws IOException {
        ensureOpen();
        int rv = -1;
        int ti = -1;
        try {
            begin();
            ti = this.threads.add();
            if (!isOpen()) {
                return;
            }
            do {
                rv = this.nd.force(this.fd, metaData);
                if (rv != -3) {
                    break;
                }
            } while (isOpen());
            this.threads.remove(ti);
            end(rv > -1);
        } finally {
            this.threads.remove(ti);
            end(rv > -1);
        }
    }

    private long transferToDirectlyInternal(long position, int icount, WritableByteChannel target, FileDescriptor targetFD) throws IOException {
        long n = -1;
        int ti = -1;
        try {
            begin();
            int ti2 = this.threads.add();
            try {
                if (!isOpen()) {
                    this.threads.remove(ti2);
                    end(-1 > -1);
                    return -1L;
                }
                BlockGuard.getThreadPolicy().onWriteToDisk();
                long n2 = -1;
                do {
                    try {
                        n2 = transferTo0(this.fd, position, icount, targetFD);
                        if (n2 != -3) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        ti = ti2;
                        n = n2;
                        this.threads.remove(ti);
                        end(n > -1);
                        throw th;
                    }
                } while (isOpen());
                if (n2 == -6) {
                    if (target instanceof SinkChannelImpl) {
                        pipeSupported = $assertionsDisabled;
                    }
                    if (target instanceof FileChannelImpl) {
                        fileSupported = $assertionsDisabled;
                    }
                    this.threads.remove(ti2);
                    end(n2 > -1);
                    return -6L;
                }
                if (n2 == -4) {
                    transferSupported = $assertionsDisabled;
                    this.threads.remove(ti2);
                    end(n2 > -1);
                    return -4L;
                }
                long normalize = IOStatus.normalize(n2);
                this.threads.remove(ti2);
                end(n2 > -1);
                return normalize;
            } catch (Throwable th2) {
                th = th2;
                ti = ti2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long transferToDirectly(long position, int icount, WritableByteChannel writableByteChannel) throws IOException {
        FileDescriptor targetFD;
        long transferToDirectlyInternal;
        if (!transferSupported) {
            return -4L;
        }
        if (writableByteChannel instanceof FileChannelImpl) {
            if (!fileSupported) {
                return -6L;
            }
            FileDescriptor targetFD2 = ((FileChannelImpl) writableByteChannel).fd;
            targetFD = targetFD2;
        } else if (!(writableByteChannel instanceof SelChImpl)) {
            targetFD = null;
        } else {
            if ((writableByteChannel instanceof SinkChannelImpl) && !pipeSupported) {
                return -6L;
            }
            SelectableChannel sc = (SelectableChannel) writableByteChannel;
            if (!this.nd.canTransferToDirectly(sc)) {
                return -6L;
            }
            FileDescriptor targetFD3 = ((SelChImpl) writableByteChannel).getFD();
            targetFD = targetFD3;
        }
        if (targetFD == null) {
            return -4L;
        }
        int thisFDVal = IOUtil.fdVal(this.fd);
        int targetFDVal = IOUtil.fdVal(targetFD);
        if (thisFDVal == targetFDVal) {
            return -4L;
        }
        if (this.nd.transferToDirectlyNeedsPositionLock()) {
            synchronized (this.positionLock) {
                long pos = position();
                try {
                    transferToDirectlyInternal = transferToDirectlyInternal(position, icount, writableByteChannel, targetFD);
                } finally {
                    position(pos);
                }
            }
            return transferToDirectlyInternal;
        }
        return transferToDirectlyInternal(position, icount, writableByteChannel, targetFD);
    }

    /* JADX WARN: Finally extract failed */
    private long transferToTrustedChannel(long position, long count, WritableByteChannel target) throws IOException {
        boolean isSelChImpl = target instanceof SelChImpl;
        if (!(target instanceof FileChannelImpl) && !isSelChImpl) {
            return -4L;
        }
        long remaining = count;
        long position2 = position;
        while (true) {
            if (remaining <= 0) {
                break;
            }
            long size = Math.min(remaining, MAPPED_TRANSFER_SIZE);
            try {
                MappedByteBuffer dbb = map(FileChannel.MapMode.READ_ONLY, position2, size);
                try {
                    int n = target.write(dbb);
                    remaining -= n;
                    if (!isSelChImpl) {
                        position2 += n;
                        unmap(dbb);
                    } else {
                        unmap(dbb);
                        break;
                    }
                } catch (Throwable th) {
                    unmap(dbb);
                    throw th;
                }
            } catch (ClosedByInterruptException e) {
                try {
                    close();
                    throw e;
                } catch (Throwable suppressed) {
                    e.addSuppressed(suppressed);
                    throw e;
                }
            } catch (IOException ioe) {
                if (remaining == count) {
                    throw ioe;
                }
            }
        }
        return count - remaining;
    }

    private long transferToArbitraryChannel(long position, int icount, WritableByteChannel target) throws IOException {
        int c = Math.min(icount, 8192);
        ByteBuffer bb = Util.getTemporaryDirectBuffer(c);
        long tw = 0;
        long pos = position;
        try {
            Util.erase(bb);
            while (tw < icount) {
                bb.limit(Math.min((int) (icount - tw), 8192));
                int nr = read(bb, pos);
                if (nr <= 0) {
                    break;
                }
                bb.flip();
                int nw = target.write(bb);
                tw += nw;
                if (nw != nr) {
                    break;
                }
                pos += nw;
                bb.clear();
            }
            return tw;
        } catch (IOException x) {
            if (tw > 0) {
                return tw;
            }
            throw x;
        } finally {
            Util.releaseTemporaryDirectBuffer(bb);
        }
    }

    @Override // java.nio.channels.FileChannel
    public long transferTo(long position, long count, WritableByteChannel target) throws IOException {
        int icount;
        ensureOpen();
        if (!target.isOpen()) {
            throw new ClosedChannelException();
        }
        if (!this.readable) {
            throw new NonReadableChannelException();
        }
        if ((target instanceof FileChannelImpl) && !((FileChannelImpl) target).writable) {
            throw new NonWritableChannelException();
        }
        if (position < 0 || count < 0) {
            throw new IllegalArgumentException();
        }
        long sz = size();
        if (position > sz) {
            return 0L;
        }
        int icount2 = (int) Math.min(count, ZipUtils.UPPER_UNIXTIME_BOUND);
        if (sz - position >= icount2) {
            icount = icount2;
        } else {
            icount = (int) (sz - position);
        }
        long n = transferToDirectly(position, icount, target);
        if (n >= 0) {
            return n;
        }
        int icount3 = icount;
        long n2 = transferToTrustedChannel(position, icount, target);
        return n2 >= 0 ? n2 : transferToArbitraryChannel(position, icount3, target);
    }

    private long transferFromFileChannel(FileChannelImpl src, long position, long count) throws IOException {
        long remaining;
        if (!src.readable) {
            throw new NonReadableChannelException();
        }
        synchronized (src.positionLock) {
            try {
                long pos = src.position();
                long remaining2 = Math.min(count, src.size() - pos);
                long p = pos;
                long position2 = position;
                long remaining3 = remaining2;
                while (remaining3 > 0) {
                    try {
                        long size = Math.min(remaining3, MAPPED_TRANSFER_SIZE);
                        remaining = remaining3;
                        long position3 = position2;
                        long position4 = p;
                        try {
                            MappedByteBuffer bb = src.map(FileChannel.MapMode.READ_ONLY, position4, size);
                            try {
                                try {
                                    long n = write(bb, position3);
                                    p += n;
                                    long position5 = position3 + n;
                                    long remaining4 = remaining - n;
                                    try {
                                        unmap(bb);
                                        position2 = position5;
                                        remaining3 = remaining4;
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                } finally {
                                    unmap(bb);
                                }
                            } catch (IOException ioe) {
                                if (remaining == remaining2) {
                                    throw ioe;
                                }
                                unmap(bb);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                remaining = remaining3;
                long nwritten = remaining2 - remaining;
                src.position(pos + nwritten);
                return nwritten;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    private long transferFromArbitraryChannel(ReadableByteChannel src, long position, long count) throws IOException {
        int c = (int) Math.min(count, 8192L);
        ByteBuffer bb = Util.getTemporaryDirectBuffer(c);
        long tw = 0;
        long pos = position;
        try {
            Util.erase(bb);
            while (tw < count) {
                bb.limit((int) Math.min(count - tw, 8192L));
                try {
                    int nr = src.read(bb);
                    if (nr <= 0) {
                        break;
                    }
                    bb.flip();
                    try {
                        try {
                            int nw = write(bb, pos);
                            tw += nw;
                            if (nw != nr) {
                                break;
                            }
                            pos += nw;
                            bb.clear();
                        } catch (IOException e) {
                            x = e;
                            if (tw <= 0) {
                                throw x;
                            }
                            Util.releaseTemporaryDirectBuffer(bb);
                            return tw;
                        }
                    } catch (Throwable th) {
                        x = th;
                        Util.releaseTemporaryDirectBuffer(bb);
                        throw x;
                    }
                } catch (IOException e2) {
                    x = e2;
                } catch (Throwable th2) {
                    x = th2;
                    Util.releaseTemporaryDirectBuffer(bb);
                    throw x;
                }
            }
            Util.releaseTemporaryDirectBuffer(bb);
            return tw;
        } catch (IOException e3) {
            x = e3;
        } catch (Throwable th3) {
            x = th3;
        }
    }

    @Override // java.nio.channels.FileChannel
    public long transferFrom(ReadableByteChannel src, long position, long count) throws IOException {
        ensureOpen();
        if (!src.isOpen()) {
            throw new ClosedChannelException();
        }
        if (!this.writable) {
            throw new NonWritableChannelException();
        }
        if (position < 0 || count < 0) {
            throw new IllegalArgumentException();
        }
        if (position > size()) {
            return 0L;
        }
        if (src instanceof FileChannelImpl) {
            return transferFromFileChannel((FileChannelImpl) src, position, count);
        }
        return transferFromArbitraryChannel(src, position, count);
    }

    @Override // java.nio.channels.FileChannel
    public int read(ByteBuffer dst, long position) throws IOException {
        int readInternal;
        if (dst == null) {
            throw new NullPointerException();
        }
        if (position < 0) {
            throw new IllegalArgumentException("Negative position");
        }
        if (!this.readable) {
            throw new NonReadableChannelException();
        }
        ensureOpen();
        if (this.nd.needsPositionLock()) {
            synchronized (this.positionLock) {
                readInternal = readInternal(dst, position);
            }
            return readInternal;
        }
        return readInternal(dst, position);
    }

    /* JADX WARN: Finally extract failed */
    private int readInternal(ByteBuffer dst, long position) throws IOException {
        int n = 0;
        int ti = -1;
        try {
            begin();
            ti = this.threads.add();
            if (!isOpen()) {
                this.threads.remove(ti);
                end(0 > 0);
                return -1;
            }
            do {
                n = IOUtil.read(this.fd, dst, position, this.nd);
                if (n != -3) {
                    break;
                }
            } while (isOpen());
            int normalize = IOStatus.normalize(n);
            this.threads.remove(ti);
            end(n > 0);
            return normalize;
        } catch (Throwable th) {
            this.threads.remove(ti);
            end(n > 0);
            throw th;
        }
    }

    @Override // java.nio.channels.FileChannel
    public int write(ByteBuffer src, long position) throws IOException {
        int writeInternal;
        if (src == null) {
            throw new NullPointerException();
        }
        if (position < 0) {
            throw new IllegalArgumentException("Negative position");
        }
        if (!this.writable) {
            throw new NonWritableChannelException();
        }
        ensureOpen();
        if (this.nd.needsPositionLock()) {
            synchronized (this.positionLock) {
                writeInternal = writeInternal(src, position);
            }
            return writeInternal;
        }
        return writeInternal(src, position);
    }

    /* JADX WARN: Finally extract failed */
    private int writeInternal(ByteBuffer src, long position) throws IOException {
        int n = 0;
        int ti = -1;
        try {
            begin();
            ti = this.threads.add();
            if (!isOpen()) {
                this.threads.remove(ti);
                end(0 > 0);
                return -1;
            }
            do {
                n = IOUtil.write(this.fd, src, position, this.nd);
                if (n != -3) {
                    break;
                }
            } while (isOpen());
            int normalize = IOStatus.normalize(n);
            this.threads.remove(ti);
            end(n > 0);
            return normalize;
        } catch (Throwable th) {
            this.threads.remove(ti);
            end(n > 0);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Unmapper implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static volatile int count;
        private static final NativeDispatcher nd = new FileDispatcherImpl();
        static volatile long totalCapacity;
        static volatile long totalSize;
        private volatile long address;
        private final int cap;
        private final FileDescriptor fd;
        private final long size;

        private Unmapper(long address, long size, int cap, FileDescriptor fd) {
            this.address = address;
            this.size = size;
            this.cap = cap;
            this.fd = fd;
            synchronized (Unmapper.class) {
                count++;
                totalSize += size;
                totalCapacity += cap;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.address == 0) {
                return;
            }
            FileChannelImpl.unmap0(this.address, this.size);
            this.address = 0L;
            if (this.fd.valid()) {
                try {
                    nd.close(this.fd);
                } catch (IOException e) {
                }
            }
            synchronized (Unmapper.class) {
                count--;
                totalSize -= this.size;
                totalCapacity -= this.cap;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void unmap(MappedByteBuffer mappedByteBuffer) {
        Cleaner cl = ((DirectBuffer) mappedByteBuffer).cleaner();
        if (cl != null) {
            cl.clean();
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:47:0x00ad */
    @Override // java.nio.channels.FileChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.nio.MappedByteBuffer map(java.nio.channels.FileChannel.MapMode r32, long r33, long r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.nio.ch.FileChannelImpl.map(java.nio.channels.FileChannel$MapMode, long, long):java.nio.MappedByteBuffer");
    }

    private static boolean isSharedFileLockTable() {
        boolean z;
        if (!propertyChecked) {
            synchronized (FileChannelImpl.class) {
                if (!propertyChecked) {
                    String value = (String) AccessController.doPrivileged(new GetPropertyAction("sun.nio.ch.disableSystemWideOverlappingFileLockCheck"));
                    if (value != null && !value.equals("false")) {
                        z = $assertionsDisabled;
                        isSharedFileLockTable = z;
                        propertyChecked = true;
                    }
                    z = true;
                    isSharedFileLockTable = z;
                    propertyChecked = true;
                }
            }
        }
        return isSharedFileLockTable;
    }

    private FileLockTable fileLockTable() throws IOException {
        if (this.fileLockTable == null) {
            synchronized (this) {
                if (this.fileLockTable == null) {
                    if (isSharedFileLockTable()) {
                        int ti = this.threads.add();
                        try {
                            ensureOpen();
                            this.fileLockTable = FileLockTable.newSharedFileLockTable(this, this.fd);
                            this.threads.remove(ti);
                        } catch (Throwable th) {
                            this.threads.remove(ti);
                            throw th;
                        }
                    } else {
                        this.fileLockTable = new SimpleFileLockTable();
                    }
                }
            }
        }
        return this.fileLockTable;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00d6  */
    @Override // java.nio.channels.FileChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.nio.channels.FileLock lock(long r18, long r20, boolean r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.nio.ch.FileChannelImpl.lock(long, long, boolean):java.nio.channels.FileLock");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4, types: [long] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // java.nio.channels.FileChannel
    public FileLock tryLock(long position, long size, boolean shared) throws IOException {
        int i;
        ensureOpen();
        if (shared && !this.readable) {
            throw new NonReadableChannelException();
        }
        if (!shared && !this.writable) {
            throw new NonWritableChannelException();
        }
        FileLockImpl fli = new FileLockImpl(this, position, size, shared);
        FileLockTable flt = fileLockTable();
        flt.add(fli);
        int ti = this.threads.add();
        try {
            try {
                try {
                    ensureOpen();
                    i = position;
                    int result = this.nd.lock(this.fd, $assertionsDisabled, i, size, shared);
                    if (result == -1) {
                        try {
                            flt.remove(fli);
                            this.threads.remove(ti);
                            return null;
                        } catch (Throwable th) {
                            e = th;
                            i = ti;
                            this.threads.remove(i);
                            throw e;
                        }
                    }
                    if (result != 1) {
                        this.threads.remove(ti);
                        return fli;
                    }
                    FileLockImpl fli2 = new FileLockImpl(this, position, size, $assertionsDisabled);
                    flt.replace(fli, fli2);
                    this.threads.remove(ti);
                    return fli2;
                } catch (Throwable th2) {
                    e = th2;
                }
            } catch (Throwable th3) {
                e = th3;
                i = ti;
            }
        } catch (IOException e) {
            flt.remove(fli);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void release(FileLockImpl fli) throws IOException {
        int ti = this.threads.add();
        try {
            ensureOpen();
            this.nd.release(this.fd, fli.position(), fli.size());
            this.threads.remove(ti);
            this.fileLockTable.remove(fli);
        } catch (Throwable th) {
            this.threads.remove(ti);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class SimpleFileLockTable extends FileLockTable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final List<FileLock> lockList = new ArrayList(2);

        private void checkList(long position, long size) throws OverlappingFileLockException {
            for (FileLock fl : this.lockList) {
                if (fl.overlaps(position, size)) {
                    throw new OverlappingFileLockException();
                }
            }
        }

        @Override // sun.nio.ch.FileLockTable
        public void add(FileLock fl) throws OverlappingFileLockException {
            synchronized (this.lockList) {
                checkList(fl.position(), fl.size());
                this.lockList.add(fl);
            }
        }

        @Override // sun.nio.ch.FileLockTable
        public void remove(FileLock fl) {
            synchronized (this.lockList) {
                this.lockList.remove(fl);
            }
        }

        @Override // sun.nio.ch.FileLockTable
        public List<FileLock> removeAll() {
            List<FileLock> result;
            synchronized (this.lockList) {
                result = new ArrayList<>(this.lockList);
                this.lockList.clear();
            }
            return result;
        }

        @Override // sun.nio.ch.FileLockTable
        public void replace(FileLock fl1, FileLock fl2) {
            synchronized (this.lockList) {
                this.lockList.remove(fl1);
                this.lockList.add(fl2);
            }
        }
    }
}
