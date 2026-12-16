package ab.yu.ab.ab;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class c implements b {
    private static Map<String, HostnameVerifier> a = new ConcurrentHashMap();
    private byte[] b;
    private byte[] c;
    private String d;
    private HttpURLConnection e;
    private InputStream f;
    private final URL j;
    private final String k;
    private final boolean l;
    private int g = 0;
    private int h = 20000;
    private int i = 20000;
    private final Map<String, String> m = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class a implements HostnameVerifier {
        private final String a;

        a(String str) {
            this.a = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.a, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.j = new URL(str);
        this.k = this.j.getHost();
        this.l = str.startsWith("https");
    }

    private static HostnameVerifier b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HostnameVerifier hostnameVerifier = a.get(str);
        if (hostnameVerifier != null) {
            return hostnameVerifier;
        }
        a aVar = new a(str);
        a.put(str, aVar);
        return aVar;
    }

    @Override // ab.yu.ab.ab.b
    public void a() {
        InputStream inputStream = this.f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HttpURLConnection httpURLConnection = this.e;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // ab.yu.ab.ab.b
    public int c() {
        return this.g;
    }

    @Override // ab.yu.ab.ab.b
    public InputStream b() {
        return this.f;
    }

    @Override // ab.yu.ab.ab.b
    public int a(int i, String str) {
        HttpURLConnection httpURLConnection;
        URL url = this.j;
        String str2 = this.k;
        URL url2 = url;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 >= 5) {
                return 0;
            }
            if (this.l) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url2.openConnection();
                httpsURLConnection.setRequestProperty("Host", str2);
                httpsURLConnection.setHostnameVerifier(b(str2));
                httpURLConnection = httpsURLConnection;
            } else {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url2.openConnection();
                httpURLConnection2.setRequestProperty("Host", str2);
                httpURLConnection = httpURLConnection2;
            }
            httpURLConnection.setReadTimeout(this.h);
            httpURLConnection.setConnectTimeout(this.i);
            httpURLConnection.setRequestMethod(str);
            httpURLConnection.setInstanceFollowRedirects(false);
            for (Map.Entry<String, String> entry : this.m.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (this.b != null) {
                if (!httpURLConnection.getDoOutput()) {
                    httpURLConnection.setDoOutput(true);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(this.b);
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            ab.yu.ab.yu.b.c("httpCode=%d, redirect=%d", Integer.valueOf(responseCode), Integer.valueOf(i3));
            if (responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307) {
                try {
                    this.e = httpURLConnection;
                    this.f = httpURLConnection.getInputStream();
                    if (i == 2) {
                        this.c = b(this.f);
                    } else if (i == 1) {
                        this.d = a(this.f);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                }
                this.g = httpURLConnection.getContentLength();
                return responseCode;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            URL url3 = new URL(url2, headerField);
            String host = url3.getHost();
            ab.yu.ab.yu.b.b("location=%s,host=%s", headerField, host);
            httpURLConnection.disconnect();
            str2 = host;
            i2 = i3;
            url2 = url3;
        }
    }

    @Override // ab.yu.ab.ab.b
    public void b(int i) {
        this.h = i;
    }

    private byte[] b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    @Override // ab.yu.ab.ab.b
    public void a(String str) {
        try {
            this.b = str.getBytes("UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // ab.yu.ab.ab.b
    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.m.put(str, str2);
    }

    @Override // ab.yu.ab.ab.b
    public void a(int i) {
        this.i = i;
    }

    private String a(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
