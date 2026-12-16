package java.io;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FilterOutputStream extends OutputStream {
    private final Object closeLock = new Object();
    private volatile boolean closed;
    protected OutputStream out;

    public FilterOutputStream(OutputStream out) {
        this.out = out;
    }

    @Override // java.io.OutputStream
    public void write(int b) throws IOException {
        this.out.write(b);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b) throws IOException {
        write(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        if ((off | len | (b.length - (len + off)) | (off + len)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        for (int i = 0; i < len; i++) {
            write(b[off + i]);
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        synchronized (this.closeLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                flush();
                if (0 == 0) {
                    this.out.close();
                    return;
                }
                try {
                    this.out.close();
                } catch (Throwable closeException) {
                    if (null != closeException) {
                        closeException.addSuppressed(null);
                    }
                    throw closeException;
                }
            } catch (Throwable e) {
                try {
                    throw e;
                } catch (Throwable e2) {
                    try {
                        this.out.close();
                        throw e2;
                    } catch (Throwable closeException2) {
                        if ((e instanceof ThreadDeath) && !(closeException2 instanceof ThreadDeath)) {
                            e.addSuppressed(closeException2);
                            throw ((ThreadDeath) e);
                        }
                        if (e != closeException2) {
                            closeException2.addSuppressed(e);
                        }
                        throw closeException2;
                    }
                }
            }
        }
    }
}
