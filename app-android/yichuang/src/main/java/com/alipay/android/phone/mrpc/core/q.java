package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class q implements Callable<u> {
    private static final HttpRequestRetryHandler e = new ad();
    public l a;
    public Context b;
    public o c;
    public String d;
    private HttpUriRequest f;
    private CookieManager i;
    private AbstractHttpEntity j;
    private HttpHost k;
    private URL l;
    private String q;
    private HttpContext g = new BasicHttpContext();
    private CookieStore h = new BasicCookieStore();
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private String p = null;

    public q(l lVar, o oVar) {
        this.a = lVar;
        this.b = lVar.a;
        this.c = oVar;
    }

    private static long a(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i])) {
                int i2 = i + 1;
                if (strArr[i2] != null) {
                    try {
                        return Long.parseLong(strArr[i2]);
                    } catch (Exception unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0L;
    }

    private static HttpUrlHeader a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    private u a(HttpResponse httpResponse, int i, String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        new StringBuilder("开始handle，handleResponse-1,").append(Thread.currentThread().getId());
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity != null) {
                return null;
            }
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
        new StringBuilder("200，开始处理，handleResponse-2,threadid = ").append(Thread.currentThread().getId());
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            a(entity, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.o = false;
            this.a.c(System.currentTimeMillis() - currentTimeMillis);
            this.a.a(byteArray.length);
            new StringBuilder("res:").append(byteArray.length);
            p pVar = new p(a(httpResponse), i, str, byteArray);
            long b = b(httpResponse);
            Header contentType = httpResponse.getEntity().getContentType();
            if (contentType != null) {
                HashMap<String, String> a = a(contentType.getValue());
                String str4 = a.get("charset");
                str3 = a.get("Content-Type");
                str2 = str4;
            } else {
                str2 = null;
            }
            pVar.b(str3);
            pVar.a(str2);
            pVar.a(System.currentTimeMillis());
            pVar.b(b);
            try {
                byteArrayOutputStream.close();
                return pVar;
            } catch (IOException e2) {
                throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e3) {
                    throw new RuntimeException("ArrayOutputStream close error!", e3.getCause());
                }
            }
            throw th;
        }
    }

    private static HashMap<String, String> a(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] split = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split[0], split[1]);
        }
        return hashMap;
    }

    private void a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = b.a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.c.h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.c.f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e2) {
                e2.getCause();
                throw new IOException("HttpWorker Request Error!" + e2.getLocalizedMessage());
            }
        } finally {
            r.a(a);
        }
    }

    private static long b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return b.b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    private URI b() {
        String a = this.c.a();
        String str = this.d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    private HttpUriRequest c() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.j == null) {
            byte[] b = this.c.b();
            String b2 = this.c.b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.j = b.a(b);
                } else {
                    this.j = new ByteArrayEntity(b);
                }
                this.j.setContentType(this.c.c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(b());
            httpPost.setEntity(abstractHttpEntity);
            this.f = httpPost;
        } else {
            this.f = new HttpGet(b());
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[Catch: Exception -> 0x0260, NullPointerException -> 0x0282, IOException -> 0x02a6, UnknownHostException -> 0x02d0, HttpHostConnectException -> 0x02fc, NoHttpResponseException -> 0x0320, SocketTimeoutException -> 0x034b, ConnectTimeoutException -> 0x0376, ConnectionPoolTimeoutException -> 0x03a0, SSLException -> 0x03ca, SSLPeerUnverifiedException -> 0x03f4, SSLHandshakeException -> 0x041e, URISyntaxException -> 0x0448, HttpException -> 0x0455, TryCatch #3 {HttpException -> 0x0455, NullPointerException -> 0x0282, SocketTimeoutException -> 0x034b, URISyntaxException -> 0x0448, UnknownHostException -> 0x02d0, SSLHandshakeException -> 0x041e, SSLPeerUnverifiedException -> 0x03f4, SSLException -> 0x03ca, NoHttpResponseException -> 0x0320, ConnectionPoolTimeoutException -> 0x03a0, ConnectTimeoutException -> 0x0376, HttpHostConnectException -> 0x02fc, IOException -> 0x02a6, Exception -> 0x0260, blocks: (B:4:0x0006, B:8:0x0032, B:10:0x003a, B:12:0x0040, B:13:0x0044, B:15:0x004a, B:17:0x0058, B:19:0x00d0, B:21:0x00d6, B:23:0x00e0, B:25:0x00e9, B:27:0x00f5, B:30:0x00ff, B:33:0x011f, B:35:0x0127, B:36:0x0134, B:38:0x015a, B:39:0x0161, B:41:0x0167, B:42:0x016b, B:44:0x0171, B:47:0x017d, B:50:0x01ac, B:56:0x01c8, B:63:0x01e5, B:64:0x01fe, B:67:0x01ff, B:69:0x0207, B:71:0x020d, B:74:0x0219, B:76:0x021d, B:81:0x022d, B:83:0x0235, B:85:0x023f, B:88:0x0107, B:91:0x0254, B:92:0x025f, B:93:0x0017, B:95:0x001b, B:97:0x001f, B:99:0x0025, B:104:0x002d), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015a A[Catch: Exception -> 0x0260, NullPointerException -> 0x0282, IOException -> 0x02a6, UnknownHostException -> 0x02d0, HttpHostConnectException -> 0x02fc, NoHttpResponseException -> 0x0320, SocketTimeoutException -> 0x034b, ConnectTimeoutException -> 0x0376, ConnectionPoolTimeoutException -> 0x03a0, SSLException -> 0x03ca, SSLPeerUnverifiedException -> 0x03f4, SSLHandshakeException -> 0x041e, URISyntaxException -> 0x0448, HttpException -> 0x0455, TryCatch #3 {HttpException -> 0x0455, NullPointerException -> 0x0282, SocketTimeoutException -> 0x034b, URISyntaxException -> 0x0448, UnknownHostException -> 0x02d0, SSLHandshakeException -> 0x041e, SSLPeerUnverifiedException -> 0x03f4, SSLException -> 0x03ca, NoHttpResponseException -> 0x0320, ConnectionPoolTimeoutException -> 0x03a0, ConnectTimeoutException -> 0x0376, HttpHostConnectException -> 0x02fc, IOException -> 0x02a6, Exception -> 0x0260, blocks: (B:4:0x0006, B:8:0x0032, B:10:0x003a, B:12:0x0040, B:13:0x0044, B:15:0x004a, B:17:0x0058, B:19:0x00d0, B:21:0x00d6, B:23:0x00e0, B:25:0x00e9, B:27:0x00f5, B:30:0x00ff, B:33:0x011f, B:35:0x0127, B:36:0x0134, B:38:0x015a, B:39:0x0161, B:41:0x0167, B:42:0x016b, B:44:0x0171, B:47:0x017d, B:50:0x01ac, B:56:0x01c8, B:63:0x01e5, B:64:0x01fe, B:67:0x01ff, B:69:0x0207, B:71:0x020d, B:74:0x0219, B:76:0x021d, B:81:0x022d, B:83:0x0235, B:85:0x023f, B:88:0x0107, B:91:0x0254, B:92:0x025f, B:93:0x0017, B:95:0x001b, B:97:0x001f, B:99:0x0025, B:104:0x002d), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0167 A[Catch: Exception -> 0x0260, NullPointerException -> 0x0282, IOException -> 0x02a6, UnknownHostException -> 0x02d0, HttpHostConnectException -> 0x02fc, NoHttpResponseException -> 0x0320, SocketTimeoutException -> 0x034b, ConnectTimeoutException -> 0x0376, ConnectionPoolTimeoutException -> 0x03a0, SSLException -> 0x03ca, SSLPeerUnverifiedException -> 0x03f4, SSLHandshakeException -> 0x041e, URISyntaxException -> 0x0448, HttpException -> 0x0455, TryCatch #3 {HttpException -> 0x0455, NullPointerException -> 0x0282, SocketTimeoutException -> 0x034b, URISyntaxException -> 0x0448, UnknownHostException -> 0x02d0, SSLHandshakeException -> 0x041e, SSLPeerUnverifiedException -> 0x03f4, SSLException -> 0x03ca, NoHttpResponseException -> 0x0320, ConnectionPoolTimeoutException -> 0x03a0, ConnectTimeoutException -> 0x0376, HttpHostConnectException -> 0x02fc, IOException -> 0x02a6, Exception -> 0x0260, blocks: (B:4:0x0006, B:8:0x0032, B:10:0x003a, B:12:0x0040, B:13:0x0044, B:15:0x004a, B:17:0x0058, B:19:0x00d0, B:21:0x00d6, B:23:0x00e0, B:25:0x00e9, B:27:0x00f5, B:30:0x00ff, B:33:0x011f, B:35:0x0127, B:36:0x0134, B:38:0x015a, B:39:0x0161, B:41:0x0167, B:42:0x016b, B:44:0x0171, B:47:0x017d, B:50:0x01ac, B:56:0x01c8, B:63:0x01e5, B:64:0x01fe, B:67:0x01ff, B:69:0x0207, B:71:0x020d, B:74:0x0219, B:76:0x021d, B:81:0x022d, B:83:0x0235, B:85:0x023f, B:88:0x0107, B:91:0x0254, B:92:0x025f, B:93:0x0017, B:95:0x001b, B:97:0x001f, B:99:0x0025, B:104:0x002d), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107 A[Catch: Exception -> 0x0260, NullPointerException -> 0x0282, IOException -> 0x02a6, UnknownHostException -> 0x02d0, HttpHostConnectException -> 0x02fc, NoHttpResponseException -> 0x0320, SocketTimeoutException -> 0x034b, ConnectTimeoutException -> 0x0376, ConnectionPoolTimeoutException -> 0x03a0, SSLException -> 0x03ca, SSLPeerUnverifiedException -> 0x03f4, SSLHandshakeException -> 0x041e, URISyntaxException -> 0x0448, HttpException -> 0x0455, TryCatch #3 {HttpException -> 0x0455, NullPointerException -> 0x0282, SocketTimeoutException -> 0x034b, URISyntaxException -> 0x0448, UnknownHostException -> 0x02d0, SSLHandshakeException -> 0x041e, SSLPeerUnverifiedException -> 0x03f4, SSLException -> 0x03ca, NoHttpResponseException -> 0x0320, ConnectionPoolTimeoutException -> 0x03a0, ConnectTimeoutException -> 0x0376, HttpHostConnectException -> 0x02fc, IOException -> 0x02a6, Exception -> 0x0260, blocks: (B:4:0x0006, B:8:0x0032, B:10:0x003a, B:12:0x0040, B:13:0x0044, B:15:0x004a, B:17:0x0058, B:19:0x00d0, B:21:0x00d6, B:23:0x00e0, B:25:0x00e9, B:27:0x00f5, B:30:0x00ff, B:33:0x011f, B:35:0x0127, B:36:0x0134, B:38:0x015a, B:39:0x0161, B:41:0x0167, B:42:0x016b, B:44:0x0171, B:47:0x017d, B:50:0x01ac, B:56:0x01c8, B:63:0x01e5, B:64:0x01fe, B:67:0x01ff, B:69:0x0207, B:71:0x020d, B:74:0x0219, B:76:0x021d, B:81:0x022d, B:83:0x0235, B:85:0x023f, B:88:0x0107, B:91:0x0254, B:92:0x025f, B:93:0x0017, B:95:0x001b, B:97:0x001f, B:99:0x0025, B:104:0x002d), top: B:3:0x0006 }] */
    @Override // java.util.concurrent.Callable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.alipay.android.phone.mrpc.core.u call() {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.q.call():com.alipay.android.phone.mrpc.core.u");
    }

    private void e() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    private String f() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        String b = this.c.b("operationType");
        this.q = b;
        return b;
    }

    private int g() {
        URL h = h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    private URL h() {
        URL url = this.l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.c.a());
        this.l = url2;
        return url2;
    }

    private CookieManager i() {
        CookieManager cookieManager = this.i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.i = cookieManager2;
        return cookieManager2;
    }

    public final o a() {
        return this.c;
    }
}
