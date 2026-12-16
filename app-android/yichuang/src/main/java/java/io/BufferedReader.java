package java.io;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BufferedReader extends Reader {
    private static final int INVALIDATED = -2;
    private static final int UNMARKED = -1;
    private static int defaultCharBufferSize = 8192;
    private static int defaultExpectedLineLength = 80;
    private char[] cb;
    private Reader in;
    private int markedChar;
    private boolean markedSkipLF;
    private int nChars;
    private int nextChar;
    private int readAheadLimit;
    private boolean skipLF;

    public BufferedReader(Reader in, int sz) {
        super(in);
        this.markedChar = -1;
        this.readAheadLimit = 0;
        this.skipLF = false;
        this.markedSkipLF = false;
        if (sz <= 0) {
            throw new IllegalArgumentException("Buffer size <= 0");
        }
        this.in = in;
        this.cb = new char[sz];
        this.nChars = 0;
        this.nextChar = 0;
    }

    public BufferedReader(Reader in) {
        this(in, defaultCharBufferSize);
    }

    private void ensureOpen() throws IOException {
        if (this.in == null) {
            throw new IOException("Stream closed");
        }
    }

    private void fill() throws IOException {
        int nlength;
        int delta;
        int n;
        if (this.markedChar <= -1) {
            delta = 0;
        } else {
            int dst = this.nextChar;
            int delta2 = dst - this.markedChar;
            if (delta2 >= this.readAheadLimit) {
                this.markedChar = -2;
                this.readAheadLimit = 0;
                delta = 0;
            } else {
                int dst2 = this.readAheadLimit;
                if (dst2 <= this.cb.length) {
                    System.arraycopy((Object) this.cb, this.markedChar, (Object) this.cb, 0, delta2);
                    this.markedChar = 0;
                    nlength = delta2;
                } else {
                    int nlength2 = this.cb.length * 2;
                    if (nlength2 > this.readAheadLimit) {
                        nlength2 = this.readAheadLimit;
                    }
                    char[] ncb = new char[nlength2];
                    System.arraycopy((Object) this.cb, this.markedChar, (Object) ncb, 0, delta2);
                    this.cb = ncb;
                    this.markedChar = 0;
                    nlength = delta2;
                }
                this.nChars = delta2;
                this.nextChar = delta2;
                delta = nlength;
            }
        }
        do {
            n = this.in.read(this.cb, delta, this.cb.length - delta);
        } while (n == 0);
        if (n > 0) {
            this.nChars = delta + n;
            this.nextChar = delta;
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        synchronized (this.lock) {
            ensureOpen();
            while (true) {
                if (this.nextChar >= this.nChars) {
                    fill();
                    if (this.nextChar >= this.nChars) {
                        return -1;
                    }
                }
                if (!this.skipLF) {
                    break;
                }
                this.skipLF = false;
                if (this.cb[this.nextChar] != '\n') {
                    break;
                }
                this.nextChar++;
            }
            char[] cArr = this.cb;
            int i = this.nextChar;
            this.nextChar = i + 1;
            return cArr[i];
        }
    }

    private int read1(char[] cbuf, int off, int len) throws IOException {
        if (this.nextChar >= this.nChars) {
            if (len >= this.cb.length && this.markedChar <= -1 && !this.skipLF) {
                return this.in.read(cbuf, off, len);
            }
            fill();
        }
        if (this.nextChar >= this.nChars) {
            return -1;
        }
        if (this.skipLF) {
            this.skipLF = false;
            if (this.cb[this.nextChar] == '\n') {
                this.nextChar++;
                if (this.nextChar >= this.nChars) {
                    fill();
                }
                if (this.nextChar >= this.nChars) {
                    return -1;
                }
            }
        }
        int n = Math.min(len, this.nChars - this.nextChar);
        System.arraycopy((Object) this.cb, this.nextChar, (Object) cbuf, off, n);
        this.nextChar += n;
        return n;
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int off, int len) throws IOException {
        synchronized (this.lock) {
            ensureOpen();
            if (off < 0 || off > cbuf.length || len < 0 || off + len > cbuf.length || off + len < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (len == 0) {
                return 0;
            }
            int n = read1(cbuf, off, len);
            if (n <= 0) {
                return n;
            }
            while (n < len && this.in.ready()) {
                int n1 = read1(cbuf, off + n, len - n);
                if (n1 <= 0) {
                    break;
                }
                n += n1;
            }
            return n;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0019 A[Catch: all -> 0x009c, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x000b, B:11:0x0013, B:13:0x0019, B:14:0x001c, B:52:0x0024, B:54:0x002a, B:55:0x002e, B:57:0x0030, B:18:0x0039, B:20:0x0041, B:21:0x0046, B:22:0x004b, B:24:0x0051, B:27:0x005b, B:31:0x0060, B:40:0x0068, B:41:0x007d, B:43:0x0084, B:44:0x0086, B:47:0x0072, B:34:0x008a, B:36:0x0092), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String readLine(boolean r13) throws java.io.IOException {
        /*
            r12 = this;
            r0 = 0
            java.lang.Object r1 = r12.lock
            monitor-enter(r1)
            r12.ensureOpen()     // Catch: java.lang.Throwable -> L9c
            r2 = 0
            r3 = 1
            if (r13 != 0) goto L12
            boolean r4 = r12.skipLF     // Catch: java.lang.Throwable -> L9c
            if (r4 == 0) goto L10
            goto L12
        L10:
            r4 = r2
            goto L13
        L12:
            r4 = r3
        L13:
            int r5 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            int r6 = r12.nChars     // Catch: java.lang.Throwable -> L9c
            if (r5 < r6) goto L1c
            r12.fill()     // Catch: java.lang.Throwable -> L9c
        L1c:
            int r5 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            int r6 = r12.nChars     // Catch: java.lang.Throwable -> L9c
            if (r5 < r6) goto L33
            if (r0 == 0) goto L30
            int r2 = r0.length()     // Catch: java.lang.Throwable -> L9c
            if (r2 <= 0) goto L30
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9c
            return r2
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9c
            r1 = 0
            return r1
        L33:
            r5 = 0
            r6 = 0
            r7 = 10
            if (r4 == 0) goto L46
            char[] r8 = r12.cb     // Catch: java.lang.Throwable -> L9c
            int r9 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            char r8 = r8[r9]     // Catch: java.lang.Throwable -> L9c
            if (r8 != r7) goto L46
            int r8 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            int r8 = r8 + r3
            r12.nextChar = r8     // Catch: java.lang.Throwable -> L9c
        L46:
            r12.skipLF = r2     // Catch: java.lang.Throwable -> L9c
            r4 = 0
            int r8 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
        L4b:
            int r9 = r12.nChars     // Catch: java.lang.Throwable -> L9c
            r10 = 13
            if (r8 >= r9) goto L60
            char[] r9 = r12.cb     // Catch: java.lang.Throwable -> L9c
            char r9 = r9[r8]     // Catch: java.lang.Throwable -> L9c
            r6 = r9
            if (r6 == r7) goto L5e
            if (r6 != r10) goto L5b
            goto L5e
        L5b:
            int r8 = r8 + 1
            goto L4b
        L5e:
            r5 = 1
        L60:
            int r7 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            r12.nextChar = r8     // Catch: java.lang.Throwable -> L9c
            if (r5 == 0) goto L88
            if (r0 != 0) goto L72
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L9c
            char[] r9 = r12.cb     // Catch: java.lang.Throwable -> L9c
            int r11 = r8 - r7
            r2.<init>(r9, r7, r11)     // Catch: java.lang.Throwable -> L9c
            goto L7d
        L72:
            char[] r2 = r12.cb     // Catch: java.lang.Throwable -> L9c
            int r9 = r8 - r7
            r0.append(r2, r7, r9)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L9c
        L7d:
            int r9 = r12.nextChar     // Catch: java.lang.Throwable -> L9c
            int r9 = r9 + r3
            r12.nextChar = r9     // Catch: java.lang.Throwable -> L9c
            if (r6 != r10) goto L86
            r12.skipLF = r3     // Catch: java.lang.Throwable -> L9c
        L86:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9c
            return r2
        L88:
            if (r0 != 0) goto L92
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9c
            int r10 = java.io.BufferedReader.defaultExpectedLineLength     // Catch: java.lang.Throwable -> L9c
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L9c
            r0 = r9
        L92:
            char[] r9 = r12.cb     // Catch: java.lang.Throwable -> L9c
            int r10 = r8 - r7
            r0.append(r9, r7, r10)     // Catch: java.lang.Throwable -> L9c
            goto L13
        L9c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9c
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.io.BufferedReader.readLine(boolean):java.lang.String");
    }

    public String readLine() throws IOException {
        return readLine(false);
    }

    @Override // java.io.Reader
    public long skip(long n) throws IOException {
        long j;
        if (n < 0) {
            throw new IllegalArgumentException("skip value is negative");
        }
        synchronized (this.lock) {
            ensureOpen();
            long r = n;
            while (true) {
                if (r > 0) {
                    if (this.nextChar >= this.nChars) {
                        fill();
                    }
                    if (this.nextChar >= this.nChars) {
                        break;
                    }
                    if (this.skipLF) {
                        this.skipLF = false;
                        if (this.cb[this.nextChar] == '\n') {
                            this.nextChar++;
                        }
                    }
                    long d = this.nChars - this.nextChar;
                    if (r <= d) {
                        this.nextChar = (int) (this.nextChar + r);
                        r = 0;
                        break;
                    }
                    r -= d;
                    this.nextChar = this.nChars;
                } else {
                    break;
                }
            }
            j = n - r;
        }
        return j;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        boolean z;
        synchronized (this.lock) {
            ensureOpen();
            if (this.skipLF) {
                if (this.nextChar >= this.nChars && this.in.ready()) {
                    fill();
                }
                if (this.nextChar < this.nChars) {
                    if (this.cb[this.nextChar] == '\n') {
                        this.nextChar++;
                    }
                    this.skipLF = false;
                }
            }
            z = this.nextChar < this.nChars || this.in.ready();
        }
        return z;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public void mark(int readAheadLimit) throws IOException {
        if (readAheadLimit < 0) {
            throw new IllegalArgumentException("Read-ahead limit < 0");
        }
        synchronized (this.lock) {
            ensureOpen();
            this.readAheadLimit = readAheadLimit;
            this.markedChar = this.nextChar;
            this.markedSkipLF = this.skipLF;
        }
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        String str;
        synchronized (this.lock) {
            ensureOpen();
            if (this.markedChar < 0) {
                if (this.markedChar == -2) {
                    str = "Mark invalid";
                } else {
                    str = "Stream not marked";
                }
                throw new IOException(str);
            }
            this.nextChar = this.markedChar;
            this.skipLF = this.markedSkipLF;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.lock) {
            if (this.in == null) {
                return;
            }
            try {
                this.in.close();
            } finally {
                this.in = null;
                this.cb = null;
            }
        }
    }

    public Stream<String> lines() {
        Iterator<String> iter = new Iterator<String>() { // from class: java.io.BufferedReader.1
            String nextLine = null;

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.nextLine != null) {
                    return true;
                }
                try {
                    this.nextLine = BufferedReader.this.readLine();
                    return this.nextLine != null;
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }

            @Override // java.util.Iterator
            public String next() {
                if (this.nextLine != null || hasNext()) {
                    String line = this.nextLine;
                    this.nextLine = null;
                    return line;
                }
                throw new NoSuchElementException();
            }
        };
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(iter, 272), false);
    }
}
