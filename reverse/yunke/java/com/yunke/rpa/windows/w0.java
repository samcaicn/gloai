package com.yunke.rpa.windows;
public final class w0 extends android.os.CountDownTimer {
    public final synthetic com.yunke.api.live.model.LiveInfo a;

    public w0(com.yunke.api.live.model.LiveInfo p5)
    {
        this.a = p5;
        super(300000, 1000);
        return;
    }

    public final void onFinish()
    {
        Object[] v0_0 = com.yunke.rpa.windows.y0.c;
        if (v0_0 != null) {
            v0_0.cancel();
        }
        com.yunke.rpa.windows.y0.c = 0;
        try {
            String v1_3 = com.yunke.rpa.windows.y0.a;
        } catch (String v1_4) {
            timber.log.Timber.a.s(v1_4);
            e1.g.i("task_manual_start");
            e1.g.E("task_manual_start");
            com.yunke.rpa.windows.y0.a = 0;
            com.yunke.rpa.windows.y0.b = 0;
            String v1_1 = this.a;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
            Object[] v0_3 = com.yunke.live.YKLiveService.Companion;
            v0_3.getInstance().stopCurrentLive();
            v0_3.getInstance().stopTask(v1_1);
            Object[] v0_6 = v0_3.getInstance().getMHomeUICallback();
            if (v0_6 != null) {
                v0_6.r();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this.a, "liveInfo");
            Object[] v0_8 = new Object[0];
            timber.log.Timber.a.k("手动开播失败", v0_8);
            return;
        }
        if (v1_3 == null) {
        } else {
            v1_3.h();
        }
    }

    public final void onTick(long p3)
    {
        int v2_1;
        int v2_0 = com.yunke.rpa.windows.y0.b;
        if (v2_0 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.tvExecuteTimer;
        }
        if (v2_1 != 0) {
            v2_1.setText(String.valueOf((p3 / ((long) 1000))));
            return;
        } else {
            return;
        }
    }
}
