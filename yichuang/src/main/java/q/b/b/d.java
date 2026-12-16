package q.b.b;

import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import org.jsoup.Connection;

/* compiled from: UrlBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d {
    public URL a;

    @Nullable
    public StringBuilder b;

    public d(URL url) {
        this.a = url;
        if (url.getQuery() != null) {
            StringBuilder b = q.b.c.c.b();
            b.append(this.a.getQuery());
            this.b = b;
        }
    }

    public static void b(String str, boolean z, StringBuilder sb) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt == 32) {
                sb.append(z ? '+' : "%20");
            } else if (codePointAt > 127) {
                sb.append(URLEncoder.encode(new String(Character.toChars(codePointAt)), b.b.name()));
            } else {
                sb.append((char) codePointAt);
            }
        }
    }

    public static String d(String str) {
        try {
            return URLDecoder.decode(str, b.b.name());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(Connection.b bVar) {
        StringBuilder sb = this.b;
        if (sb == null) {
            this.b = q.b.c.c.b();
        } else {
            sb.append('&');
        }
        StringBuilder sb2 = this.b;
        String key = bVar.key();
        Charset charset = b.b;
        sb2.append(URLEncoder.encode(key, charset.name()));
        sb2.append('=');
        sb2.append(URLEncoder.encode(bVar.value(), charset.name()));
    }

    public URL c() {
        try {
            String aSCIIString = new URI(this.a.getProtocol(), this.a.getUserInfo(), IDN.toASCII(d(this.a.getHost())), this.a.getPort(), d(this.a.getPath()), null, null).toASCIIString();
            if (this.b != null || this.a.getRef() != null) {
                StringBuilder b = q.b.c.c.b();
                b.append(aSCIIString);
                if (this.b != null) {
                    b.append('?');
                    b(q.b.c.c.n(this.b), true, b);
                }
                if (this.a.getRef() != null) {
                    b.append('#');
                    b(this.a.getRef(), false, b);
                }
                aSCIIString = q.b.c.c.n(b);
            }
            URL url = new URL(aSCIIString);
            this.a = url;
            return url;
        } catch (UnsupportedEncodingException | MalformedURLException | URISyntaxException unused) {
            return this.a;
        }
    }
}
