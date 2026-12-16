package com.bytedance.e.c.d;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.e.c.a.b;
import com.bytedance.e.c.e.d;
import com.bytedance.e.c.e.e;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CheckUrlSecManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static volatile c a = null;
    private static ExecutorService b = null;
    private static com.bytedance.e.c.a.b c = null;
    private static int d = 0;
    private static long e = 0;
    private static long f = 0;
    private static long g = 3;
    private static long h = 1800000;
    private static long i = 1800000;

    static /* synthetic */ com.bytedance.e.c.a.b a(com.bytedance.e.c.a.b bVar) {
        com.bytedance.e.c.a.b bVar2 = (com.bytedance.e.c.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.e.c.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c = bVar2;
        return bVar2;
    }

    static /* synthetic */ int h() {
        int i2 = d;
        d = i2 + 1;
        return i2;
    }

    private c() {
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    public void a(com.bytedance.e.c.d.d dVar) {
        if (d(dVar)) {
            c(dVar);
        }
    }

    public boolean b() {
        return System.currentTimeMillis() - f < i;
    }

    private void c(com.bytedance.e.c.d.d dVar) {
        if (b == null) {
            b = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("CheckUrlSecManager"));
        }
        b.execute(new d(dVar));
    }

    private boolean d(com.bytedance.e.c.d.d dVar) {
        if (dVar == null) {
            return false;
        }
        String c2 = dVar.c();
        if (TextUtils.isEmpty(c2)) {
            com.bytedance.e.c.e.b.c("CheckUrlSecManager", "url is empty.");
            return false;
        }
        if (e.a(c2)) {
            com.bytedance.e.c.e.b.c("CheckUrlSecManager", "url start with SecConstant.SEC_MIDDLE_PAGE");
            return false;
        }
        if (!com.bytedance.e.c.b.a.a().b(dVar.c())) {
            return true;
        }
        com.bytedance.e.c.e.b.c("CheckUrlSecManager", "url response is in valid time");
        return false;
    }

    public Future<com.bytedance.e.c.d.b> b(com.bytedance.e.c.d.d dVar) {
        if (b == null) {
            b = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("CheckUrlSecManager"));
        }
        return b.submit(new b(dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CheckUrlSecManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends a implements Callable<com.bytedance.e.c.d.b> {
        public b(com.bytedance.e.c.d.d dVar) {
            super(dVar);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public com.bytedance.e.c.d.b call() {
            try {
                URL a = a();
                if (c.c == null) {
                    c.a(new C0060c());
                }
                String a2 = c.c.a(a.toString(), b());
                if (TextUtils.isEmpty(a2)) {
                    return new com.bytedance.e.c.d.b();
                }
                try {
                    return a(a2);
                } catch (JSONException e) {
                    com.bytedance.e.c.d.b bVar = new com.bytedance.e.c.d.b();
                    b("source:  " + a2 + "  case : " + e.getMessage());
                    return bVar;
                }
            } catch (Exception e2) {
                com.bytedance.e.c.d.b bVar2 = new com.bytedance.e.c.d.b();
                b(e2.getMessage());
                com.bytedance.e.c.e.a.a(e2);
                return bVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CheckUrlSecManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d extends a implements Runnable {
        public d(com.bytedance.e.c.d.d dVar) {
            super(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                URL a = a();
                if (c.c == null) {
                    c.a(new C0060c());
                }
                c.c.a(a.toString(), b(), new b.a() { // from class: com.bytedance.e.c.d.c.d.1
                    @Override // com.bytedance.e.c.a.b.a
                    public void a(String str) {
                        try {
                            d.this.a(d.this.a(str));
                        } catch (JSONException e) {
                            d.this.b("source:  " + str + "  case : " + e.getMessage());
                        }
                    }

                    @Override // com.bytedance.e.c.a.b.a
                    public void b(String str) {
                        d.this.b(str);
                    }
                });
            } catch (Exception e) {
                b(e.getMessage());
                com.bytedance.e.c.e.a.a(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CheckUrlSecManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
        protected final com.bytedance.e.c.d.d a;

        public a(com.bytedance.e.c.d.d dVar) {
            this.a = dVar;
        }

        public URL a() throws MalformedURLException {
            if (e.a().endsWith("/")) {
                return new URL(e.a() + "api/verify/v1");
            }
            return new URL(e.a() + "/api/verify/v1");
        }

        public final JSONObject b() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Api.KEY_AID, this.a.a());
            jSONObject.put("scene", this.a.b());
            jSONObject.put("ts", this.a.d());
            jSONObject.put("target", this.a.c());
            jSONObject.put("sync", this.a.g());
            if (this.a.h() < 3) {
                jSONObject.put("flag", true);
            } else {
                jSONObject.put("flag", false);
            }
            jSONObject.put("token", com.bytedance.e.c.e.c.a(this.a.a() + "|" + this.a.b() + "|" + this.a.c() + "|" + this.a.d() + "|" + this.a.e()));
            return jSONObject;
        }

        public void a(com.bytedance.e.c.d.b bVar) {
            if (bVar.d() > 0) {
                com.bytedance.e.c.a.a(bVar.d() * 1000);
            }
            if (this.a.f() != null) {
                this.a.f().a(this.a.c(), bVar);
            }
        }

        public com.bytedance.e.c.d.b a(String str) throws JSONException {
            JSONObject jSONObject = new JSONObject(str);
            com.bytedance.e.c.d.b bVar = new com.bytedance.e.c.d.b();
            bVar.a(jSONObject.getInt("risk"));
            bVar.b(jSONObject.getBoolean("show_mid_page"));
            bVar.a(jSONObject.getLong("safe_duration"));
            bVar.c(jSONObject.optBoolean("show_banner", false));
            bVar.a(jSONObject.optString("banner_text"));
            bVar.a(true);
            return bVar;
        }

        public void b(String str) {
            com.bytedance.e.c.e.d.a(d.a.Other.getType(), -1, str);
            if (c.d == 0) {
                int unused = c.d = 1;
                long unused2 = c.e = System.currentTimeMillis();
            } else if (c.d < c.g) {
                if (System.currentTimeMillis() - c.e >= c.h) {
                    int unused3 = c.d = 1;
                    long unused4 = c.e = System.currentTimeMillis();
                } else {
                    c.h();
                }
            }
            if (c.d >= c.g) {
                int unused5 = c.d = 0;
                long unused6 = c.e = 0L;
                long unused7 = c.f = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CheckUrlSecManager.java */
    /* renamed from: com.bytedance.e.c.d.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0060c implements com.bytedance.e.c.a.b {
        private C0060c() {
        }

        @Override // com.bytedance.e.c.a.b
        public String a(String str, JSONObject jSONObject) throws Exception {
            HttpURLConnection httpURLConnection;
            InputStream errorStream;
            InputStream inputStream = null;
            try {
                httpURLConnection = b(str, jSONObject);
                try {
                    try {
                        if (httpURLConnection.getResponseCode() == 200) {
                            errorStream = httpURLConnection.getInputStream();
                        } else {
                            errorStream = httpURLConnection.getErrorStream();
                        }
                        inputStream = errorStream;
                        String a = a(inputStream);
                        a(inputStream, httpURLConnection);
                        return a;
                    } catch (Exception e) {
                        e = e;
                        com.bytedance.e.c.e.a.a(e);
                        String message = e.getMessage();
                        a(inputStream, httpURLConnection);
                        return message;
                    }
                } catch (Throwable th) {
                    th = th;
                    a(inputStream, httpURLConnection);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = null;
                a(inputStream, httpURLConnection);
                throw th;
            }
        }

        @Override // com.bytedance.e.c.a.b
        public void a(String str, JSONObject jSONObject, b.a aVar) {
            HttpURLConnection httpURLConnection;
            InputStream inputStream;
            InputStream errorStream;
            b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            InputStream inputStream2 = null;
            inputStream2 = null;
            HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = b(str, jSONObject);
            } catch (Exception e) {
                e = e;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = null;
            }
            try {
                if (httpURLConnection.getResponseCode() == 200) {
                    errorStream = httpURLConnection.getInputStream();
                    String a = a(errorStream);
                    if (aVar2 != null) {
                        aVar2.a(a);
                    }
                } else {
                    errorStream = httpURLConnection.getErrorStream();
                    String a2 = a(errorStream);
                    if (aVar2 != null) {
                        aVar2.b(a2);
                    }
                }
                a(errorStream, httpURLConnection);
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                inputStream = null;
                if (aVar2 != null) {
                    try {
                        aVar2.b(e.getMessage());
                    } catch (Throwable th2) {
                        th = th2;
                        HttpURLConnection httpURLConnection3 = httpURLConnection2;
                        inputStream2 = inputStream;
                        httpURLConnection = httpURLConnection3;
                        a(inputStream2, httpURLConnection);
                        throw th;
                    }
                }
                com.bytedance.e.c.e.a.a(e);
                a(inputStream, httpURLConnection2);
            } catch (Throwable th3) {
                th = th3;
                a(inputStream2, httpURLConnection);
                throw th;
            }
        }

        private HttpURLConnection b(String str, JSONObject jSONObject) throws IOException, JSONException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ZeusTransformUtils.preCheckCast(new URL(str).openConnection(), HttpURLConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setRequestProperty("Charset", "utf-8");
            httpURLConnection.setRequestProperty(UrlUtils.CONTENT_TYPE, "application/json");
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(a(jSONObject));
            outputStream.flush();
            outputStream.close();
            return httpURLConnection;
        }

        private void a(InputStream inputStream, HttpURLConnection httpURLConnection) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }

        private String a(InputStream inputStream) throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    return sb.toString();
                }
            }
        }

        private byte[] a(JSONObject jSONObject) throws UnsupportedEncodingException, JSONException {
            String optString = jSONObject.optString("target");
            jSONObject.put("target", "temp_sec_url_tag");
            return jSONObject.toString().replace("temp_sec_url_tag", optString).getBytes("utf-8");
        }
    }
}
