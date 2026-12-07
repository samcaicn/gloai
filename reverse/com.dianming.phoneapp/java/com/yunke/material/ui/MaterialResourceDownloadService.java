package com.yunke.material.ui;
public class MaterialResourceDownloadService extends android.app.IntentService {
    private static final String a = "extra_urls";
    private static final String b = "extra_task_id";

    public MaterialResourceDownloadService()
    {
        super("MaterialResourceDownloadService");
        return;
    }

    private void a(java.util.List p11, String p12)
    {
        if (p11 != null) {
            com.yunke.common.event.DowloadMaterialResourceEvent v1_2 = new java.util.HashMap();
            org.greenrobot.eventbus.EventBus v11_4 = p11.iterator();
            while (v11_4.hasNext()) {
                java.io.InputStream v4_5 = ((String) v11_4.next());
                if (!android.text.TextUtils.isEmpty(v4_5)) {
                    Thread.sleep(1000);
                    java.io.File v5_4 = new java.io.File(i3.d.a(v4_5, com.yunke.common.utils.m.l(v4_5)));
                    v1_2.put(v4_5, v5_4.getAbsolutePath());
                    if ((!v5_4.exists()) || (v5_4.length() <= 0)) {
                        v5_4.getParentFile().mkdirs();
                        java.io.FileOutputStream v6_9 = v5_4.getParentFile().listFiles();
                        byte[] v7_0 = 0;
                        while ((v6_9 != null) && (v7_0 < v6_9.length)) {
                            if (v6_9[v7_0].getName().startsWith("material_")) {
                                v6_9[v7_0].delete();
                            }
                            v7_0++;
                        }
                        java.io.InputStream v4_7 = ((com.yunke.common.net.g) this.b().create(com.yunke.common.net.g)).downloadFile(v4_5).execute();
                        if ((v4_7 == null) || (v4_7.body() == null)) {
                            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.DowloadMaterialResourceEvent(0, "资源下载失败", p12, 0));
                        } else {
                            java.io.FileOutputStream v6_15 = new java.io.FileOutputStream(v5_4);
                            java.io.InputStream v4_10 = ((okhttp3.ResponseBody) v4_7.body()).byteStream();
                            byte[] v7_3 = new byte[1024];
                            while(true) {
                                int v8_2 = v4_10.read(v7_3);
                                if (v8_2 == -1) {
                                    break;
                                }
                                v6_15.write(v7_3, 0, v8_2);
                            }
                            v6_15.close();
                            v4_10.close();
                            v5_4.getAbsolutePath();
                        }
                    } else {
                        v5_4.getAbsolutePath();
                    }
                } else {
                }
            }
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.DowloadMaterialResourceEvent(1, "", p12, v1_2));
        }
        return;
    }

    private retrofit2.Retrofit b()
    {
        retrofit2.Retrofit$Builder v1_6 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(20, v1_6).readTimeout(20, v1_6).writeTimeout(20, v1_6).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    public static retrofit2.Retrofit c()
    {
        retrofit2.Retrofit$Builder v1_9 = java.util.concurrent.TimeUnit.SECONDS;
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(20, v1_9).readTimeout(20, v1_9).writeTimeout(20, v1_9).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    public static void d(android.content.Context p2, java.util.ArrayList p3, String p4)
    {
        if (com.yunke.common.utils.f0.a(p2, com.yunke.material.ui.MaterialResourceDownloadService.getName())) {
            p2.stopService(new android.content.Intent(p2, com.yunke.material.ui.MaterialResourceDownloadService));
        }
        android.content.Intent v1_0 = new android.content.Intent(p2, com.yunke.material.ui.MaterialResourceDownloadService);
        v1_0.putStringArrayListExtra("extra_urls", p3);
        v1_0.putExtra("extra_task_id", p4);
        p2.startService(v1_0);
        return;
    }

    protected void onHandleIntent(android.content.Intent p6)
    {
        if (p6 != null) {
            String v0_1 = p6.getStringExtra("extra_task_id");
            if (com.yunke.common.utils.w.b()) {
                this.a(p6.getStringArrayListExtra("extra_urls"), v0_1);
            } else {
                org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.DowloadMaterialResourceEvent(-1, "请检查您的网络", v0_1, 0));
                return;
            }
        }
        return;
    }
}
