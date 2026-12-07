package com.yunke.rpa.windows;
public final class b extends android.os.CountDownTimer {
    public final synthetic com.yunke.api.live.model.LiveInfo a;

    public b(com.yunke.api.live.model.LiveInfo p5)
    {
        this.a = p5;
        super(10000, 1000);
        return;
    }

    public final void onFinish()
    {
        com.yunke.live.YKLiveService$Companion v0_0 = com.yunke.rpa.windows.f.b;
        if (v0_0 != null) {
            com.yunke.live.YKLiveService$Companion v0_1 = v0_0.tvSuspendCancel;
            if (v0_1 != null) {
                x.c.e(v0_1);
            }
        }
        com.yunke.live.YKLiveService$Companion v0_5 = com.yunke.rpa.windows.f.c;
        if (v0_5 != null) {
            v0_5.cancel();
        }
        com.yunke.rpa.windows.f.c = 0;
        com.yunke.live.YKLiveService v1_0 = com.yunke.rpa.windows.f.a;
        if (v1_0 != null) {
            v1_0.h();
        }
        e1.g.i("task_execute_suspend");
        e1.g.E("task_execute_suspend");
        com.yunke.rpa.windows.f.a = 0;
        com.yunke.rpa.windows.f.b = 0;
        k3.a v2_1 = this.a;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
        com.yunke.live.YKLiveService$Companion v0_4 = com.yunke.live.YKLiveService.Companion;
        v0_4.getInstance().stopCurrentLive();
        v0_4.getInstance().stopTask(v2_1);
        k3.a v2_3 = v0_4.getInstance().getMHomeUICallback();
        if (v2_3 != null) {
            v2_3.r();
        }
        return;
    }

    public final void onTick(long p3)
    {
        int v2_1;
        int v2_0 = com.yunke.rpa.windows.f.b;
        if (v2_0 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.tvSuspendCancel;
        }
        if (v2_1 != 0) {
            String v3_3 = (p3 / ((long) 1000));
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("结束任务(");
            v0_3.append(v3_3);
            v0_3.append("s)");
            v2_1.setText(v0_3.toString());
            return;
        } else {
            return;
        }
    }
}
