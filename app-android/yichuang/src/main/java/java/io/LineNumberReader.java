package java.io;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LineNumberReader extends BufferedReader {
    private static final int maxSkipBufferSize = 8192;
    private int lineNumber;
    private int markedLineNumber;
    private boolean markedSkipLF;
    private char[] skipBuffer;
    private boolean skipLF;

    public LineNumberReader(Reader in) {
        super(in);
        this.lineNumber = 0;
        this.skipBuffer = null;
    }

    public LineNumberReader(Reader in, int sz) {
        super(in, sz);
        this.lineNumber = 0;
        this.skipBuffer = null;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0018. Please report as an issue. */
    @Override // java.io.BufferedReader, java.io.Reader
    public int read() throws IOException {
        synchronized (this.lock) {
            int c = super.read();
            if (this.skipLF) {
                if (c == 10) {
                    c = super.read();
                }
                this.skipLF = false;
            }
            switch (c) {
                case 13:
                    this.skipLF = true;
                case 10:
                    this.lineNumber++;
                    return 10;
                default:
                    return c;
            }
        }
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read(char[] cbuf, int off, int len) throws IOException {
        int n;
        synchronized (this.lock) {
            n = super.read(cbuf, off, len);
            for (int i = off; i < off + n; i++) {
                char c = cbuf[i];
                if (this.skipLF) {
                    this.skipLF = false;
                    if (c == '\n') {
                    }
                }
                switch (c) {
                    case '\n':
                        break;
                    case '\r':
                        this.skipLF = true;
                        break;
                    default:
                        continue;
                }
                this.lineNumber++;
            }
        }
        return n;
    }

    @Override // java.io.BufferedReader
    public String readLine() throws IOException {
        String l;
        synchronized (this.lock) {
            l = super.readLine(this.skipLF);
            this.skipLF = false;
            if (l != null) {
                this.lineNumber++;
            }
        }
        return l;
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public long skip(long n) throws IOException {
        long j;
        int nc;
        if (n < 0) {
            throw new IllegalArgumentException("skip() value is negative");
        }
        int nn = (int) Math.min(n, 8192L);
        synchronized (this.lock) {
            if (this.skipBuffer == null || this.skipBuffer.length < nn) {
                this.skipBuffer = new char[nn];
            }
            long r = n;
            while (r > 0 && (nc = read(this.skipBuffer, 0, (int) Math.min(r, nn))) != -1) {
                r -= nc;
            }
            j = n - r;
        }
        return j;
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void mark(int readAheadLimit) throws IOException {
        synchronized (this.lock) {
            if (this.skipLF) {
                readAheadLimit++;
            }
            super.mark(readAheadLimit);
            this.markedLineNumber = this.lineNumber;
            this.markedSkipLF = this.skipLF;
        }
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void reset() throws IOException {
        synchronized (this.lock) {
            super.reset();
            this.lineNumber = this.markedLineNumber;
            this.skipLF = this.markedSkipLF;
        }
    }
}
