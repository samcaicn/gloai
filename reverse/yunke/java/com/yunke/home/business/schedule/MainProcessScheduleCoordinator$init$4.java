package com.yunke.home.business.schedule;
final class MainProcessScheduleCoordinator$init$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic android.app.Application $application;

    public MainProcessScheduleCoordinator$init$4(android.app.Application p1)
    {
        this.$application = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.live.model.LiveInfo) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity.Companion.start(this.$application, p2);
        return;
    }
}
