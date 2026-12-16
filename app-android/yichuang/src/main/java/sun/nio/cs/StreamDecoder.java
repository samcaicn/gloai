package sun.nio.cs;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.IllegalCharsetNameException;
import sun.nio.ch.ChannelInputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class StreamDecoder extends Reader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_BYTE_BUFFER_SIZE = 8192;
    private static final int MIN_BYTE_BUFFER_SIZE = 32;
    private static volatile boolean channelsAvailable = true;
    private ByteBuffer bb;
    private ReadableByteChannel ch;
    private Charset cs;
    private CharsetDecoder decoder;
    private boolean haveLeftoverChar;
    private InputStream in;
    private volatile boolean isOpen;
    private char leftoverChar;
    private boolean needsFlush;

    private void ensureOpen() throws IOException {
        if (!this.isOpen) {
            throw new IOException("Stream closed");
        }
    }

    public static StreamDecoder forInputStreamReader(InputStream in, Object lock, String charsetName) throws UnsupportedEncodingException {
        String csn = charsetName;
        if (csn == null) {
            csn = Charset.defaultCharset().name();
        }
        try {
            if (Charset.isSupported(csn)) {
                return new StreamDecoder(in, lock, Charset.forName(csn));
            }
        } catch (IllegalCharsetNameException e) {
        }
        throw new UnsupportedEncodingException(csn);
    }

    public static StreamDecoder forInputStreamReader(InputStream in, Object lock, Charset cs) {
        return new StreamDecoder(in, lock, cs);
    }

    public static StreamDecoder forInputStreamReader(InputStream in, Object lock, CharsetDecoder dec) {
        return new StreamDecoder(in, lock, dec);
    }

    public static StreamDecoder forDecoder(ReadableByteChannel ch, CharsetDecoder dec, int minBufferCap) {
        return new StreamDecoder(ch, dec, minBufferCap);
    }

    public String getEncoding() {
        if (isOpen()) {
            return encodingName();
        }
        return null;
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        return read0();
    }

    private int read0() throws IOException {
        synchronized (this.lock) {
            if (this.haveLeftoverChar) {
                this.haveLeftoverChar = $assertionsDisabled;
                return this.leftoverChar;
            }
            char[] cb = new char[2];
            int n = read(cb, 0, 2);
            switch (n) {
                case -1:
                    return -1;
                case 0:
                default:
                    return -1;
                case 1:
                    break;
                case 2:
                    this.leftoverChar = cb[1];
                    this.haveLeftoverChar = true;
                    break;
            }
            return cb[0];
        }
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int offset, int length) throws IOException {
        int off = offset;
        int len = length;
        synchronized (this.lock) {
            ensureOpen();
            if (off < 0 || off > cbuf.length || len < 0 || off + len > cbuf.length || off + len < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (len == 0) {
                return 0;
            }
            int n = 0;
            if (this.haveLeftoverChar) {
                cbuf[off] = this.leftoverChar;
                off++;
                len--;
                this.haveLeftoverChar = $assertionsDisabled;
                n = 1;
                if (len == 0 || !implReady()) {
                    return 1;
                }
            }
            if (len == 1) {
                int c = read0();
                int i = -1;
                if (c == -1) {
                    if (n != 0) {
                        i = n;
                    }
                    return i;
                }
                cbuf[off] = (char) c;
                return n + 1;
            }
            return implRead(cbuf, off, off + len) + n;
        }
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        boolean z;
        synchronized (this.lock) {
            ensureOpen();
            z = (this.haveLeftoverChar || implReady()) ? true : $assertionsDisabled;
        }
        return z;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.lock) {
            if (this.isOpen) {
                implClose();
                this.isOpen = $assertionsDisabled;
            }
        }
    }

    private boolean isOpen() {
        return this.isOpen;
    }

    private static FileChannel getChannel(FileInputStream in) {
        if (!channelsAvailable) {
            return null;
        }
        try {
            return in.getChannel();
        } catch (UnsatisfiedLinkError e) {
            channelsAvailable = $assertionsDisabled;
            return null;
        }
    }

    StreamDecoder(InputStream in, Object lock, Charset cs) {
        this(in, lock, cs.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE));
    }

    StreamDecoder(InputStream in, Object lock, CharsetDecoder dec) {
        super(lock);
        this.isOpen = true;
        this.haveLeftoverChar = $assertionsDisabled;
        this.needsFlush = $assertionsDisabled;
        this.cs = dec.charset();
        this.decoder = dec;
        if (this.ch == null) {
            this.in = in;
            this.ch = null;
            this.bb = ByteBuffer.allocate(8192);
        }
        this.bb.flip();
    }

    StreamDecoder(ReadableByteChannel ch, CharsetDecoder dec, int mbc) {
        int i;
        this.isOpen = true;
        this.haveLeftoverChar = $assertionsDisabled;
        this.needsFlush = $assertionsDisabled;
        this.in = null;
        this.ch = ch;
        this.decoder = dec;
        this.cs = dec.charset();
        if (mbc < 0) {
            i = 8192;
        } else {
            i = 32;
            if (mbc >= 32) {
                i = mbc;
            }
        }
        this.bb = ByteBuffer.allocate(i);
        this.bb.flip();
    }

    private int readBytes() throws IOException {
        this.bb.compact();
        try {
            if (this.ch != null) {
                int n = ChannelInputStream.read(this.ch, this.bb, true);
                if (n < 0) {
                    return n;
                }
            } else {
                int lim = this.bb.limit();
                int pos = this.bb.position();
                int rem = pos <= lim ? lim - pos : 0;
                int n2 = this.in.read(this.bb.array(), this.bb.arrayOffset() + pos, rem);
                if (n2 < 0) {
                    return n2;
                }
                if (n2 == 0) {
                    throw new IOException("Underlying input stream returned zero bytes");
                }
                this.bb.position(pos + n2);
            }
            this.bb.flip();
            int rem2 = this.bb.remaining();
            return rem2;
        } finally {
            this.bb.flip();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        r3 = r5.decoder.flush(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r3.isOverflow() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        r5.needsFlush = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        return r0.position();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        r5.decoder.reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r3.isUnderflow() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        r3.throwException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int implRead(char[] r6, int r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r8 - r7
            java.nio.CharBuffer r0 = java.nio.CharBuffer.wrap(r6, r7, r0)
            int r1 = r0.position()
            if (r1 == 0) goto L11
            java.nio.CharBuffer r0 = r0.slice()
        L11:
            boolean r1 = r5.needsFlush
            r2 = -1
            if (r1 == 0) goto L3c
            java.nio.charset.CharsetDecoder r1 = r5.decoder
            java.nio.charset.CoderResult r1 = r1.flush(r0)
            boolean r3 = r1.isOverflow()
            if (r3 == 0) goto L27
            int r2 = r0.position()
            return r2
        L27:
            boolean r3 = r1.isUnderflow()
            if (r3 == 0) goto L39
            int r3 = r0.position()
            if (r3 != 0) goto L34
            return r2
        L34:
            int r2 = r0.position()
            return r2
        L39:
            r1.throwException()
        L3c:
            r1 = 0
        L3d:
            java.nio.charset.CharsetDecoder r3 = r5.decoder
            java.nio.ByteBuffer r4 = r5.bb
            java.nio.charset.CoderResult r3 = r3.decode(r4, r0, r1)
            boolean r4 = r3.isUnderflow()
            if (r4 == 0) goto L6a
            if (r1 == 0) goto L4e
            goto L71
        L4e:
            boolean r4 = r0.hasRemaining()
            if (r4 != 0) goto L55
            goto L71
        L55:
            int r4 = r0.position()
            if (r4 <= 0) goto L62
            boolean r4 = r5.inReady()
            if (r4 != 0) goto L62
            goto L71
        L62:
            int r4 = r5.readBytes()
            if (r4 >= 0) goto L3d
            r1 = 1
            goto L3d
        L6a:
            boolean r4 = r3.isOverflow()
            if (r4 == 0) goto La4
        L71:
            if (r1 == 0) goto L95
            java.nio.charset.CharsetDecoder r3 = r5.decoder
            java.nio.charset.CoderResult r3 = r3.flush(r0)
            boolean r4 = r3.isOverflow()
            if (r4 == 0) goto L87
            r2 = 1
            r5.needsFlush = r2
            int r2 = r0.position()
            return r2
        L87:
            java.nio.charset.CharsetDecoder r4 = r5.decoder
            r4.reset()
            boolean r4 = r3.isUnderflow()
            if (r4 != 0) goto L95
            r3.throwException()
        L95:
            int r3 = r0.position()
            if (r3 != 0) goto L9f
            if (r1 == 0) goto L9e
            return r2
        L9e:
        L9f:
            int r2 = r0.position()
            return r2
        La4:
            r3.throwException()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.nio.cs.StreamDecoder.implRead(char[], int, int):int");
    }

    String encodingName() {
        if (this.cs instanceof HistoricallyNamedCharset) {
            return ((HistoricallyNamedCharset) this.cs).historicalName();
        }
        return this.cs.name();
    }

    private boolean inReady() {
        try {
            if (this.in == null || this.in.available() <= 0) {
                if (!(this.ch instanceof FileChannel)) {
                    return $assertionsDisabled;
                }
            }
            return true;
        } catch (IOException e) {
            return $assertionsDisabled;
        }
    }

    boolean implReady() {
        if (this.bb.hasRemaining() || inReady()) {
            return true;
        }
        return $assertionsDisabled;
    }

    void implClose() throws IOException {
        if (this.ch != null) {
            this.ch.close();
        } else {
            this.in.close();
        }
    }
}
