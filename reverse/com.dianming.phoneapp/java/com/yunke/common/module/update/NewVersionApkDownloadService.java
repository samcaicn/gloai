package com.yunke.common.module.update;
public class NewVersionApkDownloadService extends android.app.IntentService {
    private static final String b = "extra_url";
    private static final String c = "extra_content";
    private static final int d = 1;
    private android.app.NotificationManager a;

    public NewVersionApkDownloadService()
    {
        super("NewVersionApkDownloadService");
        return;
    }

    public static synthetic void a(com.yunke.common.module.update.NewVersionApkDownloadService p0, String p1)
    {
        p0.getClass();
        com.yunke.common.utils.t.b(p0, p1);
        return;
    }

    private void b()
    {
        android.app.NotificationManager v0_2 = ((android.app.NotificationManager) this.getSystemService("notification"));
        if (v0_2 != null) {
            v0_2.cancel(1);
        }
        return;
    }

    private void c(String p14, String p15)
    {
        if (!android.text.TextUtils.isEmpty(p14)) {
            int v1_0 = p14.substring((p14.lastIndexOf("/") + 1), p14.length());
            java.io.File v2_1 = new java.io.File(this.getApplicationContext().getCacheDir(), v1_0);
            if (v2_1.exists()) {
                java.io.FileOutputStream v3_4 = this.getApplicationContext().getCacheDir();
                byte[] v4_1 = new StringBuilder();
                v4_1.append(System.currentTimeMillis());
                v4_1.append(v1_0);
                v2_1 = new java.io.File(v3_4, v4_1.toString());
            }
            this.a = ((android.app.NotificationManager) this.getSystemService("notification"));
            try {
                android.content.Context v14_2 = ((com.yunke.common.net.g) this.d().create(com.yunke.common.net.g)).downloadFile(p14).execute();
            } catch (Exception) {
                this.g("下载失败");
                return;
            }
            if ((v14_2 == null) || (v14_2.body() == null)) {
                this.g("下载失败");
                return;
            } else {
                this.g("开始下载");
                int v1_15 = ((int) ((okhttp3.ResponseBody) v14_2.body()).contentLength());
                java.io.FileOutputStream v3_8 = new java.io.FileOutputStream(v2_1);
                android.content.Context v14_5 = ((okhttp3.ResponseBody) v14_2.body()).byteStream();
                byte[] v4_3 = new byte[1024];
                long v5_0 = System.currentTimeMillis();
                int v8 = 0;
                do {
                    long v9_3 = v14_5.read(v4_3);
                    if (v9_3 == -1) {
                        v3_8.close();
                        v14_5.close();
                        Thread.sleep(500);
                        v2_1.getAbsolutePath();
                        com.yunke.common.utils.p.e(this.getApplicationContext(), v2_1);
                        this.b();
                        return;
                    } else {
                        v3_8.write(v4_3, 0, v9_3);
                        v8 += v9_3;
                        String.format("%s - %s", new Object[] {Integer.valueOf(v1_15), Integer.valueOf(v8)}));
                    }
                } while((System.currentTimeMillis() - v5_0) <= 200);
                this.f(v1_15, v8, p15);
                v5_0 = System.currentTimeMillis();
            }
        } else {
            return;
        }
    }

    private retrofit2.Retrofit d()
    {
        retrofit2.Retrofit$Builder v1_6 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(20, v1_6).readTimeout(20, v1_6).writeTimeout(20, v1_6).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    public static retrofit2.Retrofit e()
    {
        retrofit2.Retrofit$Builder v1_9 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(60, v1_9).readTimeout(60, v1_9).writeTimeout(60, v1_9).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    private void g(String p3)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.common.module.update.b(this, p3));
        return;
    }

    public static void h(android.content.Context p2, String p3, String p4)
    {
        if (!com.yunke.common.utils.f0.a(p2, com.yunke.common.module.update.NewVersionApkDownloadService.getName())) {
            android.content.Intent v1_3 = new android.content.Intent(p2, com.yunke.common.module.update.NewVersionApkDownloadService);
            v1_3.putExtra("extra_url", p3);
            v1_3.putExtra("extra_content", p4);
            p2.startService(v1_3);
        }
        return;
    }

    public void f(int p5, int p6, String p7)
    {
        org.greenrobot.eventbus.EventBus v7_6 = new androidx.core.app.NotificationCompat$Builder(this, "update").setAutoCancel(1).setContentTitle("下载更新").setContentText(p7).setProgress(p5, p6, 0).setSmallIcon(com.yunke.enterprise.R$drawable.icon_notification).setContentIntent(android.app.PendingIntent.getActivity(this, 1, new android.content.Intent(), 134217728)).setWhen(System.currentTimeMillis()).build();
        com.yunke.common.event.DownloadNewApkProgressEvent v0_3 = this.a;
        if (v0_3 != null) {
            v0_3.notify(1, v7_6);
        }
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.DownloadNewApkProgressEvent().max(p5).progress(p6));
        return;
    }

    protected void onHandleIntent(android.content.Intent p3)
    {
        if (com.yunke.common.utils.w.b()) {
            if (p3 != null) {
                this.c(p3.getStringExtra("extra_url"), p3.getStringExtra("extra_content"));
            }
            return;
        } else {
            this.g("请检查您的网络");
            return;
        }
    }
}
