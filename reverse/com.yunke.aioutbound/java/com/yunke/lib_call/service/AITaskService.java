package com.yunke.lib_call.service;
public final class AITaskService extends android.app.Service {
    public static final synthetic int a;

    public AITaskService()
    {
        return;
    }

    public final void a()
    {
        int v0_1 = com.yunke.lib_common.util.AppUtil.INSTANCE.getAppName(this);
        if (v0_1 == 0) {
            v0_1 = "AI";
        }
        android.app.Notification v1_4 = this.getSystemService("notification");
        v1_4.getClass();
        android.app.Notification v1_5 = ((android.app.NotificationManager) v1_4);
        int v2_1 = new android.app.NotificationChannel("channel_ai_task_service", v0_1, 1);
        v2_1.setShowBadge(0);
        v2_1.setLockscreenVisibility(-1);
        v1_5.createNotificationChannel(v2_1);
        android.app.Notification v1_1 = new nu2(this, "channel_ai_task_service");
        v1_1.q.icon = com.yunke.module_call.R$mipmap.ic_app_logo_r;
        v1_1.e = nu2.b(v0_1);
        v1_1.f = nu2.b("AI 任务运行中");
        v1_1.c(2, 1);
        v1_1.c(8, 1);
        v1_1.i = -2;
        android.app.Notification v1_2 = v1_1.a();
        v1_2.getClass();
        if (android.os.Build$VERSION.SDK_INT < 34) {
            this.startForeground(2, v1_2);
            return;
        } else {
            p2.n(this, v1_2);
            return;
        }
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public final void onCreate()
    {
        super.onCreate();
        com.yunke.lib_common.util.LogUtil.w("AITaskService", "AITaskService onCreate");
        this.a();
        if (t75.q != 0) {
            com.yunke.lib_common.util.LogUtil.w("CallStateZombieGuard", "[通话僵尸] 重置嫌疑计时 reason=AITaskService.onCreate");
        }
        t75.q = 0;
        t75.r = 0;
        co0 v4_1 = this.getApplicationContext();
        v4_1.getClass();
        o2.d(v4_1);
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isLogin()) {
            wy3.a.e0();
            co0.c();
        }
        return;
    }

    public final void onDestroy()
    {
        com.yunke.lib_common.util.LogUtil.w("AITaskService", "AITaskService onDestroy（窗口由 OverlayManage 继续持有）");
        wy3.a.f0();
        super.onDestroy();
        return;
    }

    public final int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        int v1_5;
        this.a();
        int v2_1 = this.getApplicationContext();
        v2_1.getClass();
        o2.d(v2_1);
        if (p1 == 0) {
            v1_5 = 0;
        } else {
            v1_5 = p1.getAction();
        }
        if (v1_5 != 0) {
            switch (v1_5.hashCode()) {
                case -644959748:
                    if (v1_5.equals("action_ai_task_show_floating")) {
                        o2.j();
                    }
                    break;
                case 188255078:
                    if (v1_5.equals("action_ai_task_show_window")) {
                        co0 v0_13 = new h2;
                        v0_13(10);
                        o2.i(v0_13);
                        return 1;
                    }
                case 656950704:
                    if (v1_5.equals("action_ai_task_hide_all")) {
                        o2.c();
                        return 1;
                    }
                case 938916764:
                    if (v1_5.equals("action_ai_task_init")) {
                        if (o2.f()) {
                            o2.c();
                            if (o2.n) {
                                co0 v0_5 = new h2;
                                v0_5(7);
                                o2.i(v0_5);
                            }
                        }
                        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isLogin()) {
                            wy3.a.e0();
                            co0.c();
                            return 1;
                        }
                    }
                case 939220622:
                    if (v1_5.equals("action_ai_task_stop")) {
                        wy3.a.f0();
                        o2.h();
                        this.stopForeground(1);
                        this.stopSelf();
                        return 1;
                    }
                default:
            }
        }
        return 1;
    }
}
