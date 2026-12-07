package com.yunke.home.business.schedule;
final class MainProcessScheduleCoordinator$init$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$1 INSTANCE;

    static MainProcessScheduleCoordinator$init$1()
    {
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$1.INSTANCE = new com.yunke.home.business.schedule.MainProcessScheduleCoordinator$init$1();
        return;
    }

    public MainProcessScheduleCoordinator$init$1()
    {
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
