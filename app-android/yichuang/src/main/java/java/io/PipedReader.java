package java.io;

import libcore.io.IoUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PipedReader extends Reader {
    private static final int DEFAULT_PIPE_SIZE = 1024;
    char[] buffer;
    boolean closedByReader;
    boolean closedByWriter;
    boolean connected;
    int in;
    int out;
    Thread readSide;
    Thread writeSide;

    public PipedReader(PipedWriter src) throws IOException {
        this(src, 1024);
    }

    public PipedReader(PipedWriter src, int pipeSize) throws IOException {
        this.closedByWriter = false;
        this.closedByReader = false;
        this.connected = false;
        this.in = -1;
        this.out = 0;
        initPipe(pipeSize);
        connect(src);
    }

    public PipedReader() {
        this.closedByWriter = false;
        this.closedByReader = false;
        this.connected = false;
        this.in = -1;
        this.out = 0;
        initPipe(1024);
    }

    public PipedReader(int pipeSize) {
        this.closedByWriter = false;
        this.closedByReader = false;
        this.connected = false;
        this.in = -1;
        this.out = 0;
        initPipe(pipeSize);
    }

    private void initPipe(int pipeSize) {
        if (pipeSize <= 0) {
            throw new IllegalArgumentException("Pipe size <= 0");
        }
        this.buffer = new char[pipeSize];
    }

    public void connect(PipedWriter src) throws IOException {
        src.connect(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void receive(int c) throws IOException {
        if (!this.connected) {
            throw new IOException("Pipe not connected");
        }
        if (this.closedByWriter || this.closedByReader) {
            throw new IOException("Pipe closed");
        }
        if (this.readSide != null && !this.readSide.isAlive()) {
            throw new IOException("Read end dead");
        }
        this.writeSide = Thread.currentThread();
        while (this.in == this.out) {
            if (this.readSide != null && !this.readSide.isAlive()) {
                throw new IOException("Pipe broken");
            }
            notifyAll();
            try {
                wait(1000L);
            } catch (InterruptedException e) {
                IoUtils.throwInterruptedIoException();
            }
        }
        if (this.in < 0) {
            this.in = 0;
            this.out = 0;
        }
        char[] cArr = this.buffer;
        int i = this.in;
        this.in = i + 1;
        cArr[i] = (char) c;
        if (this.in >= this.buffer.length) {
            this.in = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void receive(char[] c, int off, int len) throws IOException {
        while (true) {
            len--;
            if (len >= 0) {
                int off2 = off + 1;
                receive(c[off]);
                off = off2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void receivedLast() {
        this.closedByWriter = true;
        notifyAll();
    }

    @Override // java.io.Reader
    public synchronized int read() throws IOException {
        if (!this.connected) {
            throw new IOException("Pipe not connected");
        }
        if (this.closedByReader) {
            throw new IOException("Pipe closed");
        }
        if (this.writeSide != null && !this.writeSide.isAlive() && !this.closedByWriter && this.in < 0) {
            throw new IOException("Write end dead");
        }
        this.readSide = Thread.currentThread();
        int trials = 2;
        while (this.in < 0) {
            if (this.closedByWriter) {
                return -1;
            }
            if (this.writeSide != null && !this.writeSide.isAlive() && trials - 1 < 0) {
                throw new IOException("Pipe broken");
            }
            notifyAll();
            try {
                wait(1000L);
            } catch (InterruptedException e) {
                IoUtils.throwInterruptedIoException();
            }
        }
        char[] cArr = this.buffer;
        int i = this.out;
        this.out = i + 1;
        char c = cArr[i];
        if (this.out >= this.buffer.length) {
            this.out = 0;
        }
        if (this.in == this.out) {
            this.in = -1;
        }
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0029, code lost:
    
        if (r10 > r9.length) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        if (r11 < 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0030, code lost:
    
        if ((r10 + r11) > r9.length) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
    
        if ((r10 + r11) < 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0037, code lost:
    
        if (r11 != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003a, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003b, code lost:
    
        r1 = read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r1 >= 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0043, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0045, code lost:
    
        r9[r10] = (char) r1;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004a, code lost:
    
        if (r8.in < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x004c, code lost:
    
        r11 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004e, code lost:
    
        if (r11 <= 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0050, code lost:
    
        r5 = r8.buffer;
        r6 = r8.out;
        r8.out = r6 + 1;
        r9[r10 + r3] = r5[r6];
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0065, code lost:
    
        if (r8.out < r8.buffer.length) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0067, code lost:
    
        r8.out = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006d, code lost:
    
        if (r8.in != r8.out) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006f, code lost:
    
        r8.in = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0073, code lost:
    
        return r3;
     */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int read(char[] r9, int r10, int r11) throws java.io.IOException {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.connected     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L82
            boolean r0 = r8.closedByReader     // Catch: java.lang.Throwable -> L8a
            if (r0 != 0) goto L7a
            java.lang.Thread r0 = r8.writeSide     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L26
            java.lang.Thread r0 = r8.writeSide     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r0.isAlive()     // Catch: java.lang.Throwable -> L8a
            if (r0 != 0) goto L26
            boolean r0 = r8.closedByWriter     // Catch: java.lang.Throwable -> L8a
            if (r0 != 0) goto L26
            int r0 = r8.in     // Catch: java.lang.Throwable -> L8a
            if (r0 < 0) goto L1e
            goto L26
        L1e:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "Write end dead"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8a
            throw r0     // Catch: java.lang.Throwable -> L8a
        L26:
            if (r10 < 0) goto L74
            int r0 = r9.length     // Catch: java.lang.Throwable -> L8a
            if (r10 > r0) goto L74
            if (r11 < 0) goto L74
            int r0 = r10 + r11
            int r1 = r9.length     // Catch: java.lang.Throwable -> L8a
            if (r0 > r1) goto L74
            int r0 = r10 + r11
            if (r0 < 0) goto L74
            r0 = 0
            if (r11 != 0) goto L3b
            monitor-exit(r8)
            return r0
        L3b:
            int r1 = r8.read()     // Catch: java.lang.Throwable -> L8a
            r2 = -1
            if (r1 >= 0) goto L44
            monitor-exit(r8)
            return r2
        L44:
            char r3 = (char) r1
            r9[r10] = r3     // Catch: java.lang.Throwable -> L8a
            r3 = 1
        L48:
            int r4 = r8.in     // Catch: java.lang.Throwable -> L8a
            if (r4 < 0) goto L72
            int r11 = r11 + (-1)
            if (r11 <= 0) goto L72
            int r4 = r10 + r3
            char[] r5 = r8.buffer     // Catch: java.lang.Throwable -> L8a
            int r6 = r8.out     // Catch: java.lang.Throwable -> L8a
            int r7 = r6 + 1
            r8.out = r7     // Catch: java.lang.Throwable -> L8a
            char r5 = r5[r6]     // Catch: java.lang.Throwable -> L8a
            r9[r4] = r5     // Catch: java.lang.Throwable -> L8a
            int r3 = r3 + 1
            int r4 = r8.out     // Catch: java.lang.Throwable -> L8a
            char[] r5 = r8.buffer     // Catch: java.lang.Throwable -> L8a
            int r5 = r5.length     // Catch: java.lang.Throwable -> L8a
            if (r4 < r5) goto L69
            r8.out = r0     // Catch: java.lang.Throwable -> L8a
        L69:
            int r4 = r8.in     // Catch: java.lang.Throwable -> L8a
            int r5 = r8.out     // Catch: java.lang.Throwable -> L8a
            if (r4 != r5) goto L48
            r8.in = r2     // Catch: java.lang.Throwable -> L8a
            goto L48
        L72:
            monitor-exit(r8)
            return r3
        L74:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L8a
            r0.<init>()     // Catch: java.lang.Throwable -> L8a
            throw r0     // Catch: java.lang.Throwable -> L8a
        L7a:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "Pipe closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8a
            throw r0     // Catch: java.lang.Throwable -> L8a
        L82:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = "Pipe not connected"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8a
            throw r0     // Catch: java.lang.Throwable -> L8a
        L8a:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: java.io.PipedReader.read(char[], int, int):int");
    }

    @Override // java.io.Reader
    public synchronized boolean ready() throws IOException {
        if (!this.connected) {
            throw new IOException("Pipe not connected");
        }
        if (this.closedByReader) {
            throw new IOException("Pipe closed");
        }
        if (this.writeSide != null && !this.writeSide.isAlive() && !this.closedByWriter && this.in < 0) {
            throw new IOException("Write end dead");
        }
        return this.in >= 0;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in = -1;
        this.closedByReader = true;
    }
}
