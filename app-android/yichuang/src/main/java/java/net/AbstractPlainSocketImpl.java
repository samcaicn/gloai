package java.net;

import dalvik.annotation.optimization.ReachabilitySensitive;
import dalvik.system.BlockGuard;
import dalvik.system.CloseGuard;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import sun.net.ConnectionResetException;
import sun.net.NetHooks;
import sun.net.ResourceManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AbstractPlainSocketImpl extends SocketImpl {
    public static final int SHUT_RD = 0;
    public static final int SHUT_WR = 1;
    private int resetState;
    protected boolean stream;
    int timeout;
    private boolean shut_rd = false;
    private boolean shut_wr = false;
    private SocketInputStream socketInputStream = null;
    private SocketOutputStream socketOutputStream = null;
    protected int fdUseCount = 0;

    @ReachabilitySensitive
    protected final Object fdLock = new Object();
    protected boolean closePending = false;
    private int CONNECTION_NOT_RESET = 0;
    private int CONNECTION_RESET_PENDING = 1;
    private int CONNECTION_RESET = 2;
    private final Object resetLock = new Object();

    @ReachabilitySensitive
    private final CloseGuard guard = CloseGuard.get();

    abstract void socketAccept(SocketImpl socketImpl) throws IOException;

    abstract int socketAvailable() throws IOException;

    abstract void socketBind(InetAddress inetAddress, int i) throws IOException;

    abstract void socketClose0(boolean z) throws IOException;

    abstract void socketConnect(InetAddress inetAddress, int i, int i2) throws IOException;

    abstract void socketCreate(boolean z) throws IOException;

    abstract Object socketGetOption(int i) throws SocketException;

    abstract void socketListen(int i) throws IOException;

    abstract void socketSendUrgentData(int i) throws IOException;

    abstract void socketSetOption(int i, Object obj) throws SocketException;

    abstract void socketShutdown(int i) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized void create(boolean stream) throws IOException {
        this.stream = stream;
        if (!stream) {
            ResourceManager.beforeUdpCreate();
            try {
                socketCreate(false);
            } catch (IOException ioe) {
                ResourceManager.afterUdpClose();
                throw ioe;
            }
        } else {
            socketCreate(true);
        }
        if (this.socket != null) {
            this.socket.setCreated();
        }
        if (this.serverSocket != null) {
            this.serverSocket.setCreated();
        }
        if (this.fd != null && this.fd.valid()) {
            this.guard.open("close");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void connect(String host, int port) throws UnknownHostException, IOException {
        try {
            InetAddress address = InetAddress.getByName(host);
            this.port = port;
            this.address = address;
            connectToAddress(address, port, this.timeout);
            if (1 == 0) {
                try {
                    close();
                } catch (IOException e) {
                }
            }
        } catch (Throwable th) {
            if (0 == 0) {
                try {
                    close();
                } catch (IOException e2) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void connect(InetAddress address, int port) throws IOException {
        this.port = port;
        this.address = address;
        try {
            connectToAddress(address, port, this.timeout);
        } catch (IOException e) {
            close();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void connect(SocketAddress address, int timeout) throws IOException {
        if (address != null) {
            try {
                if (address instanceof InetSocketAddress) {
                    InetSocketAddress addr = (InetSocketAddress) address;
                    if (addr.isUnresolved()) {
                        throw new UnknownHostException(addr.getHostName());
                    }
                    this.port = addr.getPort();
                    this.address = addr.getAddress();
                    connectToAddress(this.address, this.port, timeout);
                    if (1 == 0) {
                        try {
                            close();
                            return;
                        } catch (IOException e) {
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                if (0 == 0) {
                    try {
                        close();
                    } catch (IOException e2) {
                    }
                }
                throw th;
            }
        }
        throw new IllegalArgumentException("unsupported address type");
    }

    private void connectToAddress(InetAddress address, int port, int timeout) throws IOException {
        if (address.isAnyLocalAddress()) {
            doConnect(InetAddress.getLocalHost(), port, timeout);
        } else {
            doConnect(address, port, timeout);
        }
    }

    @Override // java.net.SocketOptions
    public void setOption(int opt, Object val) throws SocketException {
        if (isClosedOrPending()) {
            throw new SocketException("Socket Closed");
        }
        if (opt == 4102) {
            this.timeout = ((Integer) val).intValue();
        }
        socketSetOption(opt, val);
    }

    @Override // java.net.SocketOptions
    public Object getOption(int opt) throws SocketException {
        if (isClosedOrPending()) {
            throw new SocketException("Socket Closed");
        }
        if (opt == 4102) {
            return new Integer(this.timeout);
        }
        return socketGetOption(opt);
    }

    synchronized void doConnect(InetAddress address, int port, int timeout) throws IOException {
        synchronized (this.fdLock) {
            try {
                if (!this.closePending) {
                    try {
                        if (this.socket == null || !this.socket.isBound()) {
                            NetHooks.beforeTcpConnect(this.fd, address, port);
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                try {
                    acquireFD();
                    try {
                        BlockGuard.getThreadPolicy().onNetwork();
                        socketConnect(address, port, timeout);
                        synchronized (this.fdLock) {
                            try {
                                if (this.closePending) {
                                    throw new SocketException("Socket closed");
                                }
                                try {
                                    try {
                                        if (this.socket != null) {
                                            this.socket.setBound();
                                            this.socket.setConnected();
                                        }
                                        releaseFD();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        releaseFD();
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (IOException e) {
                    close();
                    throw e;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized void bind(InetAddress address, int lport) throws IOException {
        synchronized (this.fdLock) {
            try {
                if (!this.closePending) {
                    try {
                        if (this.socket == null || !this.socket.isBound()) {
                            NetHooks.beforeTcpBind(this.fd, address, lport);
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                socketBind(address, lport);
                if (this.socket != null) {
                    this.socket.setBound();
                }
                if (this.serverSocket != null) {
                    this.serverSocket.setBound();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized void listen(int count) throws IOException {
        socketListen(count);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void accept(SocketImpl s) throws IOException {
        acquireFD();
        try {
            BlockGuard.getThreadPolicy().onNetwork();
            socketAccept(s);
        } finally {
            releaseFD();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized InputStream getInputStream() throws IOException {
        try {
            synchronized (this.fdLock) {
                try {
                    if (isClosedOrPending()) {
                        throw new IOException("Socket Closed");
                    }
                    if (this.shut_rd) {
                        throw new IOException("Socket input is shutdown");
                    }
                    if (this.socketInputStream == null) {
                        this.socketInputStream = new SocketInputStream(this);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return this.socketInputStream;
    }

    void setInputStream(SocketInputStream in) {
        this.socketInputStream = in;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized OutputStream getOutputStream() throws IOException {
        try {
            synchronized (this.fdLock) {
                try {
                    if (isClosedOrPending()) {
                        throw new IOException("Socket Closed");
                    }
                    if (this.shut_wr) {
                        throw new IOException("Socket output is shutdown");
                    }
                    if (this.socketOutputStream == null) {
                        this.socketOutputStream = new SocketOutputStream(this);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return this.socketOutputStream;
    }

    void setAddress(InetAddress address) {
        this.address = address;
    }

    void setPort(int port) {
        this.port = port;
    }

    void setLocalPort(int localport) {
        this.localport = localport;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public synchronized int available() throws IOException {
        if (isClosedOrPending()) {
            throw new IOException("Stream closed.");
        }
        if (isConnectionReset() || this.shut_rd) {
            return 0;
        }
        int n = 0;
        try {
            n = socketAvailable();
            if (n == 0 && isConnectionResetPending()) {
                setConnectionReset();
            }
        } catch (ConnectionResetException e) {
            setConnectionResetPending();
            try {
                n = socketAvailable();
                if (n == 0) {
                    setConnectionReset();
                }
            } catch (ConnectionResetException e2) {
            }
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void close() throws IOException {
        synchronized (this.fdLock) {
            if (this.fd != null && this.fd.valid()) {
                if (!this.stream) {
                    ResourceManager.afterUdpClose();
                }
                if (!this.closePending) {
                    this.closePending = true;
                    this.guard.close();
                    if (this.fdUseCount != 0) {
                        this.fdUseCount--;
                        socketPreClose();
                    } else {
                        try {
                            socketPreClose();
                        } finally {
                            socketClose();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.net.SocketImpl
    public void reset() throws IOException {
        if (this.fd != null && this.fd.valid()) {
            socketClose();
            this.guard.close();
        }
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void shutdownInput() throws IOException {
        if (this.fd != null && this.fd.valid()) {
            socketShutdown(0);
            if (this.socketInputStream != null) {
                this.socketInputStream.setEOF(true);
            }
            this.shut_rd = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void shutdownOutput() throws IOException {
        if (this.fd != null && this.fd.valid()) {
            socketShutdown(1);
            this.shut_wr = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public boolean supportsUrgentData() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.net.SocketImpl
    public void sendUrgentData(int data) throws IOException {
        if (this.fd == null || !this.fd.valid()) {
            throw new IOException("Socket Closed");
        }
        socketSendUrgentData(data);
    }

    protected void finalize() throws IOException {
        if (this.guard != null) {
            this.guard.warnIfOpen();
        }
        close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDescriptor acquireFD() {
        FileDescriptor fileDescriptor;
        synchronized (this.fdLock) {
            this.fdUseCount++;
            fileDescriptor = this.fd;
        }
        return fileDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void releaseFD() {
        synchronized (this.fdLock) {
            this.fdUseCount--;
            if (this.fdUseCount == -1 && this.fd != null) {
                try {
                    socketClose();
                } catch (IOException e) {
                }
            }
        }
    }

    public boolean isConnectionReset() {
        boolean z;
        synchronized (this.resetLock) {
            z = this.resetState == this.CONNECTION_RESET;
        }
        return z;
    }

    public boolean isConnectionResetPending() {
        boolean z;
        synchronized (this.resetLock) {
            z = this.resetState == this.CONNECTION_RESET_PENDING;
        }
        return z;
    }

    public void setConnectionReset() {
        synchronized (this.resetLock) {
            this.resetState = this.CONNECTION_RESET;
        }
    }

    public void setConnectionResetPending() {
        synchronized (this.resetLock) {
            if (this.resetState == this.CONNECTION_NOT_RESET) {
                this.resetState = this.CONNECTION_RESET_PENDING;
            }
        }
    }

    public boolean isClosedOrPending() {
        synchronized (this.fdLock) {
            if (!this.closePending && this.fd != null && this.fd.valid()) {
                return false;
            }
            return true;
        }
    }

    public int getTimeout() {
        return this.timeout;
    }

    private void socketPreClose() throws IOException {
        socketClose0(true);
    }

    protected void socketClose() throws IOException {
        socketClose0(false);
    }
}
