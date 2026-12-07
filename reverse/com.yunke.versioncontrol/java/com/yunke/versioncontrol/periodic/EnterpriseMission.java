package com.yunke.versioncontrol.periodic;
public class EnterpriseMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final String TAG = "StartEnterpriseMission";
    private android.content.Context mContext;
    private long mLastStartTime;
    int setupID;
    int unSetupID;

    private EnterpriseMission(android.content.Context p3)
    {
        super(p3, 1);
        super.mLastStartTime = -1;
        super.unSetupID = 0;
        super.setupID = 0;
        super.mContext = p3;
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.EnterpriseMission(p1);
    }

    private boolean startEnterprise()
    {
        com.elvishew.xlog.XLog$Log.v("StartEnterpriseMission", "version control StartEnterpriseMission.startEnterprise: start enterprise.");
        com.yunke.versioncontrol.utils.PhoneUtil.startMiuiEnterpriseService();
        com.yunke.versioncontrol.utils.PhoneUtil.startEnterpriseService();
        return 1;
    }

    public boolean doMission()
    {
        return this.startEnterprise();
    }
}
