package com.yunke.rpa.windows;
public abstract class y0 {
    public static e1.g a;
    public static com.yunke.live.databinding.WindowTaskManualBinding b;
    public static com.yunke.rpa.windows.w0 c;

    public static void a()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.ManualStartLiveWindow$onRecognizeSuccess$1(0), 3, 0);
        return;
    }

    public static void b(android.content.Context p7, com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        if (com.yunke.rpa.windows.y0.a == null) {
            com.yunke.rpa.business.newinteraction.c v1_0 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(p8.getTaskInfo().getLivePlatform());
            com.yunke.rpa.windows.w0 v2_1 = new com.yunke.rpa.windows.w0(p8);
            e1.g v3_0 = p7.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0, "null cannot be cast to non-null type android.app.Application");
            e1.g v3_2 = e1.g.a0(((android.app.Application) v3_0));
            com.yunke.live.databinding.WindowTaskManualBinding v4_2 = com.yunke.live.databinding.WindowTaskManualBinding.inflate(android.view.LayoutInflater.from(p7), 0, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "inflate(...)");
            com.yunke.rpa.windows.y0.b = v4_2;
            v3_2.I(v4_2.getRoot());
            v3_2.S("task_manual_start");
            v3_2.L(48);
            v3_2.N(1);
            v3_2.J();
            v3_2.T(com.android.lib.base.utils.c.a.b(p7));
            Exception v7_2 = v4_2.tvExecuteLogTitle;
            StringBuilder v5_8 = new StringBuilder();
            v5_8.append("请手动开启【");
            v5_8.append(v1_0);
            v5_8.append("】直播");
            v7_2.setText(v5_8.toString());
            v4_2.tvStop.setOnClickListener(new com.yunke.rpa.windows.x0(p8));
            com.yunke.rpa.windows.y0.c = v2_1;
            v2_1.start();
            com.yunke.rpa.windows.y0.a = v3_2;
            Exception v7_4 = p8.getPlatformPackage();
            if (v7_4 == null) {
                v7_4 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p8.getTaskInfo().getLivePlatform());
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
            com.yunke.rpa.business.scripts.custom.b v0_3 = new com.yunke.rpa.business.scripts.custom.b(p8, v7_4);
            com.yunke.rpa.business.d.e = v0_3;
            v0_3.a();
        }
        try {
            Exception v7_7 = com.yunke.rpa.windows.y0.a;
        } catch (Exception v7_8) {
            timber.log.Timber.a.s(v7_8);
            return;
        }
        if (v7_7 != null) {
            v7_7.Y();
        }
        return;
    }

    public static final void c(com.yunke.api.live.model.LiveInfo p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$liveInfo");
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
        timber.log.Timber$a v0_0 = com.yunke.live.YKLiveService.Companion;
        v0_0.getInstance().stopCurrentLive();
        v0_0.getInstance().stopTask(p2);
        String v2_2 = v0_0.getInstance().getMHomeUICallback();
        if (v2_2 != null) {
            v2_2.r();
        }
        String v2_3 = com.yunke.rpa.windows.y0.c;
        if (v2_3 != null) {
            v2_3.cancel();
        }
        com.yunke.rpa.windows.y0.c = 0;
        try {
            String v2_4 = com.yunke.rpa.windows.y0.a;
        } catch (String v2_5) {
            timber.log.Timber.a.s(v2_5);
            e1.g.i("task_manual_start");
            e1.g.E("task_manual_start");
            com.yunke.rpa.windows.y0.a = 0;
            com.yunke.rpa.windows.y0.b = 0;
            return;
        }
        if (v2_4 == null) {
            e1.g.i("task_manual_start");
            e1.g.E("task_manual_start");
            com.yunke.rpa.windows.y0.a = 0;
            com.yunke.rpa.windows.y0.b = 0;
            return;
        } else {
            v2_4.h();
            e1.g.i("task_manual_start");
            e1.g.E("task_manual_start");
            com.yunke.rpa.windows.y0.a = 0;
            com.yunke.rpa.windows.y0.b = 0;
            return;
        }
    }
}
