package com.yunke.versioncontrol.periodic;
public class HeartBeatMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final String TAG = "HeartBeatMission";

    private HeartBeatMission(android.content.Context p2)
    {
        super(p2, 4);
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.HeartBeatMission(p1);
    }

    private boolean sendHearBeatBroadcast()
    {
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.periodic.HeartBeatMission.TAG, "sendHearBeatBroadcast: send heart beat.");
        int v0_3 = new android.content.Intent("com.version.control.awake");
        if ((!com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) || (com.yunke.versioncontrol.utils.PhoneUtil.isRoot())) {
            v0_3.setPackage("com.yunke.enterprisep.service");
        } else {
            v0_3.setPackage("com.yunke.enterprisep.miui");
        }
        this.mContext.sendBroadcast(v0_3);
        return 1;
    }

    public boolean doMission()
    {
        return this.sendHearBeatBroadcast();
    }
}
