package com.yunke.versioncontrol.periodic;
public class MissionManager {
    public static final long MISSION_INTERVAL_MS = 900000;
    private static final String TAG = "MissionManager";
    private static volatile com.yunke.versioncontrol.periodic.MissionManager mInstance;
    private android.content.Context mContext;
    private final java.util.Map mMissions;

    private MissionManager(android.content.Context p2)
    {
        this.mContext = 0;
        this.mMissions = new java.util.LinkedHashMap();
        this.mContext = p2;
        return;
    }

    public static com.yunke.versioncontrol.periodic.MissionManager getInstance(android.content.Context p2)
    {
        if (com.yunke.versioncontrol.periodic.MissionManager.mInstance == null) {
            if (com.yunke.versioncontrol.periodic.MissionManager.mInstance == null) {
                com.yunke.versioncontrol.periodic.MissionManager.mInstance = new com.yunke.versioncontrol.periodic.MissionManager(p2);
            }
        }
        return com.yunke.versioncontrol.periodic.MissionManager.mInstance;
    }

    public void addMission(com.yunke.versioncontrol.periodic.Mission p3)
    {
        this.mMissions.put(Integer.valueOf(p3.getType()), p3);
        return;
    }

    public declared_synchronized androidx.work.ListenableWorker$Result doMissions()
    {
        String v1_0 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
        if ((v1_0 == null) || ((System.currentTimeMillis() - v1_0.getLong("last_execution_time", 0)) >= 900000)) {
            try {
                if (android.text.TextUtils.isEmpty(com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL)) {
                    com.yunke.versioncontrol.utils.Constants.requestDomainByIMEI(0, 0);
                }
            } catch (String v1_5) {
                String v3_1 = new StringBuilder("version control MissionManager : requestDomainByIMEI error:");
                v3_1.append(v1_5.getMessage());
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.MissionManager.TAG, v3_1.toString());
            }
            this.initMissions();
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.MissionManager.TAG, "version control MissionManager : do work.");
            androidx.work.ListenableWorker$Result v0_6 = this.mMissions.values().iterator();
            while (v0_6.hasNext()) {
                String v1_11 = ((com.yunke.versioncontrol.periodic.Mission) v0_6.next());
                try {
                    v1_11.doMission();
                } catch (Exception v2_3) {
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("version control MissionManager : mission ");
                    v4_1.append(v1_11.getType());
                    v4_1.append(" error:");
                    v4_1.append(v2_3.getMessage());
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.periodic.MissionManager.TAG, v4_1.toString());
                }
            }
            androidx.work.ListenableWorker$Result v0_7 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
            if (v0_7 != null) {
                v0_7.putLong("last_execution_time", System.currentTimeMillis());
            }
            return androidx.work.ListenableWorker$Result.success();
        } else {
            com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.MissionManager.TAG, "version control MissionManager : do work. return");
            return androidx.work.ListenableWorker$Result.success();
        }
    }

    public void initMissions()
    {
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.MissionManager.TAG, "version control MissionManager.initPeridicWorkMissions: start enterprise service.");
        this.addMission(com.yunke.versioncontrol.periodic.EnterpriseMission.build(this.mContext));
        this.addMission(com.yunke.versioncontrol.periodic.ClearSDMission.build(this.mContext));
        this.addMission(com.yunke.versioncontrol.periodic.AppMission.build(this.mContext));
        this.addMission(com.yunke.versioncontrol.periodic.ThirdAppMission.build(this.mContext));
        return;
    }
}
