package java.util.jar;

import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import sun.security.util.SecurityProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Manifest implements Cloneable {
    private final Attributes attr;
    private final Map<String, Attributes> entries;
    private final JarVerifier jv;

    public Manifest() {
        this.attr = new Attributes();
        this.entries = new HashMap();
        this.jv = null;
    }

    public Manifest(InputStream is) throws IOException {
        this(null, is, null);
    }

    Manifest(InputStream is, String jarFilename) throws IOException {
        this(null, is, jarFilename);
    }

    Manifest(JarVerifier jv, InputStream is, String jarFilename) throws IOException {
        this.attr = new Attributes();
        this.entries = new HashMap();
        read(is, jarFilename);
        this.jv = jv;
    }

    public Manifest(Manifest man) {
        this.attr = new Attributes();
        this.entries = new HashMap();
        this.attr.putAll(man.getMainAttributes());
        this.entries.putAll(man.getEntries());
        this.jv = man.jv;
    }

    public Attributes getMainAttributes() {
        return this.attr;
    }

    public Map<String, Attributes> getEntries() {
        return this.entries;
    }

    public Attributes getAttributes(String name) {
        return getEntries().get(name);
    }

    Attributes getTrustedAttributes(String name) {
        Attributes result = getAttributes(name);
        if (result != null && this.jv != null && !this.jv.isTrustedManifestEntry(name)) {
            throw new SecurityException("Untrusted manifest entry: " + name);
        }
        return result;
    }

    public void clear() {
        this.attr.clear();
        this.entries.clear();
    }

    public void write(OutputStream out) throws IOException {
        DataOutputStream dos = new DataOutputStream(out);
        this.attr.writeMain(dos);
        StringBuilder buffer = this.entries.isEmpty() ? null : new StringBuilder(72);
        for (Map.Entry<String, Attributes> e : this.entries.entrySet()) {
            buffer.setLength(0);
            buffer.append("Name: ");
            buffer.append(e.getKey());
            println72(dos, buffer.toString());
            e.getValue().write(dos);
        }
        dos.flush();
    }

    @Deprecated(since = "13")
    static void make72Safe(StringBuffer line) {
        int index = 72;
        for (int length = line.length(); index < length; length += 3) {
            line.insert(index, "\r\n ");
            index += 74;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void println72(OutputStream out, String line) throws IOException {
        if (!line.isEmpty()) {
            byte[] lineBytes = line.getBytes(StandardCharsets.UTF_8);
            int length = lineBytes.length;
            out.write(lineBytes[0]);
            int pos = 1;
            while (length - pos > 71) {
                out.write(lineBytes, pos, 71);
                pos += 71;
                println(out);
                out.write(32);
            }
            out.write(lineBytes, pos, length - pos);
        }
        println(out);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void println(OutputStream out) throws IOException {
        out.write(13);
        out.write(10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getErrorPosition(String filename, int lineNumber) {
        if (filename == null || !SecurityProperties.INCLUDE_JAR_NAME_IN_EXCEPTIONS) {
            return "line " + lineNumber;
        }
        return "manifest of " + filename + ":" + lineNumber;
    }

    public void read(InputStream is) throws IOException {
        read(is, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void read(java.io.InputStream r19, java.lang.String r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.jar.Manifest.read(java.io.InputStream, java.lang.String):void");
    }

    private String parseName(byte[] lbuf, int len) {
        if (toLower(lbuf[0]) == 110 && toLower(lbuf[1]) == 97 && toLower(lbuf[2]) == 109 && toLower(lbuf[3]) == 101 && lbuf[4] == 58 && lbuf[5] == 32) {
            return new String(lbuf, 6, len - 6, StandardCharsets.UTF_8);
        }
        return null;
    }

    private int toLower(int c) {
        return (c < 65 || c > 90) ? c : (c - 65) + 97;
    }

    public boolean equals(Object o) {
        if (!(o instanceof Manifest)) {
            return false;
        }
        Manifest other = (Manifest) o;
        return this.attr.equals(other.getMainAttributes()) && this.entries.equals(other.getEntries());
    }

    public int hashCode() {
        return this.attr.hashCode() + this.entries.hashCode();
    }

    public Object clone() {
        return new Manifest(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class FastInputStream extends FilterInputStream {
        static final char CR_CHAR = '\r';
        static final char LF_CHAR = '\n';
        private byte[] buf;
        private int count;
        private int pos;

        FastInputStream(InputStream in) {
            this(in, 8192);
        }

        FastInputStream(InputStream in, int size) {
            super(in);
            this.count = 0;
            this.pos = 0;
            this.buf = new byte[size];
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.pos >= this.count) {
                fill();
                if (this.pos >= this.count) {
                    return -1;
                }
            }
            byte[] bArr = this.buf;
            int i = this.pos;
            this.pos = i + 1;
            return Byte.toUnsignedInt(bArr[i]);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws IOException {
            int avail = this.count - this.pos;
            if (avail <= 0) {
                if (len >= this.buf.length) {
                    return this.in.read(b, off, len);
                }
                fill();
                avail = this.count - this.pos;
                if (avail <= 0) {
                    return -1;
                }
            }
            if (len > avail) {
                len = avail;
            }
            System.arraycopy((Object) this.buf, this.pos, (Object) b, off, len);
            this.pos += len;
            return len;
        }

        public int readLine(byte[] b, int off, int len) throws IOException {
            byte[] tbuf = this.buf;
            int total = 0;
            int off2 = off;
            while (true) {
                if (total < len) {
                    int avail = this.count - this.pos;
                    if (avail <= 0) {
                        fill();
                        avail = this.count - this.pos;
                        if (avail <= 0) {
                            return -1;
                        }
                    }
                    int n = len - total;
                    if (n > avail) {
                        n = avail;
                    }
                    int tpos = this.pos;
                    int maxpos = tpos + n;
                    byte c = 0;
                    int loopc = n / 4;
                    int winner = 1;
                    int i = 0;
                    while (true) {
                        if (i >= loopc) {
                            break;
                        }
                        byte c0 = tbuf[tpos];
                        byte c1 = tbuf[tpos + 1];
                        byte c2 = tbuf[tpos + 2];
                        byte c3 = tbuf[tpos + 3];
                        int lfcr00 = (c0 - 10) * (c0 - 13);
                        int lfcr01 = (c1 - 10) * (c1 - 13);
                        int lfcr02 = (c2 - 10) * (c2 - 13);
                        int lfcr03 = (c3 - 10) * (c3 - 13);
                        int lfcr0001 = lfcr00 * lfcr01;
                        int lfcr0203 = lfcr02 * lfcr03;
                        winner = lfcr0001 * lfcr0203;
                        if (winner == 0) {
                            if (lfcr0001 == 0) {
                                if (lfcr00 == 0) {
                                    tpos++;
                                } else {
                                    tpos += 2;
                                }
                            } else if (lfcr02 == 0) {
                                tpos += 3;
                            } else {
                                tpos += 4;
                            }
                            c = tbuf[tpos - 1];
                        } else {
                            tpos += 4;
                            i++;
                        }
                    }
                    if (winner != 0) {
                        while (tpos < maxpos) {
                            int tpos2 = tpos + 1;
                            byte tpos3 = tbuf[tpos];
                            c = tpos3;
                            if (tpos3 == 10 || c == 13) {
                                tpos = tpos2;
                                break;
                            }
                            tpos = tpos2;
                        }
                    }
                    if (c == 13 && tpos < maxpos && tbuf[tpos] == 10) {
                        tpos++;
                    }
                    int n2 = tpos - this.pos;
                    System.arraycopy((Object) tbuf, this.pos, (Object) b, off2, n2);
                    off2 += n2;
                    total += n2;
                    this.pos = tpos;
                    byte c4 = tbuf[tpos - 1];
                    if (c4 == 10) {
                        break;
                    }
                    if (c4 == 13) {
                        if (this.count == this.pos) {
                            fill();
                            if (this.pos < this.count && tbuf[this.pos] == 10) {
                                if (total < len) {
                                    int i2 = off2 + 1;
                                    b[off2] = 10;
                                    total++;
                                } else {
                                    b[off2 - 1] = 10;
                                }
                                this.pos++;
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            return total;
        }

        public byte peek() throws IOException {
            if (this.pos == this.count) {
                fill();
            }
            if (this.pos == this.count) {
                return (byte) -1;
            }
            return this.buf[this.pos];
        }

        public int readLine(byte[] b) throws IOException {
            return readLine(b, 0, b.length);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long n) throws IOException {
            if (n <= 0) {
                return 0L;
            }
            long avail = this.count - this.pos;
            if (avail <= 0) {
                return this.in.skip(n);
            }
            if (n > avail) {
                n = avail;
            }
            this.pos = (int) (this.pos + n);
            return n;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() throws IOException {
            return (this.count - this.pos) + this.in.available();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.in != null) {
                this.in.close();
                this.in = null;
                this.buf = null;
            }
        }

        private void fill() throws IOException {
            this.pos = 0;
            this.count = 0;
            int n = this.in.read(this.buf, 0, this.buf.length);
            if (n > 0) {
                this.count = n;
            }
        }
    }
}
