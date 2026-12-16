package q.b.b;

import io.netty.handler.codec.http.HttpHeaders;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.jsoup.Connection;
import q.b.b.c;

/* compiled from: CookieUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public static final Map<String, List<String>> a = Collections.unmodifiableMap(new HashMap());

    public static void a(c.C0044c c0044c, HttpURLConnection httpURLConnection) {
        HashSet hashSet;
        HashSet hashSet2;
        LinkedHashSet<String> c = c(c0044c);
        HashSet hashSet3 = null;
        for (Map.Entry<String, List<String>> entry : c0044c.z().get(b(c0044c.a), a).entrySet()) {
            List<String> value = entry.getValue();
            if (value != null && value.size() != 0) {
                String key = entry.getKey();
                if (HttpHeaders.Names.COOKIE.equals(key)) {
                    hashSet = hashSet3;
                    hashSet2 = c;
                } else if ("Cookie2".equals(key)) {
                    hashSet2 = new HashSet();
                    hashSet = hashSet2;
                }
                hashSet2.addAll(value);
                hashSet3 = hashSet;
            }
        }
        if (c.size() > 0) {
            httpURLConnection.addRequestProperty(HttpHeaders.Names.COOKIE, q.b.c.c.j(c, "; "));
        }
        if (hashSet3 == null || hashSet3.size() <= 0) {
            return;
        }
        httpURLConnection.addRequestProperty("Cookie2", q.b.c.c.j(hashSet3, "; "));
    }

    public static URI b(URL url) {
        try {
            return url.toURI();
        } catch (URISyntaxException e) {
            MalformedURLException malformedURLException = new MalformedURLException(e.getMessage());
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    public static LinkedHashSet<String> c(Connection.c cVar) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        for (Map.Entry entry : cVar.e().entrySet()) {
            linkedHashSet.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        return linkedHashSet;
    }

    public static void d(c.C0044c c0044c, URL url, Map<String, List<String>> map) {
        c0044c.z().put(b(url), map);
    }
}
