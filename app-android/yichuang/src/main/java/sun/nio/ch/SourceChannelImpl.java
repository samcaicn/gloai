package sun.nio.ch;

import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.Pipe;
import java.nio.channels.spi.SelectorProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class SourceChannelImpl extends Pipe.SourceChannel implements SelChImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ST_INUSE = 0;
    private static final int ST_KILLED = 1;
    private static final int ST_UNINITIALIZED = -1;
    private static final NativeDispatcher nd = new FileDispatcherImpl();
    FileDescriptor fd;
    int fdVal;
    private final Object lock;
    private volatile int state;
    private final Object stateLock;
    private volatile long thread;

    @Override // sun.nio.ch.SelChImpl
    public FileDescriptor getFD() {
        return this.fd;
    }

    @Override // sun.nio.ch.SelChImpl
    public int getFDVal() {
        return this.fdVal;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SourceChannelImpl(SelectorProvider sp, FileDescriptor fd) {
        super(sp);
        this.thread = 0L;
        this.lock = new Object();
        this.stateLock = new Object();
        this.state = -1;
        this.fd = fd;
        this.fdVal = IOUtil.fdVal(fd);
        this.state = 0;
    }

    @Override // java.nio.channels.spi.AbstractSelectableChannel
    protected void implCloseSelectableChannel() throws IOException {
        synchronized (this.stateLock) {
            if (this.state != 1) {
                nd.preClose(this.fd);
            }
            long th = this.thread;
            if (th != 0) {
                NativeThread.signal(th);
            }
            if (!isRegistered()) {
                kill();
            }
        }
    }

    @Override // sun.nio.ch.SelChImpl
    public void kill() throws IOException {
        synchronized (this.stateLock) {
            if (this.state == 1) {
                return;
            }
            if (this.state == -1) {
                this.state = 1;
            } else {
                nd.close(this.fd);
                this.state = 1;
            }
        }
    }

    @Override // java.nio.channels.spi.AbstractSelectableChannel
    protected void implConfigureBlocking(boolean block) throws IOException {
        IOUtil.configureBlocking(this.fd, block);
    }

    public boolean translateReadyOps(int ops, int initialOps, SelectionKeyImpl sk) {
        int intOps = sk.nioInterestOps();
        int oldOps = sk.nioReadyOps();
        int newOps = initialOps;
        if ((Net.POLLNVAL & ops) != 0) {
            throw new Error("POLLNVAL detected");
        }
        if (((Net.POLLERR | Net.POLLHUP) & ops) != 0) {
            sk.nioReadyOps(intOps);
            if (((~oldOps) & intOps) != 0) {
                return true;
            }
            return $assertionsDisabled;
        }
        if ((Net.POLLIN & ops) != 0 && (intOps & 1) != 0) {
            newOps |= 1;
        }
        sk.nioReadyOps(newOps);
        if (((~oldOps) & newOps) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    @Override // sun.nio.ch.SelChImpl
    public boolean translateAndUpdateReadyOps(int ops, SelectionKeyImpl sk) {
        return translateReadyOps(ops, sk.nioReadyOps(), sk);
    }

    @Override // sun.nio.ch.SelChImpl
    public boolean translateAndSetReadyOps(int ops, SelectionKeyImpl sk) {
        return translateReadyOps(ops, 0, sk);
    }

    @Override // sun.nio.ch.SelChImpl
    public void translateAndSetInterestOps(int ops, SelectionKeyImpl sk) {
        if (ops == 1) {
            ops = Net.POLLIN;
        }
        sk.selector.putEventOps(sk, ops);
    }

    private void ensureOpen() throws IOException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer dst) throws IOException {
        if (dst == null) {
            throw new NullPointerException();
        }
        ensureOpen();
        synchronized (this.lock) {
            int n = 0;
            boolean z = true;
            try {
                begin();
                if (!isOpen()) {
                    return 0;
                }
                this.thread = NativeThread.current();
                do {
                    n = IOUtil.read(this.fd, dst, -1L, nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                int normalize = IOStatus.normalize(n);
                this.thread = 0L;
                if (n <= 0 && n != -2) {
                    z = false;
                }
                end(z);
                return normalize;
            } finally {
                this.thread = 0L;
                if (n <= 0 && n != -2) {
                    z = false;
                }
                end(z);
            }
        }
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
        if (offset < 0 || length < 0 || offset > dsts.length - length) {
            throw new IndexOutOfBoundsException();
        }
        return read(Util.subsequence(dsts, offset, length));
    }

    @Override // java.nio.channels.ScatteringByteChannel
    public long read(ByteBuffer[] dsts) throws IOException {
        if (dsts == null) {
            throw new NullPointerException();
        }
        ensureOpen();
        synchronized (this.lock) {
            long n = 0;
            boolean z = $assertionsDisabled;
            try {
                begin();
                if (!isOpen()) {
                    return 0L;
                }
                this.thread = NativeThread.current();
                do {
                    n = IOUtil.read(this.fd, dsts, nd);
                    if (n != -3) {
                        break;
                    }
                } while (isOpen());
                long normalize = IOStatus.normalize(n);
                this.thread = 0L;
                if (n > 0 || n == -2) {
                    z = true;
                }
                end(z);
                return normalize;
            } finally {
                this.thread = 0L;
                if (n > 0 || n == -2) {
                    z = true;
                }
                end(z);
            }
        }
    }
}
