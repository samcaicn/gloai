package java.net;

import dalvik.system.BlockGuard;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import sun.net.ConnectionResetException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SocketInputStream extends FileInputStream {
    private boolean closing;
    private boolean eof;
    private AbstractPlainSocketImpl impl;
    private Socket socket;
    private byte[] temp;

    private native int socketRead0(FileDescriptor fileDescriptor, byte[] bArr, int i, int i2, int i3) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocketInputStream(AbstractPlainSocketImpl impl) throws IOException {
        super(impl.getFileDescriptor());
        this.impl = null;
        this.socket = null;
        this.closing = false;
        this.impl = impl;
        this.socket = impl.getSocket();
    }

    @Override // java.io.FileInputStream
    public final FileChannel getChannel() {
        return null;
    }

    private int socketRead(FileDescriptor fd, byte[] b, int off, int len, int timeout) throws IOException {
        return socketRead0(fd, b, off, len, timeout);
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(byte[] b) throws IOException {
        return read(b, 0, b.length);
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(byte[] b, int off, int length) throws IOException {
        return read(b, off, length, this.impl.getTimeout());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int read(byte[] b, int off, int length, int timeout) throws IOException {
        int n;
        if (this.eof) {
            return -1;
        }
        if (this.impl.isConnectionReset()) {
            throw new SocketException("Connection reset");
        }
        if (length <= 0 || off < 0 || length > b.length - off) {
            if (length == 0) {
                return 0;
            }
            throw new ArrayIndexOutOfBoundsException("length == " + length + " off == " + off + " buffer length == " + b.length);
        }
        FileDescriptor fd = this.impl.acquireFD();
        try {
            BlockGuard.getThreadPolicy().onNetwork();
            n = socketRead(fd, b, off, length, timeout);
        } catch (ConnectionResetException e) {
            this.impl.setConnectionReset();
        } finally {
            this.impl.releaseFD();
        }
        if (n > 0) {
            return n;
        }
        if (this.impl.isClosedOrPending()) {
            throw new SocketException("Socket closed");
        }
        if (this.impl.isConnectionReset()) {
            throw new SocketException("Connection reset");
        }
        this.eof = true;
        return -1;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.eof) {
            return -1;
        }
        this.temp = new byte[1];
        int n = read(this.temp, 0, 1);
        if (n <= 0) {
            return -1;
        }
        return this.temp[0] & Character.DIRECTIONALITY_UNDEFINED;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public long skip(long numbytes) throws IOException {
        int r;
        if (numbytes <= 0) {
            return 0L;
        }
        long n = numbytes;
        int buflen = (int) Math.min(1024L, n);
        byte[] data = new byte[buflen];
        while (n > 0 && (r = read(data, 0, (int) Math.min(buflen, n))) >= 0) {
            n -= r;
        }
        return numbytes - n;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int available() throws IOException {
        if (this.eof) {
            return 0;
        }
        return this.impl.available();
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closing) {
            return;
        }
        this.closing = true;
        if (this.socket != null) {
            if (!this.socket.isClosed()) {
                this.socket.close();
            }
        } else {
            this.impl.close();
        }
        this.closing = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setEOF(boolean eof) {
        this.eof = eof;
    }

    @Override // java.io.FileInputStream
    protected void finalize() {
    }
}
