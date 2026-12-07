package com.yunke.common.module.update;
public class AppUpdateService extends android.app.Service {
    public static final String b = "type_service";
    public static final String c = "type_check_app_version";
    public static final String d = "type_download_app";
    private static final int e = 2000;
    private static final int f = 2001;
    private static final long g;
    private android.os.Handler a;

    static AppUpdateService()
    {
        com.yunke.common.module.update.AppUpdateService.g = com.yunke.common.utils.i0.c.b();
        return;
    }

    public AppUpdateService()
    {
        this.a = new com.yunke.common.module.update.AppUpdateService$a(this, android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a(android.content.Context p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.common.module.update.AppUpdateService);
        v0_1.putExtra("type_service", "type_check_app_version");
        p3.startService(v0_1);
        return;
    }

    static bridge synthetic android.os.Handler b(com.yunke.common.module.update.AppUpdateService p0)
    {
        return p0.a;
    }

    static bridge synthetic void c(com.yunke.common.module.update.AppUpdateService p0)
    {
        p0.g();
        return;
    }

    static bridge synthetic boolean d(com.yunke.common.module.update.AppUpdateService p0)
    {
        return p0.j();
    }

    static bridge synthetic void e(com.yunke.common.module.update.AppUpdateService p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.l(p1);
        return;
    }

    static bridge synthetic long f()
    {
        return com.yunke.common.module.update.AppUpdateService.g;
    }

    private void g()
    {
        com.yunke.common.net.d.E().f(new com.yunke.common.net.request.UpdateAppBody().imei(com.yunke.common.i.d().getPhone()).version(com.yunke.common.utils.y.g(this).a()).platform(com.yunke.common.i.a().b())).enqueue(new com.yunke.common.module.update.AppUpdateService$b(this));
        return;
    }

    private void h()
    {
        return;
    }

    private int i()
    {
        try {
            return this.getPackageManager().getPackageInfo(this.getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private boolean j()
    {
        if ((java.util.Calendar.getInstance().get(11) <= 6) || (!com.yunke.common.utils.h0.b().a(com.yunke.common.utils.i0.b))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void k(android.content.Context p4)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.common.module.update.a(p4), 10000);
        return;
    }

    private void l(com.yunke.common.net.entity.UpdateAppEntity p8)
    {
        androidx.core.app.NotificationCompat$BigTextStyle v0_22 = com.yunke.common.utils.b0.h("CACHE_APP_UPDATE", "");
        if (!android.text.TextUtils.isEmpty(v0_22)) {
            androidx.core.app.NotificationCompat$BigTextStyle v0_2 = ((com.yunke.common.net.entity.UpdateAppEntity) new com.google.gson.Gson().fromJson(v0_22, com.yunke.common.net.entity.UpdateAppEntity));
            android.app.NotificationManager v2_9 = ((com.yunke.common.net.entity.UpdateEntity) v0_2.getData()).isUpdateLater();
            if ((((com.yunke.common.net.entity.UpdateEntity) v0_2.getData()).getVersionCode() == ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getVersionCode()) && ((((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getForce().intValue() != 1) && (v2_9 != null))) {
                ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).setUpdateLater(1);
                com.yunke.common.utils.b0.s("CACHE_APP_UPDATE", new com.google.gson.Gson().toJson(p8));
                return;
            }
        }
        if (((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getForce().intValue() == 1) {
            com.yunke.common.i.c().g();
        }
        androidx.core.app.NotificationCompat$BigTextStyle v0_39;
        com.yunke.common.utils.b0.s("CACHE_APP_UPDATE", new com.google.gson.Gson().toJson(p8));
        String v1_1 = 0;
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getTitle())) {
            v0_39 = 0;
        } else {
            v0_39 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getTitle();
        }
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getDesc())) {
            v1_1 = ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getDesc().replace("<br>", "\n");
        }
        android.app.NotificationManager v2_17 = this.i();
        if ((((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUpdate() != null) && ((((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUpdate().intValue() == 2) && ((v2_17 < ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getVersionCode()) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUrl()))))) {
            android.app.NotificationManager v2_6 = ((android.app.NotificationManager) this.getSystemService("notification"));
            androidx.core.app.NotificationCompat$BigTextStyle v4_6 = new android.content.Intent(this, com.yunke.common.module.update.AppUpdateService);
            v4_6.putExtra("type_service", "type_download_app");
            v4_6.putExtra("url", ((com.yunke.common.net.entity.UpdateEntity) p8.getData()).getUrl());
            v4_6.putExtra("title", v0_39);
            android.app.Notification v8_6 = android.app.PendingIntent.getService(this, 0, v4_6, 134217728);
            v2_6.createNotificationChannel(new android.app.NotificationChannel("channel_update", "app_update", 1));
            android.app.Notification v8_9 = new androidx.core.app.NotificationCompat$Builder(this, "channel_update").setAutoCancel(1).setSmallIcon(com.yunke.enterprise.R$drawable.icon_notification).setContentTitle("发现新版本,点击下载").setContentText(v1_1).setContentIntent(v8_6).setDefaults(3).setWhen(System.currentTimeMillis());
            androidx.core.app.NotificationCompat$BigTextStyle v0_14 = new androidx.core.app.NotificationCompat$BigTextStyle();
            v0_14.setBigContentTitle("发现新版本,点击下载").bigText(v1_1);
            v8_9.setStyle(v0_14);
            v2_6.notify(1, v8_9.build());
        }
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onDestroy()
    {
        this.a.removeCallbacksAndMessages(0);
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        android.os.Message v0_0;
        if (p4 == 0) {
            v0_0 = "";
        } else {
            v0_0 = p4.getStringExtra("type_service");
        }
        v0_0.getClass();
        if (v0_0.equals("type_check_app_version")) {
            this.a.sendEmptyMessage(2000);
        } else {
            if (v0_0.equals("type_download_app")) {
                android.os.Message v0_3 = android.os.Message.obtain();
                v0_3.what = 2001;
                v0_3.setData(p4.getExtras());
                this.a.sendMessage(v0_3);
            } else {
                this.a.sendEmptyMessage(2000);
            }
        }
        return super.onStartCommand(p4, p5, p6);
    }
}
