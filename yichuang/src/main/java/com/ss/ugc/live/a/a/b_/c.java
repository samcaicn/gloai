package com.ss.ugc.live.a.a.b_;

import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.ss.ugc.live.a.a.b_.b;
import com.ss.ugc.live.a.a.e_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;

/* compiled from: HttpUrlConnectionDownloader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements b {
    private final ExecutorService a = PThreadExecutorsUtils.newFixedThreadPool(3, new DefaultThreadFactory("HttpUrlConnectionDownloader"));

    private static boolean a(int i) {
        return i >= 200 && i < 300;
    }

    private static boolean b(int i) {
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    static /* synthetic */ void a(c cVar, com.ss.ugc.live.a.a.b_.a aVar, b.a aVar2) {
        cVar.b(aVar, (b.a) ZeusTransformUtils.wrapperContextForParams(aVar2, b.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.ugc.live.a.a.b_.b
    public void a(com.ss.ugc.live.a.a.b_.a aVar, b.a aVar2) {
        b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar2, b.a.class, "com.byted.broadcast.lite");
        if (aVar == null || d.a(aVar.a())) {
            aVar3.a(new IllegalArgumentException("request is not valid"), 0);
        } else {
            this.a.submit(new Runnable(this, aVar, aVar3) { // from class: com.ss.ugc.live.a.a.b_.c.1
                final /* synthetic */ com.ss.ugc.live.a.a.b_.a a;
                final /* synthetic */ b.a b;
                final /* synthetic */ c c;

                {
                    b.a aVar4 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar3, b.a.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.b = aVar4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.a(this.c, this.a, this.b);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(com.ss.ugc.live.a.a.b_.a r7, com.ss.ugc.live.a.a.b_.b.a r8) {
        /*
            r6 = this;
            java.lang.Class<com.ss.ugc.live.a.a.b_.b$a> r0 = com.ss.ugc.live.a.a.b_.b.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.ss.ugc.live.a.a.b_.b$a r8 = (com.ss.ugc.live.a.a.b_.b.a) r8
            r0 = 5
            r2 = 0
            java.net.HttpURLConnection r7 = r6.a(r7, r0)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3c
            if (r7 == 0) goto L29
            java.io.InputStream r2 = r7.getInputStream()     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            java.lang.String r0 = "Content-Length"
            r3 = -1
            int r0 = r7.getHeaderFieldInt(r0, r3)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            long r3 = (long) r0     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            r8.a(r2, r3)     // Catch: java.lang.Throwable -> L22 java.io.IOException -> L24
            goto L29
        L22:
            r8 = move-exception
            goto L6b
        L24:
            r0 = move-exception
            r5 = r2
            r2 = r7
            r7 = r5
            goto L3e
        L29:
            if (r2 == 0) goto L33
            r2.close()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r8 = move-exception
            r8.printStackTrace()
        L33:
            if (r7 == 0) goto L66
            r7.disconnect()
            goto L66
        L39:
            r8 = move-exception
            r7 = r2
            goto L6b
        L3c:
            r0 = move-exception
            r7 = r2
        L3e:
            java.lang.Class<com.ss.ugc.live.a.a.b_.c$a> r3 = com.ss.ugc.live.a.a.b_.c.a.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r3)     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L53
            java.lang.Class<com.ss.ugc.live.a.a.b_.c$a> r3 = com.ss.ugc.live.a.a.b_.c.a.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)     // Catch: java.lang.Throwable -> L67
            com.ss.ugc.live.a.a.b_.c$a r1 = (com.ss.ugc.live.a.a.b_.c.a) r1     // Catch: java.lang.Throwable -> L67
            int r1 = r1.a()     // Catch: java.lang.Throwable -> L67
            goto L54
        L53:
            r1 = 0
        L54:
            r8.a(r0, r1)     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L61
            r7.close()     // Catch: java.io.IOException -> L5d
            goto L61
        L5d:
            r7 = move-exception
            r7.printStackTrace()
        L61:
            if (r2 == 0) goto L66
            r2.disconnect()
        L66:
            return
        L67:
            r8 = move-exception
            r5 = r2
            r2 = r7
            r7 = r5
        L6b:
            if (r2 == 0) goto L75
            r2.close()     // Catch: java.io.IOException -> L71
            goto L75
        L71:
            r0 = move-exception
            r0.printStackTrace()
        L75:
            if (r7 == 0) goto L7a
            r7.disconnect()
        L7a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.a.a.b_.c.b(com.ss.ugc.live.a.a.b_.a, com.ss.ugc.live.a.a.b_.b$a):void");
    }

    private HttpURLConnection a(com.ss.ugc.live.a.a.b_.a aVar, int i) throws IOException {
        String format;
        String a2 = aVar.a();
        HttpURLConnection httpURLConnection = (HttpURLConnection) ZeusTransformUtils.preCheckCast(new URL(a2).openConnection(), HttpURLConnection.class, "com.byted.broadcast.lite");
        long b = aVar.b();
        if (b > 0) {
            httpURLConnection.setRequestProperty("range", "bytes=" + b + "-");
        }
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(5000);
        int responseCode = httpURLConnection.getResponseCode();
        if (a(responseCode)) {
            return httpURLConnection;
        }
        if (b(responseCode)) {
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            if (headerField != null && i > 0) {
                aVar.a(headerField);
                a(aVar, i - 1);
                return httpURLConnection;
            }
            if (i == 0) {
                format = String.format("URL %1$s too many redirects", a2);
            } else {
                format = String.format("URL %1$s invalid redirect", a2);
            }
            throw new IOException(format);
        }
        httpURLConnection.disconnect();
        throw new a("error response code:" + responseCode, responseCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlConnectionDownloader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends IOException {
        private int a;

        public a(String str, int i) {
            super(str);
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }
}
