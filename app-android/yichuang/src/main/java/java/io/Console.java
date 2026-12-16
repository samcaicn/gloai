package java.io;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Formatter;
import sun.nio.cs.StreamDecoder;
import sun.nio.cs.StreamEncoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Console implements Flushable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Charset CHARSET;
    private static Console cons;
    private Formatter formatter;
    private Writer out;
    private PrintWriter pw;
    private char[] rcb;
    private Object readLock;
    private Reader reader;
    private boolean restoreEcho;
    private boolean shutdownHookInstalled;
    private Object writeLock;

    private static native boolean echo(boolean z) throws IOException;

    private static native String encoding();

    private static native boolean istty();

    static {
        String csname = encoding();
        Charset cs = null;
        if (csname != null) {
            try {
                cs = Charset.forName(csname);
            } catch (Exception e) {
            }
        }
        CHARSET = cs == null ? Charset.defaultCharset() : cs;
    }

    public PrintWriter writer() {
        return this.pw;
    }

    public Reader reader() {
        return this.reader;
    }

    public Console format(String fmt, Object... args) {
        this.formatter.format(fmt, args).flush();
        return this;
    }

    public Console printf(String format, Object... args) {
        return format(format, args);
    }

    public String readLine(String fmt, Object... args) {
        String line = null;
        synchronized (this.writeLock) {
            synchronized (this.readLock) {
                if (!fmt.isEmpty()) {
                    this.pw.format(fmt, args);
                }
                try {
                    char[] ca = readline(false);
                    if (ca != null) {
                        line = new String(ca);
                    }
                } catch (IOException x) {
                    throw new IOError(x);
                }
            }
        }
        return line;
    }

    public String readLine() {
        return readLine(String.EMPTY, new Object[0]);
    }

    public char[] readPassword(String fmt, Object... args) {
        char[] passwd;
        synchronized (this.writeLock) {
            synchronized (this.readLock) {
                try {
                    try {
                        this.restoreEcho = echo(false);
                        IOError ioe = null;
                        try {
                            try {
                                if (!fmt.isEmpty()) {
                                    this.pw.format(fmt, args);
                                }
                                passwd = readline(true);
                                try {
                                    if (this.restoreEcho) {
                                        this.restoreEcho = echo(true);
                                    }
                                } catch (IOException x) {
                                    if (0 == 0) {
                                        ioe = new IOError(x);
                                    } else {
                                        ioe.addSuppressed(x);
                                    }
                                }
                                if (ioe != null) {
                                    throw ioe;
                                }
                                this.pw.println();
                            } catch (IOException x2) {
                                IOError ioe2 = new IOError(x2);
                                try {
                                    if (!this.restoreEcho) {
                                        throw ioe2;
                                    }
                                    this.restoreEcho = echo(true);
                                    throw ioe2;
                                } catch (IOException x3) {
                                    ioe2.addSuppressed(x3);
                                    throw ioe2;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                if (this.restoreEcho) {
                                    this.restoreEcho = echo(true);
                                }
                            } catch (IOException x4) {
                                if (0 == 0) {
                                    ioe = new IOError(x4);
                                } else {
                                    ioe.addSuppressed(x4);
                                }
                            }
                            if (ioe != null) {
                                throw ioe;
                            }
                            throw th;
                        }
                    } catch (IOException x5) {
                        throw new IOError(x5);
                    }
                } catch (Throwable ioe3) {
                    throw ioe3;
                }
            }
        }
        return passwd;
    }

    public char[] readPassword() {
        return readPassword(String.EMPTY, new Object[0]);
    }

    @Override // java.io.Flushable
    public void flush() {
        this.pw.flush();
    }

    public Charset charset() {
        return CHARSET;
    }

    private char[] readline(boolean zeroOut) throws IOException {
        int len = this.reader.read(this.rcb, 0, this.rcb.length);
        if (len < 0) {
            return null;
        }
        if (this.rcb[len - 1] == '\r') {
            len--;
        } else if (this.rcb[len - 1] == '\n' && len - 1 > 0 && this.rcb[len - 1] == '\r') {
            len--;
        }
        char[] b = new char[len];
        if (len > 0) {
            System.arraycopy((Object) this.rcb, 0, (Object) b, 0, len);
            if (zeroOut) {
                Arrays.fill(this.rcb, 0, len, ' ');
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public char[] grow() {
        char[] t = new char[this.rcb.length * 2];
        System.arraycopy((Object) this.rcb, 0, (Object) t, 0, this.rcb.length);
        this.rcb = t;
        return this.rcb;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    class LineReader extends Reader {
        private Reader in;
        private char[] cb = new char[1024];
        private int nChars = 0;
        private int nextChar = 0;
        boolean leftoverLF = false;

        LineReader(Reader in) {
            this.in = in;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Reader
        public boolean ready() throws IOException {
            return this.in.ready();
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int offset, int length) throws IOException {
            int off;
            int n;
            int off2 = offset;
            int end = offset + length;
            if (offset < 0 || offset > cbuf.length || length < 0 || end < 0 || end > cbuf.length) {
                throw new IndexOutOfBoundsException();
            }
            synchronized (Console.this.readLock) {
                boolean eof = false;
                do {
                    try {
                        if (this.nextChar >= this.nChars) {
                            do {
                                n = this.in.read(this.cb, 0, this.cb.length);
                            } while (n == 0);
                            if (n > 0) {
                                this.nChars = n;
                                this.nextChar = 0;
                                if (n < this.cb.length && this.cb[n - 1] != '\n' && this.cb[n - 1] != '\r') {
                                    eof = true;
                                }
                            } else {
                                if (off2 - offset == 0) {
                                    return -1;
                                }
                                return off2 - offset;
                            }
                        }
                        if (this.leftoverLF && cbuf == Console.this.rcb && this.cb[this.nextChar] == '\n') {
                            this.nextChar++;
                        }
                        this.leftoverLF = false;
                        while (this.nextChar < this.nChars) {
                            int off3 = off2 + 1;
                            try {
                                char c = this.cb[this.nextChar];
                                cbuf[off2] = c;
                                char[] cArr = this.cb;
                                int i = this.nextChar;
                                this.nextChar = i + 1;
                                cArr[i] = 0;
                                if (c == '\n') {
                                    return off3 - offset;
                                }
                                if (c == '\r') {
                                    if (off3 == end) {
                                        if (cbuf == Console.this.rcb) {
                                            cbuf = Console.this.grow();
                                            int length2 = cbuf.length;
                                        } else {
                                            this.leftoverLF = true;
                                            return off3 - offset;
                                        }
                                    }
                                    if (this.nextChar == this.nChars && this.in.ready()) {
                                        this.nChars = this.in.read(this.cb, 0, this.cb.length);
                                        this.nextChar = 0;
                                    }
                                    if (this.nextChar < this.nChars && this.cb[this.nextChar] == '\n') {
                                        off = off3 + 1;
                                        cbuf[off3] = '\n';
                                        this.nextChar++;
                                    } else {
                                        off = off3;
                                    }
                                    return off - offset;
                                }
                                if (off3 != end) {
                                    off2 = off3;
                                } else if (cbuf == Console.this.rcb) {
                                    cbuf = Console.this.grow();
                                    end = cbuf.length;
                                    off2 = off3;
                                } else {
                                    return off3 - offset;
                                }
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } while (!eof);
                return off2 - offset;
            }
        }
    }

    public static Console console() {
        if (istty()) {
            if (cons == null) {
                cons = new Console();
            }
            return cons;
        }
        return null;
    }

    private Console() {
        this(new FileInputStream(FileDescriptor.in), new FileOutputStream(FileDescriptor.out));
    }

    private Console(InputStream inStream, OutputStream outStream) {
        this.readLock = new Object();
        this.writeLock = new Object();
        this.out = StreamEncoder.forOutputStreamWriter(outStream, this.writeLock, CHARSET);
        this.pw = new PrintWriter(this.out, true) { // from class: java.io.Console.1
            @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        };
        this.formatter = new Formatter(this.out);
        this.reader = new LineReader(StreamDecoder.forInputStreamReader(inStream, this.readLock, CHARSET));
        this.rcb = new char[1024];
    }
}
