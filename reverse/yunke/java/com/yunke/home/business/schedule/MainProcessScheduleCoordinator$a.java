package com.yunke.home.business.schedule;
public final class MainProcessScheduleCoordinator$a extends android.content.BroadcastReceiver {

    public MainProcessScheduleCoordinator$a()
    {
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.v("MainProcessSchedule").k("REFRESH_REMOTE_TASK received", v1_2);
        com.yunke.home.business.schedule.MainProcessScheduleCoordinator.a.b();
        return;
    }
}
