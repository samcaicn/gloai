package com.yunke.helper;
public class WindowCheckService extends android.app.Service {
    private static final String c = "extra_command";
    private static final String d = "command_start";
    private static final String e = "command_stop";
    private static final int f = 1;
    private android.os.Handler a;
    private boolean b;

    public WindowCheckService()
    {
        return;
    }

    static bridge synthetic boolean a(com.yunke.helper.WindowCheckService p0)
    {
        return p0.b;
    }

    static bridge synthetic android.os.Handler b(com.yunke.helper.WindowCheckService p0)
    {
        return p0.a;
    }

    static bridge synthetic void c(com.yunke.helper.WindowCheckService p0)
    {
        p0.d();
        return;
    }

    private void d()
    {
        android.os.Handler v0_4;
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            v0_4 = 0;
        } else {
            v0_4 = com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI");
            if (v0_4 == null) {
                this.b = 0;
                this.a.removeMessages(1);
                return;
            }
        }
        if ((!com.yunke.common.net.PrivateDomainAddress.a.b()) && (v0_4 != null)) {
            this.b = 0;
            this.a.removeMessages(1);
        }
        return;
    }

    public static void e(android.content.Context p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.WindowCheckService);
        v0_1.putExtra("extra_command", "command_start");
        p3.startService(v0_1);
        return;
    }

    public static void f(android.content.Context p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.WindowCheckService);
        v0_1.putExtra("extra_command", "command_stop");
        p3.startService(v0_1);
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.b = 0;
        this.a = new android.os.Handler(android.os.Looper.getMainLooper(), new com.yunke.helper.WindowCheckService$a(this));
        return;
    }

    public void onDestroy()
    {
        android.os.Handler v0 = this.a;
        if (v0 != null) {
            v0.removeMessages(1);
        }
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        if ((p4 != 0) && (p4.getExtras() != null)) {
            android.os.Handler v0_8 = p4.getExtras().getString("extra_command", "");
            v0_8.getClass();
            if (v0_8.equals("command_start")) {
                if (!this.b) {
                    this.b = 1;
                    this.a.removeMessages(1);
                    this.a.sendEmptyMessage(1);
                }
            } else {
                if (v0_8.equals("command_stop")) {
                    this.b = 0;
                    this.a.removeMessages(1);
                }
            }
        }
        return super.onStartCommand(p4, p5, p6);
    }
}
