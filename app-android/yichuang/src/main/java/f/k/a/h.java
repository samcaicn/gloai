package f.k.a;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h implements n {

    /* renamed from: f, reason: collision with root package name */
    public static final q.e.b f1405f = q.e.c.i("HttpUrlSource");
    public final f.k.a.s.c a;
    public final f.k.a.r.b b;

    /* renamed from: c, reason: collision with root package name */
    public o f1406c;

    /* renamed from: d, reason: collision with root package name */
    public HttpURLConnection f1407d;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f1408e;

    public h(String str) {
        this(str, f.k.a.s.d.a());
    }

    @Override // f.k.a.n
    public void a(long j) {
        try {
            HttpURLConnection g = g(j, -1);
            this.f1407d = g;
            String contentType = g.getContentType();
            this.f1408e = new BufferedInputStream(this.f1407d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f1407d;
            o oVar = new o(this.f1406c.a, h(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f1406c = oVar;
            this.a.a(oVar.a, oVar);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error opening connection for " + this.f1406c.a + " with offset " + j, e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r8 = this;
            q.e.b r0 = f.k.a.h.f1405f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Read content info from "
            r1.append(r2)
            f.k.a.o r2 = r8.f1406c
            java.lang.String r2 = r2.a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
            r1 = 0
            r3 = 10000(0x2710, float:1.4013E-41)
            r4 = 0
            java.net.HttpURLConnection r1 = r8.g(r1, r3)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64
            long r2 = r8.c(r1)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.String r5 = r1.getContentType()     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            f.k.a.o r6 = new f.k.a.o     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            f.k.a.o r7 = r8.f1406c     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.String r7 = r7.a     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r6.<init>(r7, r2, r5)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r8.f1406c = r6     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            f.k.a.s.c r2 = r8.a     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.String r3 = r6.a     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r2.a(r3, r6)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r2.<init>()     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.String r3 = "Source info fetched: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            f.k.a.o r3 = r8.f1406c     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r2.append(r3)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r0.debug(r2)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            f.k.a.m.c(r4)
            if (r1 == 0) goto L88
            goto L85
        L5d:
            r0 = move-exception
            goto L89
        L5f:
            r0 = move-exception
            goto L66
        L61:
            r0 = move-exception
            r1 = r4
            goto L89
        L64:
            r0 = move-exception
            r1 = r4
        L66:
            q.e.b r2 = f.k.a.h.f1405f     // Catch: java.lang.Throwable -> L5d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
            r3.<init>()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = "Error fetching info from "
            r3.append(r5)     // Catch: java.lang.Throwable -> L5d
            f.k.a.o r5 = r8.f1406c     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = r5.a     // Catch: java.lang.Throwable -> L5d
            r3.append(r5)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L5d
            r2.error(r3, r0)     // Catch: java.lang.Throwable -> L5d
            f.k.a.m.c(r4)
            if (r1 == 0) goto L88
        L85:
            r1.disconnect()
        L88:
            return
        L89:
            f.k.a.m.c(r4)
            if (r1 == 0) goto L91
            r1.disconnect()
        L91:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f.k.a.h.b():void");
    }

    public final long c(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // f.k.a.n
    public void close() {
        HttpURLConnection httpURLConnection = this.f1407d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                f1405f.error("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public synchronized String d() {
        if (TextUtils.isEmpty(this.f1406c.f1417c)) {
            b();
        }
        return this.f1406c.f1417c;
    }

    public String e() {
        return this.f1406c.a;
    }

    public final void f(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public final HttpURLConnection g(long j, int i) {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String str2 = this.f1406c.a;
        int i2 = 0;
        do {
            q.e.b bVar = f1405f;
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = BuildConfig.FLAVOR;
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            bVar.debug(sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            f(httpURLConnection, str2);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str2 = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    public final long h(HttpURLConnection httpURLConnection, long j, int i) {
        long c2 = c(httpURLConnection);
        return i == 200 ? c2 : i == 206 ? c2 + j : this.f1406c.b;
    }

    @Override // f.k.a.n
    public synchronized long length() {
        if (this.f1406c.b == -2147483648L) {
            b();
        }
        return this.f1406c.b;
    }

    @Override // f.k.a.n
    public int read(byte[] bArr) {
        InputStream inputStream = this.f1408e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e2) {
                throw new InterruptedProxyCacheException("Reading source " + this.f1406c.a + " is interrupted", e2);
            } catch (IOException e3) {
                throw new ProxyCacheException("Error reading data from " + this.f1406c.a, e3);
            }
        }
        throw new ProxyCacheException("Error reading data from " + this.f1406c.a + ": connection is absent!");
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f1406c + "}";
    }

    public h(String str, f.k.a.s.c cVar) {
        this(str, cVar, new f.k.a.r.a());
    }

    public h(String str, f.k.a.s.c cVar, f.k.a.r.b bVar) {
        k.d(cVar);
        this.a = cVar;
        k.d(bVar);
        this.b = bVar;
        o oVar = cVar.get(str);
        this.f1406c = oVar == null ? new o(str, -2147483648L, m.g(str)) : oVar;
    }

    public h(h hVar) {
        this.f1406c = hVar.f1406c;
        this.a = hVar.a;
        this.b = hVar.b;
    }
}
