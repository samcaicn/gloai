package com.yunke.remotecontrol;
public final class RemoteControlService extends android.app.Service {
    public com.yunke.remotecontrol.f a;
    public com.yunke.remotecontrol.d b;
    public boolean c;

    public RemoteControlService()
    {
        return;
    }

    public final void a()
    {
        if (this.c) {
            String v2_2 = this.a;
            if (v2_2 != null) {
                v2_2.g();
            }
            this.c = 0;
            Object[] v3 = new Object[0];
            timber.log.Timber.a.v("RemoteControlService").k("视频捕获已停止", v3);
            return;
        } else {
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
        timber.log.Timber$b v0_0 = timber.log.Timber.a;
        Object[] v4_10 = new Object[0];
        v0_0.v("RemoteControlService").k("RemoteControlService 创建", v4_10);
        com.yunke.remotecontrol.e.a(this);
        this.b = new com.yunke.remotecontrol.d();
        String v2_7 = kotlin.f.a(Integer.valueOf(((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()), Integer.valueOf(((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()));
        Object[] v4_7 = ((Number) v2_7.component1()).intValue();
        String v2_11 = ((Number) v2_7.component2()).intValue();
        com.yunke.remotecontrol.f v5_1 = new com.yunke.remotecontrol.f();
        if (v5_1.d(this, (v4_7 / 2), (v2_11 / 2), new com.yunke.remotecontrol.RemoteControlService$initComponents$1$success$1(this))) {
            Object[] v4_9 = new Object[0];
            v0_0.v("RemoteControlService").k("组件初始化完成", v4_9);
            com.yunke.remotecontrol.c.d(1);
        } else {
            Object[] v4_11 = new Object[0];
            v0_0.v("RemoteControlService").d("编码器初始化失败", v4_11);
            com.yunke.remotecontrol.c.d(0);
        }
        this.a = v5_1;
        return;
    }

    public final void onDestroy()
    {
        Exception v0_0 = timber.log.Timber.a;
        Object[] v4_2 = new Object[0];
        v0_0.v("RemoteControlService").k("RemoteControlService 销毁", v4_2);
        this.a();
        Object[] v2_7 = this.a;
        if (v2_7 != null) {
            v2_7.e();
        }
        this.a = 0;
        this.b = 0;
        Object[] v4_1 = new Object[0];
        v0_0.v("RemoteControlService").k("组件资源已释放", v4_1);
        com.yunke.remotecontrol.c.d(0);
        try {
            androidx.core.app.ServiceCompat.stopForeground(this, 1);
        } catch (Exception v0_4) {
            Object[] v2_6 = new Object[0];
            timber.log.Timber.a.v("RemoteControlService").t(v0_4, "stopForeground 失败", v2_6);
        }
        super.onDestroy();
        return;
    }

    public final int onStartCommand(android.content.Intent p6, int p7, int p8)
    {
        int v2_2;
        String v7_0 = timber.log.Timber.a;
        Object[] v0_2 = v7_0.v("RemoteControlService");
        String v1 = 0;
        if (p6 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = p6.getAction();
        }
        int v3_0 = new StringBuilder();
        v3_0.append("onStartCommand: ");
        v3_0.append(v2_2);
        Object[] v4_1 = new Object[0];
        v0_2.k(v3_0.toString(), v4_1);
        if (p6 != 0) {
            v1 = p6.getAction();
        }
        if (v1 != null) {
            Object[] v0_0 = v1.hashCode();
            if (v0_0 == -1321684887) {
                if (v1.equals("start_capture")) {
                    if (!this.c) {
                        Object[] v0_6;
                        Object[] v0_5 = this.a;
                        if (v0_5 == null) {
                            v0_6 = 0;
                        } else {
                            v0_6 = v0_5.f();
                        }
                        if (v0_6 != null) {
                            this.c = 1;
                            Object[] v0_7 = new Object[0];
                            v7_0.v("RemoteControlService").k("视频捕获启动成功", v0_7);
                        } else {
                            Object[] v0_8 = new Object[0];
                            v7_0.v("RemoteControlService").d("启动编码器失败", v0_8);
                        }
                    } else {
                        String v7_5 = new Object[0];
                        v7_0.v("RemoteControlService").r("视频捕获已在进行中", v7_5);
                    }
                }
            } else {
                if ((v0_0 == 1672893449) && (v1.equals("stop_capture"))) {
                    this.a();
                }
            }
        }
        return 1;
    }
}
