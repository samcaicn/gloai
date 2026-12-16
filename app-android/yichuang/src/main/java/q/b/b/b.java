package q.b.b;

import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.annotation.WillClose;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import q.b.d.g;
import q.b.d.m;
import q.b.d.r;

/* compiled from: DataUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static final Pattern a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
    public static final Charset b;
    public static final String c;
    public static final char[] d;

    /* compiled from: DataUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final String a;
        public final boolean b;

        public a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    static {
        Charset forName = Charset.forName("UTF-8");
        b = forName;
        c = forName.name();
        d = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    public static void a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[32768];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    @Nullable
    public static a b(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        if ((bArr[0] == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (bArr[0] == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return new a("UTF-32", false);
        }
        if ((bArr[0] == -2 && bArr[1] == -1) || (bArr[0] == -1 && bArr[1] == -2)) {
            return new a("UTF-16", false);
        }
        if (bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return new a("UTF-8", true);
        }
        return null;
    }

    public static ByteBuffer c() {
        return ByteBuffer.allocate(0);
    }

    @Nullable
    public static String d(@Nullable String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            return h(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    public static String e() {
        StringBuilder b2 = q.b.c.c.b();
        Random random = new Random();
        for (int i2 = 0; i2 < 32; i2++) {
            char[] cArr = d;
            b2.append(cArr[random.nextInt(cArr.length)]);
        }
        return q.b.c.c.n(b2);
    }

    public static Document f(@Nullable @WillClose InputStream inputStream, @Nullable String str, String str2, q.b.e.e eVar) {
        Document i2;
        r rVar;
        if (inputStream == null) {
            return new Document(str2);
        }
        q.b.c.a K = q.b.c.a.K(inputStream, 32768, 0);
        try {
            K.mark(32768);
            ByteBuffer g2 = g(K, 5119);
            boolean z = K.read() == -1;
            K.reset();
            a b2 = b(g2);
            if (b2 != null) {
                str = b2.a;
            }
            Document document = null;
            if (str == null) {
                try {
                    CharBuffer decode = b.decode(g2);
                    if (decode.hasArray()) {
                        i2 = eVar.h(new CharArrayReader(decode.array(), decode.arrayOffset(), decode.limit()), str2);
                    } else {
                        i2 = eVar.i(decode.toString(), str2);
                    }
                    Iterator it = i2.r1("meta[http-equiv=content-type], meta[charset]").iterator();
                    String str3 = null;
                    while (it.hasNext()) {
                        Element element = (Element) it.next();
                        if (element.z("http-equiv")) {
                            str3 = d(element.h("content"));
                        }
                        if (str3 == null && element.z("charset")) {
                            str3 = element.h("charset");
                        }
                        if (str3 != null) {
                            break;
                        }
                    }
                    if (str3 == null && i2.o() > 0) {
                        m n2 = i2.n(0);
                        if (n2 instanceof r) {
                            rVar = (r) n2;
                        } else {
                            if (n2 instanceof g) {
                                g gVar = (g) n2;
                                if (gVar.s0()) {
                                    rVar = gVar.p0();
                                }
                            }
                            rVar = null;
                        }
                        if (rVar != null && rVar.r0().equalsIgnoreCase("xml")) {
                            str3 = rVar.h("encoding");
                        }
                    }
                    String h2 = h(str3);
                    if (h2 != null && !h2.equalsIgnoreCase(c)) {
                        str = h2.trim().replaceAll("[\"']", "");
                    } else if (z) {
                        document = i2;
                    }
                } catch (UncheckedIOException e) {
                    throw e.ioException();
                }
            } else {
                e.i(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
            }
            if (document == null) {
                if (str == null) {
                    str = c;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(K, Charset.forName(str)), 32768);
                if (b2 != null) {
                    try {
                        if (b2.b) {
                            e.d(bufferedReader.skip(1L) == 1);
                        }
                    } finally {
                        bufferedReader.close();
                    }
                }
                try {
                    document = eVar.h(bufferedReader, str2);
                    Charset forName = str.equals(c) ? b : Charset.forName(str);
                    document.Q1().d(forName);
                    if (!forName.canEncode()) {
                        document.K1(b);
                    }
                } catch (UncheckedIOException e2) {
                    throw e2.ioException();
                }
            }
            return document;
        } finally {
            K.close();
        }
    }

    public static ByteBuffer g(InputStream inputStream, int i2) {
        e.e(i2 >= 0, "maxSize must be 0 (unlimited) or larger");
        return q.b.c.a.K(inputStream, 32768, i2).c(i2);
    }

    @Nullable
    public static String h(@Nullable String str) {
        if (str != null && str.length() != 0) {
            String replaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(replaceAll)) {
                    return replaceAll;
                }
                String upperCase = replaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}
