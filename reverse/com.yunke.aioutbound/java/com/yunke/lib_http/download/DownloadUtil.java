package com.yunke.lib_http.download;
public final class DownloadUtil {
    public static final com.yunke.lib_http.download.DownloadUtil INSTANCE = None;
    private static final String TAG = "DownloadUtil";
    private static final kotlin.Lazy client$delegate;

    static DownloadUtil()
    {
        com.yunke.lib_http.download.DownloadUtil.INSTANCE = new com.yunke.lib_http.download.DownloadUtil();
        com.yunke.lib_http.download.DownloadUtil.client$delegate = kotlin.LazyKt.lazy(new g70(29));
        return;
    }

    private DownloadUtil()
    {
        return;
    }

    public static synthetic void a(java.util.concurrent.atomic.AtomicReference p0, String p1, String p2, String p3, java.util.concurrent.CountDownLatch p4)
    {
        com.yunke.lib_http.download.DownloadUtil.start$lambda$0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic okhttp3.OkHttpClient b()
    {
        return com.yunke.lib_http.download.DownloadUtil.client_delegate$lambda$0();
    }

    private static final okhttp3.OkHttpClient client_delegate$lambda$0()
    {
        java.util.concurrent.TimeUnit v3 = java.util.concurrent.TimeUnit.SECONDS;
        return new okhttp3.OkHttpClient$Builder().connectTimeout(30, v3).readTimeout(60, v3).writeTimeout(30, v3).followRedirects(1).followSslRedirects(1).retryOnConnectionFailure(1).build();
    }

    private final okhttp3.OkHttpClient getClient()
    {
        return ((okhttp3.OkHttpClient) com.yunke.lib_http.download.DownloadUtil.client$delegate.getValue());
    }

    private final java.io.File getDownloadFile(String p2, String p3)
    {
        this = new java.io.File;
        this(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS), p3);
        if (!this.exists()) {
            this.mkdirs();
        }
        return new java.io.File(this, p2);
    }

    public static synthetic java.io.File getDownloadFile$default(com.yunke.lib_http.download.DownloadUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "克隆音色";
        }
        return p0.getDownloadFile(p1, p2);
    }

    public static synthetic java.io.File prepareDownloadFile$default(com.yunke.lib_http.download.DownloadUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "克隆音色";
        }
        return p0.prepareDownloadFile(p1, p2);
    }

    private static final void start$lambda$0(java.util.concurrent.atomic.AtomicReference p1, String p2, String p3, String p4, java.util.concurrent.CountDownLatch p5)
    {
        try {
            p1.set(Boolean.valueOf(com.yunke.lib_http.download.DownloadUtil.INSTANCE.startInternal(p2, p3, p4)));
            p5.countDown();
            return;
        } catch (Throwable v1_1) {
            p5.countDown();
            throw v1_1;
        }
    }

    private final boolean startInternal(String p10, String p11, String p12)
    {
        int v5_0 = 0;
        java.io.IOException v9_5 = this.getClient().newCall(new okhttp3.Request$Builder().url(p10).header("Cache-Control", "no-cache, no-store").header("Pragma", "no-cache").get().build()).execute();
        if (v9_5.isSuccessful()) {
            int v3_2 = v9_5.body();
            if (v3_2 != 0) {
                java.io.IOException v9_6 = new java.io.File;
                v9_6(p11);
                if ((!v9_6.exists()) || (v9_6.isFile())) {
                    v9_6.mkdirs();
                }
                java.io.IOException v9_1 = new java.io.FileOutputStream;
                v9_1(new java.io.File(v9_6, p12));
                Exception v11_6 = v3_2.byteStream();
                byte[] v12_2 = new byte[4096];
                kotlin.jvm.internal.Ref$IntRef v2_3 = new kotlin.jvm.internal.Ref$IntRef();
                while(true) {
                    int v3_3 = v11_6.read(v12_2);
                    v2_3.element = v3_3;
                    if (v3_3 == -1) {
                        break;
                    }
                    v9_1.write(v12_2, 0, v3_3);
                }
                v9_1.flush();
                try {
                    v9_1.close();
                    return 1;
                } catch (java.io.IOException v9_7) {
                    v9_7.printStackTrace();
                    return 1;
                }
            } else {
                Exception v11_9 = new StringBuilder("DownloadUtil: 响应体为空, url=");
                v11_9.append(p10);
                com.yunke.lib_common.util.LogUtil.w("DownloadUtil", v11_9.toString());
                v9_5.close();
                return 0;
            }
        } else {
            Exception v11_11 = v9_5.code();
            byte[] v12_4 = new StringBuilder("DownloadUtil: HTTP响应码异常: ");
            v12_4.append(v11_11);
            v12_4.append(", url=");
            v12_4.append(p10);
            com.yunke.lib_common.util.LogUtil.w("DownloadUtil", v12_4.toString());
            v9_5.close();
            return 0;
        }
    }

    public final String extractPureFileName(String p4)
    {
        p4.getClass();
        try {
            String v3_7 = kotlin.text.StringsKt.y(p4, 63, 0, 6);
        } catch (Exception) {
            return s12.e(System.currentTimeMillis(), "audio_", ".wav");
        }
        if (v3_7 != -1) {
            p4 = p4.substring(0, v3_7);
        }
        return p4.substring((kotlin.text.StringsKt.A(p4, 47, 0, 6) + 1));
    }

    public final java.io.File prepareDownloadFile(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        return this.getDownloadFile(this.extractPureFileName(p1), p2);
    }

    public final boolean start(String p8, String p9, String p10)
    {
        p8.getClass();
        p9.getClass();
        p10.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            return this.startInternal(p8, p9, p10);
        } else {
            java.util.concurrent.atomic.AtomicReference v2_1 = new java.util.concurrent.atomic.AtomicReference(Boolean.FALSE);
            java.util.concurrent.CountDownLatch v6_1 = new java.util.concurrent.CountDownLatch(1);
            boolean v7_4 = new Thread;
            v7_4(new q91(v2_1, p8, p9, p10, v6_1), "DownloadUtil-".concat(p10));
            v7_4.start();
            v6_1.await();
            boolean v7_5 = v2_1.get();
            v7_5.getClass();
            return ((Boolean) v7_5).booleanValue();
        }
    }

    public final com.yunke.lib_http.download.DownloadUtil$DownloadTask startWithProgress(String p10, java.io.File p11, kotlin.jvm.functions.Function2 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function1 p14)
    {
        p10.getClass();
        p11.getClass();
        p12.getClass();
        p13.getClass();
        p14.getClass();
        okhttp3.Request v0_9 = p11.getParentFile();
        if ((v0_9 != null) && (!v0_9.exists())) {
            v0_9.mkdirs();
        }
        java.io.File v3_1 = new java.io.File(p11.getParentFile(), a65.a(p11.getName(), ".tmp"));
        if (v3_1.exists()) {
            v3_1.delete();
        }
        okhttp3.Call v9_2 = this.getClient().newCall(new okhttp3.Request$Builder().url(p10).header("Cache-Control", "no-cache, no-store").header("Pragma", "no-cache").get().build());
        v9_2.enqueue(new com.yunke.lib_http.download.DownloadUtil$startWithProgress$2(v3_1, p14, p11, p13, p10, p12));
        return new com.yunke.lib_http.download.DownloadUtil$startWithProgress$3(v9_2);
    }
}
