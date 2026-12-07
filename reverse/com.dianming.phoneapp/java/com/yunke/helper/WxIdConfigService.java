package com.yunke.helper;
public class WxIdConfigService extends android.app.Service {
    private static final long b;
    private final android.os.Handler a;

    static WxIdConfigService()
    {
        com.yunke.helper.WxIdConfigService.b = com.yunke.common.utils.i0.c.b();
        return;
    }

    public WxIdConfigService()
    {
        this.a = new com.yunke.helper.WxIdConfigService$a(this, android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a(android.content.Context p2)
    {
        p2.startService(new android.content.Intent(p2, com.yunke.helper.WxIdConfigService));
        return;
    }

    public static synthetic void b(com.yunke.helper.WxIdConfigService p4, com.yunke.common.net.entity.UpdateAppEntity p5, java.io.File p6, String p7)
    {
        p4.getClass();
        try {
            boolean v5_1 = com.yunke.common.net.d.with().downloadFile(((com.yunke.common.net.entity.UpdateEntity) p5.getData()).getUrl()).execute();
        } catch (Exception) {
            return;
        }
        if ((!v5_1) || (v5_1.body() == null)) {
            return;
        } else {
            String v0_2 = new java.io.FileOutputStream(p6);
            boolean v5_4 = ((okhttp3.ResponseBody) v5_1.body()).byteStream();
            byte[] v1_1 = new byte[1024];
            while(true) {
                int v2 = v5_4.read(v1_1);
                if (v2 == -1) {
                    break;
                }
                v0_2.write(v1_1, 0, v2);
            }
            v0_2.close();
            v5_4.close();
            p6.getAbsolutePath();
            boolean v5_6 = com.yunke.helper.util.g.D(p4).replace(".", "");
            if (com.yunke.helper.task.TaskId.get().mCurrentId != -1) {
                return;
            } else {
                if (android.text.TextUtils.isEmpty(v5_6)) {
                    return;
                } else {
                    if (!p7.contains(v5_6)) {
                        return;
                    } else {
                        com.yunke.helper.util.g.U(p4);
                        return;
                    }
                }
            }
        }
    }

    static bridge synthetic android.os.Handler c(com.yunke.helper.WxIdConfigService p0)
    {
        return p0.a;
    }

    static bridge synthetic void d(com.yunke.helper.WxIdConfigService p0)
    {
        p0.g();
        return;
    }

    static bridge synthetic void e(com.yunke.helper.WxIdConfigService p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.h(p1);
        return;
    }

    static bridge synthetic long f()
    {
        return com.yunke.helper.WxIdConfigService.b;
    }

    private void g()
    {
        com.yunke.common.net.d.with().f(new com.yunke.common.net.request.UpdateAppBody().imei(com.yunke.common.utils.y.g(this).e()).version("").platform(33)).enqueue(new com.yunke.helper.WxIdConfigService$b(this));
        return;
    }

    private void h(com.yunke.common.net.entity.UpdateAppEntity p6)
    {
        String v0_2 = ((com.yunke.common.net.entity.UpdateEntity) p6.getData()).getDesc();
        try {
            java.io.File v1_0 = this.getResources().getAssets().list("");
        } catch (Exception) {
            return;
        }
        if (v1_0 != null) {
            int v3_0 = 0;
            while (v3_0 < v1_0.length) {
                if (!v1_0[v3_0].equals(v0_2)) {
                    v3_0++;
                } else {
                    return;
                }
            }
        }
        com.yunke.common.thread.c v2_2 = new StringBuilder();
        v2_2.append(this.getCacheDir().getAbsolutePath());
        v2_2.append("/wxconfig/");
        v2_2.append(v0_2);
        java.io.File v1_2 = new java.io.File(v2_2.toString());
        if (!v1_2.exists()) {
            v1_2.getParentFile().mkdirs();
            com.yunke.helper.w0.a().c(new com.yunke.helper.z0(this, p6, v1_2, v0_2));
            return;
        } else {
            return;
        }
    }

    public static void i(android.content.Context p2)
    {
        p2.startService(new android.content.Intent(p2, com.yunke.helper.WxIdConfigService));
        return;
    }

    public static void j(android.content.Context p4)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.a1(p4), 5000);
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public int onStartCommand(android.content.Intent p3, int p4, int p5)
    {
        this.a.sendEmptyMessage(0);
        return super.onStartCommand(p3, p4, p5);
    }
}
