package com.yunke.home;
public final class YKHomeUIService extends com.yunke.api.home.b {
    public static final com.yunke.home.YKHomeUIService$Companion Companion;
    public static final com.yunke.home.YKHomeUIService a;

    static YKHomeUIService()
    {
        com.yunke.home.YKHomeUIService.Companion = new com.yunke.home.YKHomeUIService$Companion(0);
        com.yunke.home.YKHomeUIService.a = com.yunke.home.YKHomeUIService$a.a.a();
        return;
    }

    private YKHomeUIService()
    {
        return;
    }

    public synthetic YKHomeUIService(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.home.YKHomeUIService g()
    {
        return com.yunke.home.YKHomeUIService.a;
    }

    public void a(android.app.Application p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "application");
        com.yunke.home.business.alarm.a.a(p1);
        return;
    }

    public void b(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator v0 = com.yunke.home.business.schedule.MainProcessScheduleCoordinator.a;
        k2.b.a.b(v0);
        v0.e(p2);
        return;
    }

    public void c(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveInfoJson");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.YKHomeUIService$onNotifySaveStartLiveFromLiveProcess$1(p7, 0), 3, 0);
        return;
    }

    public void d(long p7)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.YKHomeUIService$onNotifySaveStopLiveFromLiveProcess$1(p7, 0), 3, 0);
        return;
    }

    public void e(android.content.Context p9, com.yunke.api.live.model.LiveInfo p10)
    {
        int v8_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "liveInfo");
        int v8_2 = com.yunke.home.YKHomeUIService$b.a[p10.getTaskInfo().getLivePlatform().ordinal()];
        if (v8_2 == 1) {
            int v8_3 = new com.yunke.home.data.HomeRepository;
            v8_3();
            v8_5 = v8_3.s().getPackageName();
        } else {
            if (v8_2 == 2) {
                int v8_7 = new com.yunke.home.data.HomeRepository;
                v8_7();
                v8_5 = v8_7.t().getPackageName();
            } else {
                v8_5 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p10.getTaskInfo().getLivePlatform());
            }
        }
        p10.setPlatformPackage(v8_5);
        p10.setComponents(p10.syncContentToComponents());
        android.content.Intent v0_3 = com.yunke.base.utils.JsonUtils.a.d(p10.getComponents());
        String v1_2 = new StringBuilder();
        v1_2.append("toLiveChecker:");
        v1_2.append(v0_3);
        String v1_4 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v1_4);
        int v8_15 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(p9.getApplicationContext());
        android.content.Intent v0_6 = new android.content.Intent("com.yunke.home.action.SAVE_AND_EXIT_FOR_TIMER_TASK");
        v0_6.putExtra("live_info", p10);
        v8_15.sendBroadcast(v0_6);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.home.YKHomeUIService$toLiveChecker$2(p9, p10, 0), 3, 0);
        return;
    }

    public void f(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.MainActivity);
        v1_1.addFlags(268435456);
        v1_1.addFlags(32768);
        p2.startActivity(v1_1);
        return;
    }

    public final void h(boolean p1)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().setPrepareState(p1);
        return;
    }
}
