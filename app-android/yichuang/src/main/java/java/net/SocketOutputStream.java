package java.net;

import dalvik.system.BlockGuard;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SocketOutputStream extends FileOutputStream {
    private boolean closing;
    private AbstractPlainSocketImpl impl;
    private Socket socket;
    private byte[] temp;

    private native void socketWrite0(FileDescriptor fileDescriptor, byte[] bArr, int i, int i2) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SocketOutputStream(AbstractPlainSocketImpl impl) throws IOException {
        super(impl.getFileDescriptor());
        this.impl = null;
        this.temp = new byte[1];
        this.socket = null;
        this.closing = false;
        this.impl = impl;
        this.socket = impl.getSocket();
    }

    @Override // java.io.FileOutputStream
    public final FileChannel getChannel() {
        return null;
    }

    private void socketWrite(byte[] b, int off, int len) throws IOException {
        if (len <= 0 || off < 0 || len > b.length - off) {
            if (len == 0) {
                return;
            } else {
                throw new ArrayIndexOutOfBoundsException("len == " + len + " off == " + off + " buffer length == " + b.length);
            }
        }
        FileDescriptor fd = this.impl.acquireFD();
        try {
            try {
                BlockGuard.getThreadPolicy().onNetwork();
                socketWrite0(fd, b, off, len);
            } catch (SocketException se) {
                if (!this.impl.isClosedOrPending()) {
                    throw se;
                }
                throw new SocketException("Socket closed");
            }
        } finally {
            this.impl.releaseFD();
        }
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(int b) throws IOException {
        this.temp[0] = (byte) b;
        socketWrite(this.temp, 0, 1);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(byte[] b) throws IOException {
        socketWrite(b, 0, b.length);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        socketWrite(b, off, len);
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // java.io.FileOutputStream
    protected void finalize() {
    }
}
