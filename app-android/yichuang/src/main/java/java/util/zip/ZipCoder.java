package java.util.zip;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipCoder {
    static final UTF8ZipCoder UTF8 = new UTF8ZipCoder(StandardCharsets.UTF_8);
    private final Charset cs;
    protected CharsetDecoder dec;
    private CharsetEncoder enc;
    private byte[] slashBytes;

    public static ZipCoder get(Charset charset) {
        if (StandardCharsets.UTF_8.equals(charset)) {
            return UTF8;
        }
        return new ZipCoder(charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String toString(byte[] ba, int off, int length) {
        try {
            return decoder().decode(ByteBuffer.wrap(ba, off, length)).toString();
        } catch (CharacterCodingException x) {
            throw new IllegalArgumentException(x);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String toString(byte[] ba, int length) {
        return toString(ba, 0, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String toString(byte[] ba) {
        return toString(ba, 0, ba.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] getBytes(String s) {
        try {
            ByteBuffer bb = encoder().encode(CharBuffer.wrap(s));
            int pos = bb.position();
            int limit = bb.limit();
            if (bb.hasArray() && pos == 0 && limit == bb.capacity()) {
                return bb.array();
            }
            byte[] bytes = new byte[bb.limit() - bb.position()];
            bb.get(bytes);
            return bytes;
        } catch (CharacterCodingException x) {
            throw new IllegalArgumentException(x);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String toStringUTF8(byte[] ba, int len) {
        return UTF8.toString(ba, 0, len);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isUTF8() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int checkedHash(byte[] a, int off, int len) throws Exception {
        if (len == 0) {
            return 0;
        }
        int h = 0;
        CharBuffer cb = decoder().decode(ByteBuffer.wrap(a, off, len));
        int limit = cb.limit();
        char[] decoded = cb.array();
        for (int i = 0; i < limit; i++) {
            h = (h * 31) + decoded[i];
        }
        if (limit > 0 && decoded[limit - 1] != '/') {
            return (h * 31) + 47;
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int hash(String name) {
        int hsh = name.hashCode();
        int len = name.length();
        if (len > 0 && name.charAt(len - 1) != '/') {
            return (hsh * 31) + 47;
        }
        return hsh;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasTrailingSlash(byte[] a, int end) {
        byte[] slashBytes = slashBytes();
        return end >= slashBytes.length && Arrays.mismatch(a, end - slashBytes.length, end, slashBytes, 0, slashBytes.length) == -1;
    }

    private ZipCoder(Charset cs) {
        this.cs = cs;
    }

    protected CharsetDecoder decoder() {
        if (this.dec == null) {
            this.dec = this.cs.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        }
        return this.dec;
    }

    private CharsetEncoder encoder() {
        if (this.enc == null) {
            this.enc = this.cs.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        }
        return this.enc;
    }

    private byte[] slashBytes() {
        if (this.slashBytes == null) {
            byte[] slash = "/".getBytes(this.cs);
            byte[] doubleSlash = "//".getBytes(this.cs);
            this.slashBytes = Arrays.copyOfRange(doubleSlash, slash.length, doubleSlash.length);
        }
        byte[] slash2 = this.slashBytes;
        return slash2;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class UTF8ZipCoder extends ZipCoder {
        private UTF8ZipCoder(Charset utf8) {
            super(utf8);
        }

        @Override // java.util.zip.ZipCoder
        boolean isUTF8() {
            return true;
        }

        @Override // java.util.zip.ZipCoder
        String toString(byte[] ba, int off, int length) {
            return new String(ba, off, length, StandardCharsets.UTF_8);
        }

        @Override // java.util.zip.ZipCoder
        byte[] getBytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        @Override // java.util.zip.ZipCoder
        int checkedHash(byte[] a, int off, int len) throws Exception {
            if (len == 0) {
                return 0;
            }
            int end = off + len;
            int h = 0;
            while (off < end) {
                byte b = a[off];
                if (b >= 0) {
                    h = (h * 31) + b;
                    off++;
                } else {
                    return hash(new String(a, end - len, len, StandardCharsets.UTF_8));
                }
            }
            if (a[end - 1] != 47) {
                return (h * 31) + 47;
            }
            return h;
        }

        @Override // java.util.zip.ZipCoder
        boolean hasTrailingSlash(byte[] a, int end) {
            return end > 0 && a[end + (-1)] == 47;
        }
    }
}
