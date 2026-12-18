package q.b.b;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.Connection;
import org.jsoup.nodes.Document;
import q.b.e.g;

/* compiled from: HttpConnection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c implements Connection {
    public static final Charset c = Charset.forName("ISO-8859-1");
    public C0044c a;

    @Nullable
    public Connection.d b;

    /* compiled from: HttpConnection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class b<T extends Connection.a<T>> implements Connection.a<T> {
        public static final URL e;
        public URL a;
        public Connection.Method b;
        public Map<String, List<String>> c;
        public Map<String, String> d;

        static {
            try {
                e = new URL("http://undefined/");
            } catch (MalformedURLException e2) {
                throw new IllegalStateException(e2);
            }
        }

        public static String k(String str) {
            byte[] bytes = str.getBytes(c.c);
            return !q(bytes) ? str : new String(bytes, q.b.b.b.b);
        }

        public static boolean q(byte[] bArr) {
            int i2;
            int i3 = (bArr.length >= 3 && (bArr[0] & 255) == 239 && (bArr[1] & 255) == 187 && (bArr[2] & 255) == 191) ? 3 : 0;
            int length = bArr.length;
            while (i3 < length) {
                byte b = bArr[i3];
                if ((b & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0) {
                    if ((b & 224) == 192) {
                        i2 = i3 + 1;
                    } else if ((b & 240) == 224) {
                        i2 = i3 + 2;
                    } else {
                        if ((b & 248) != 240) {
                            return false;
                        }
                        i2 = i3 + 3;
                    }
                    if (i2 >= bArr.length) {
                        return false;
                    }
                    while (i3 < i2) {
                        i3++;
                        if ((bArr[i3] & 192) != 128) {
                            return false;
                        }
                    }
                }
                i3++;
            }
            return true;
        }

        public T b(String str, String str2) {
            e.j(str, "name");
            u(str);
            i(str, str2);
            return this;
        }

        public URL c() {
            URL url = this.a;
            if (url != e) {
                return url;
            }
            throw new IllegalArgumentException("URL not set. Make sure to call #url(...) before executing the request.");
        }

        public Map<String, String> e() {
            return this.d;
        }

        public String f(String str) {
            e.m(str, "name");
            List<String> l2 = l(str);
            if (l2.size() > 0) {
                return q.b.c.c.j(l2, ", ");
            }
            return null;
        }

        public T h(URL url) {
            e.m(url, RtspHeaders.Values.URL);
            this.a = new q.b.b.d(url).c();
            return this;
        }

        public T i(String str, String str2) {
            e.j(str, "name");
            if (str2 == null) {
                str2 = "";
            }
            List<String> p2 = p(str);
            if (p2.isEmpty()) {
                p2 = new ArrayList<>();
                this.c.put(str, p2);
            }
            p2.add(k(str2));
            return this;
        }

        public T j(String str, String str2) {
            e.j(str, "name");
            e.m(str2, "value");
            this.d.put(str, str2);
            return this;
        }

        public final List<String> l(String str) {
            e.k(str);
            for (Map.Entry<String, List<String>> entry : this.c.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return Collections.emptyList();
        }

        public boolean m(String str) {
            e.j(str, "name");
            return this.d.containsKey(str);
        }

        public boolean n(String str) {
            e.j(str, "name");
            return !l(str).isEmpty();
        }

        public boolean o(String str, String str2) {
            e.h(str);
            e.h(str2);
            Iterator<String> it = p(str).iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase(it.next())) {
                    return true;
                }
            }
            return false;
        }

        public List<String> p(String str) {
            e.j(str, "name");
            return l(str);
        }

        public T r(Connection.Method method) {
            e.m(method, "method");
            this.b = method;
            return this;
        }

        public Connection.Method s() {
            return this.b;
        }

        public Map<String, List<String>> t() {
            return this.c;
        }

        public T u(String str) {
            e.j(str, "name");
            Map.Entry<String, List<String>> v = v(str);
            if (v != null) {
                this.c.remove(v.getKey());
            }
            return this;
        }

        @Nullable
        public final Map.Entry<String, List<String>> v(String str) {
            String a = q.b.c.b.a(str);
            for (Map.Entry<String, List<String>> entry : this.c.entrySet()) {
                if (q.b.c.b.a(entry.getKey()).equals(a)) {
                    return entry;
                }
            }
            return null;
        }

        public b() {
            this.a = e;
            this.b = Connection.Method.GET;
            this.c = new LinkedHashMap();
            this.d = new LinkedHashMap();
        }
    }

    /* compiled from: HttpConnection.java */
    /* renamed from: q.b.b.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class C0044c extends b<Connection.c> implements Connection.c {

        /* renamed from: f, reason: collision with root package name */
        @Nullable
        public Proxy f512f;

        /* renamed from: g, reason: collision with root package name */
        public int f513g;

        /* renamed from: h, reason: collision with root package name */
        public int f514h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f515i;

        /* renamed from: j, reason: collision with root package name */
        public final Collection<Connection.b> f516j;

        /* renamed from: k, reason: collision with root package name */
        @Nullable
        public String f517k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f518l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f519m;

        /* renamed from: n, reason: collision with root package name */
        public q.b.e.e f520n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f521o;

        /* renamed from: p, reason: collision with root package name */
        public String f522p;

        /* renamed from: q, reason: collision with root package name */
        @Nullable
        public SSLSocketFactory f523q;

        /* renamed from: r, reason: collision with root package name */
        public CookieManager f524r;

        /* renamed from: s, reason: collision with root package name */
        public volatile boolean f525s;

        static {
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        }

        public C0044c() {
            super();
            this.f517k = null;
            this.f518l = false;
            this.f519m = false;
            this.f521o = false;
            this.f522p = q.b.b.b.c;
            this.f525s = false;
            this.f513g = 30000;
            this.f514h = 2097152;
            this.f515i = true;
            this.f516j = new ArrayList();
            this.b = Connection.Method.GET;
            i("Accept-Encoding", "gzip");
            i("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36");
            this.f520n = q.b.e.e.c();
            this.f524r = new CookieManager();
        }

        public boolean A() {
            return this.f515i;
        }

        public boolean B() {
            return this.f519m;
        }

        public boolean C() {
            return this.f518l;
        }

        public int D() {
            return this.f514h;
        }

        public C0044c E(q.b.e.e eVar) {
            this.f520n = eVar;
            this.f521o = true;
            return this;
        }

        public q.b.e.e F() {
            return this.f520n;
        }

        public Proxy G() {
            return this.f512f;
        }

        public Connection.c H(@Nullable String str) {
            this.f517k = str;
            return this;
        }

        public SSLSocketFactory I() {
            return this.f523q;
        }

        public int J() {
            return this.f513g;
        }

        public String a() {
            return this.f522p;
        }

        public Collection<Connection.b> d() {
            return this.f516j;
        }

        public String g() {
            return this.f517k;
        }

        public CookieManager z() {
            return this.f524r;
        }
    }

    /* compiled from: HttpConnection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class d extends b<Connection.d> implements Connection.d {

        /* renamed from: o, reason: collision with root package name */
        public static final Pattern f526o = Pattern.compile("(application|text)/\\w*\\+?xml.*");

        /* renamed from: f, reason: collision with root package name */
        @Nullable
        public ByteBuffer f527f;

        /* renamed from: g, reason: collision with root package name */
        @Nullable
        public InputStream f528g;

        /* renamed from: h, reason: collision with root package name */
        @Nullable
        public HttpURLConnection f529h;

        /* renamed from: i, reason: collision with root package name */
        @Nullable
        public String f530i;

        /* renamed from: j, reason: collision with root package name */
        @Nullable
        public final String f531j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f532k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f533l;

        /* renamed from: m, reason: collision with root package name */
        public int f534m;

        /* renamed from: n, reason: collision with root package name */
        public final C0044c f535n;

        public d(HttpURLConnection httpURLConnection, C0044c c0044c, @Nullable d dVar) {
            super();
            this.f532k = false;
            this.f533l = false;
            this.f534m = 0;
            this.f529h = httpURLConnection;
            this.f535n = c0044c;
            this.b = Connection.Method.valueOf(httpURLConnection.getRequestMethod());
            this.a = httpURLConnection.getURL();
            httpURLConnection.getResponseCode();
            httpURLConnection.getResponseMessage();
            this.f531j = httpURLConnection.getContentType();
            LinkedHashMap<String, List<String>> y = y(httpURLConnection);
            B(y);
            q.b.b.a_.d(c0044c, this.a, y);
            if (dVar != null) {
                for (Map.Entry<String, String> entry : dVar.e().entrySet()) {
                    if (!m(entry.getKey())) {
                        j(entry.getKey(), entry.getValue());
                    }
                }
                dVar.C();
                int i2 = dVar.f534m + 1;
                this.f534m = i2;
                if (i2 >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", dVar.c()));
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:12|(1:14)(1:110)|(1:16)|17|(9:(1:(9:109|23|24|25|(4:27|28|29|30)|39|40|41|(2:56|(2:97|98)(6:60|(2:69|70)|77|(1:94)(5:81|(1:83)(1:93)|84|(1:86)(2:90|(1:92))|87)|88|89))(7:45|(1:47)|48|(1:52)|53|54|55)))(1:21)|40|41|(1:43)|56|(1:58)|95|97|98)|22|23|24|25|(0)|39) */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x01f4, code lost:
        
            r9 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0156, code lost:
        
            if (q.b.b.c.d.f526o.matcher(r9).matches() == false) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x015c, code lost:
        
            if (r8.f521o != false) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x015e, code lost:
        
            r8.E(q.b.e.e.l());
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0092 A[Catch: all -> 0x01f2, IOException -> 0x01f4, TRY_LEAVE, TryCatch #0 {all -> 0x01f2, blocks: (B:25:0x0089, B:27:0x0092, B:30:0x0099, B:37:0x00a4, B:38:0x00a7, B:39:0x00a8, B:41:0x00b1, B:43:0x00b9, B:47:0x00c3, B:48:0x00d7, B:50:0x00e8, B:52:0x00f1, B:53:0x00f5, B:60:0x0119, B:62:0x011f, B:64:0x0125, B:66:0x012d, B:69:0x013a, B:70:0x0149, B:72:0x014c, B:74:0x0158, B:76:0x015e, B:77:0x0165, B:79:0x0173, B:81:0x017b, B:83:0x0181, B:84:0x018a, B:86:0x0199, B:87:0x01bb, B:90:0x01a3, B:92:0x01ad, B:93:0x0186, B:94:0x01d3, B:95:0x0113, B:97:0x01df, B:98:0x01ee, B:102:0x01f7, B:103:0x01fa), top: B:24:0x0089 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static q.b.b.c.d A(q.b.b.c.C0044c r8, @javax.annotation.Nullable q.b.b.c.d r9) {
            /*
                Method dump skipped, instructions count: 514
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: q.b.b.c.d.A(q.b.b.c$c, q.b.b.c$d):q.b.b.c$d");
        }

        public static void D(Connection.c cVar) {
            q.b.b.d dVar = new q.b.b.d(cVar.c());
            for (Connection.b bVar : cVar.d()) {
                e.c(bVar.b(), "InputStream data not supported in URL query string.");
                dVar.a(bVar);
            }
            cVar.h(dVar.c());
            cVar.d().clear();
        }

        @Nullable
        public static String E(Connection.c cVar) {
            String f2 = cVar.f("Content-Type");
            if (f2 == null) {
                if (c.h(cVar)) {
                    String e = q.b.b.b.e();
                    cVar.b("Content-Type", "multipart/form-data; boundary=" + e);
                    return e;
                }
                cVar.b("Content-Type", "application/x-www-form-urlencoded; charset=" + cVar.a());
            } else if (f2.contains(HttpHeaders.Values.MULTIPART_FORM_DATA) && !f2.contains(HttpHeaders.Values.BOUNDARY)) {
                String e2 = q.b.b.b.e();
                cVar.b("Content-Type", "multipart/form-data; boundary=" + e2);
                return e2;
            }
            return null;
        }

        public static void F(Connection.c cVar, OutputStream outputStream, @Nullable String str) {
            Collection<Connection.b> d = cVar.d();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, Charset.forName(cVar.a())));
            if (str != null) {
                for (Connection.b bVar : d) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(c.f(bVar.key()));
                    bufferedWriter.write("\"");
                    InputStream f2 = bVar.f();
                    if (f2 != null) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(c.f(bVar.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        String a = bVar.a();
                        if (a == null) {
                            a = HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE;
                        }
                        bufferedWriter.write(a);
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        q.b.b.b.a(f2, outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(bVar.value());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else {
                String g2 = cVar.g();
                if (g2 != null) {
                    bufferedWriter.write(g2);
                } else {
                    boolean z = true;
                    for (Connection.b bVar2 : d) {
                        if (z) {
                            z = false;
                        } else {
                            bufferedWriter.append('&');
                        }
                        bufferedWriter.write(URLEncoder.encode(bVar2.key(), cVar.a()));
                        bufferedWriter.write(61);
                        bufferedWriter.write(URLEncoder.encode(bVar2.value(), cVar.a()));
                    }
                }
            }
            bufferedWriter.close();
        }

        public static HttpURLConnection x(C0044c c0044c) {
            URLConnection openConnection;
            Proxy G = c0044c.G();
            if (G == null) {
                openConnection = c0044c.c().openConnection();
            } else {
                openConnection = c0044c.c().openConnection(G);
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod(c0044c.s().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(c0044c.J());
            httpURLConnection.setReadTimeout(c0044c.J() / 2);
            if (c0044c.I() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(c0044c.I());
            }
            if (c0044c.s().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            q.b.b.a_.a(c0044c, httpURLConnection);
            for (Map.Entry<String, List<String>> entry : c0044c.t().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                }
            }
            return httpURLConnection;
        }

        public static LinkedHashMap<String, List<String>> y(HttpURLConnection httpURLConnection) {
            LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
            int i2 = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i2);
                String headerField = httpURLConnection.getHeaderField(i2);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i2++;
                if (headerFieldKey != null && headerField != null) {
                    if (linkedHashMap.containsKey(headerFieldKey)) {
                        linkedHashMap.get(headerFieldKey).add(headerField);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(headerField);
                        linkedHashMap.put(headerFieldKey, arrayList);
                    }
                }
            }
        }

        public static d z(C0044c c0044c) {
            return A(c0044c, null);
        }

        public void B(Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    List<String> value = entry.getValue();
                    if (key.equalsIgnoreCase(HttpHeaders.Names.SET_COOKIE)) {
                        for (String str : value) {
                            if (str != null) {
                                g gVar = new g(str);
                                String trim = gVar.b("=").trim();
                                String trim2 = gVar.h(";").trim();
                                if (trim.length() > 0 && !this.d.containsKey(trim)) {
                                    j(trim, trim2);
                                }
                            }
                        }
                    }
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        i(key, it.next());
                    }
                }
            }
        }

        public final void C() {
            InputStream inputStream = this.f528g;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f528g = null;
                    throw th;
                }
                this.f528g = null;
            }
            HttpURLConnection httpURLConnection = this.f529h;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.f529h = null;
            }
        }

        public Document parse() {
            e.e(this.f532k, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            if (this.f527f != null) {
                this.f528g = new ByteArrayInputStream(this.f527f.array());
                this.f533l = false;
            }
            e.c(this.f533l, "Input stream already read and parsed, cannot re-read.");
            Document f2 = q.b.b.b.f(this.f528g, this.f530i, this.a.toExternalForm(), this.f535n.F());
            f2.M1(new c(this.f535n, this));
            this.f530i = f2.Q1().b().name();
            this.f533l = true;
            C();
            return f2;
        }

        public String w() {
            return this.f531j;
        }
    }

    public static Connection e(String str) {
        c cVar = new c();
        cVar.a(str);
        return cVar;
    }

    public static String f(String str) {
        return str.replace("\"", "%22");
    }

    public static boolean h(Connection.c cVar) {
        Iterator it = cVar.d().iterator();
        while (it.hasNext()) {
            if (((Connection.b) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    public Connection a(String str) {
        e.j(str, RtspHeaders.Values.URL);
        try {
            this.a.h(new URL(str));
            return this;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(String.format("The supplied URL, '%s', is malformed. Make sure it is an absolute URL, and starts with 'http://' or 'https://'. See https://jsoup.org/cookbook/extracting-data/working-with-urls", str), e);
        }
    }

    public Connection.d g() {
        d z = d.z(this.a);
        this.b = z;
        return z;
    }

    public Document get() {
        this.a.r(Connection.Method.GET);
        g();
        e.k(this.b);
        return this.b.parse();
    }

    public c() {
        this.a = new C0044c();
    }

    public c(C0044c c0044c, d dVar) {
        this.a = c0044c;
        this.b = dVar;
    }
}
