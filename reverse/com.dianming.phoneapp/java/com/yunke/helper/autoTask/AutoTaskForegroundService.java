package com.yunke.helper.autoTask;
public final class AutoTaskForegroundService extends android.app.Service {
    public static final com.yunke.helper.autoTask.AutoTaskForegroundService$Companion a = None;
    public static final int b = 0;
    private static final String c = "auto_task_channel";
    private static final int d = 1001;
    private static final String e = "extra_target_intent";

    static AutoTaskForegroundService()
    {
        com.yunke.helper.autoTask.AutoTaskForegroundService.a = new com.yunke.helper.autoTask.AutoTaskForegroundService$Companion(0);
        return;
    }

    public AutoTaskForegroundService()
    {
        return;
    }

    public static synthetic void a(com.yunke.helper.autoTask.AutoTaskForegroundService p0, android.content.Intent p1)
    {
        com.yunke.helper.autoTask.AutoTaskForegroundService.c(p0, p1);
        return;
    }

    private final void b()
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel("auto_task_channel", "自动任务前台服务", 1);
        android.app.NotificationManager v1_3 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if (v1_3 != null) {
            v1_3.createNotificationChannel(v0_1);
        }
        return;
    }

    private static final void c(com.yunke.helper.autoTask.AutoTaskForegroundService p3, android.content.Intent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        try {
            com.yunke.util.j.c("AutoTaskForegroundService", "准备从前台服务启动Activity");
            p3.startActivity(p4);
            com.yunke.util.j.c("AutoTaskForegroundService", "从前台服务启动Activity成功");
        } catch (String v4_5) {
            String v4_1 = v4_5.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("从前台服务启动Activity失败: ");
            v1_2.append(v4_1);
            com.yunke.util.j.c("AutoTaskForegroundService", v1_2.toString());
        }
        com.yunke.util.j.c("AutoTaskForegroundService", "前台服务即将停止");
        p3.stopSelf();
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        try {
            com.yunke.util.j.c("AutoTaskForegroundService", "onCreate - 创建前台服务");
            this.b();
            String v1_5 = new androidx.core.app.NotificationCompat$Builder(this, "auto_task_channel").setContentTitle("任务启动中").setContentText("正在准备启动任务页面").setSmallIcon(2131232379).setPriority(1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "Builder(this, CHANNEL_ID…\n                .build()");
            this.startForeground(1001, v1_5);
            com.yunke.util.j.c("AutoTaskForegroundService", "onCreate - 前台服务创建成功");
            return;
        } catch (String v1_7) {
            String v1_8 = v1_7.getMessage();
            StringBuilder v2_6 = new StringBuilder();
            v2_6.append("onCreate - 创建前台服务失败: ");
            v2_6.append(v1_8);
            com.yunke.util.j.c("AutoTaskForegroundService", v2_6.toString());
            return;
        }
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.stopForeground(1);
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        String v4_4;
        com.yunke.util.j.c("AutoTaskForegroundService", "onStartCommand - 收到启动命令");
        if (p4 == null) {
            v4_4 = 0;
        } else {
            v4_4 = ((android.content.Intent) p4.getParcelableExtra("extra_target_intent"));
        }
        if (v4_4 == null) {
            com.yunke.util.j.c("AutoTaskForegroundService", "onStartCommand - 未获取到目标Intent，停止服务");
            this.stopSelf();
            return 2;
        } else {
            android.os.Handler v6_1 = v4_4.getComponent();
            com.yunke.helper.autoTask.f v0_1 = new StringBuilder();
            v0_1.append("onStartCommand - 获取到目标Intent: ");
            v0_1.append(v6_1);
            com.yunke.util.j.c("AutoTaskForegroundService", v0_1.toString());
            v4_4.addFlags(268435456);
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.autoTask.f(this, v4_4), 1500);
            return 2;
        }
    }
}
