package com.yunke.versioncontrol.periodic;
public class YunkePeriodicWork extends androidx.work.Worker {
    private static final String TAG = "YunkePeriodicWork";
    private android.content.Context mContext;

    public YunkePeriodicWork(android.content.Context p1, androidx.work.WorkerParameters p2)
    {
        super(p1, p2);
        super.mContext = p1;
        return;
    }

    public static declared_synchronized void doSilentWork(android.content.Context p6)
    {
        StringBuilder v3_2 = com.yunke.versioncontrol.periodic.ConfigSettingMission.hideVersionControlUI(p6);
        String v4 = com.yunke.versioncontrol.periodic.YunkePeriodicWork.TAG;
        StringBuilder v5_1 = new StringBuilder("YunkePeriodicWork hideVersionControlUI:");
        v5_1.append(v3_2);
        com.elvishew.xlog.XLog$Log.v(v4, v5_1.toString());
        com.yunke.versioncontrol.periodic.HeartBeatMission.build(p6).doMission();
        if (!com.yunke.versioncontrol.utils.PhoneUtil.isNetworkAvailable(p6)) {
            com.elvishew.xlog.XLog$Log.e(v4, "没有网络跳过任务执行");
        } else {
            com.yunke.versioncontrol.periodic.MissionManager.getInstance(p6).doMissions();
        }
        try {
            com.yunke.enterprise.service.common.performance.PerformanceManager.collectUsageInfo();
        } catch (String v6_3) {
            StringBuilder v3_1 = new StringBuilder("PerformanceManager error:");
            v3_1.append(v6_3);
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.YunkePeriodicWork.TAG, v3_1.toString());
        }
        return;
    }

    public androidx.work.ListenableWorker$Result doWork()
    {
        com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.logDiagnostics(this.getApplicationContext());
        com.yunke.versioncontrol.periodic.YunkePeriodicWork.doSilentWork(this.getApplicationContext());
        return androidx.work.ListenableWorker$Result.success();
    }
}
