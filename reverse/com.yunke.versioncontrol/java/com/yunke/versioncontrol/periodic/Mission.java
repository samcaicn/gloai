package com.yunke.versioncontrol.periodic;
public abstract class Mission {
    static final int PERIDIC_MISSION_CLEAR_SD = 7;
    static final int PERIDIC_MISSION_CONFIG_SETTING = 3;
    public static final int PERIDIC_MISSION_DONE = 2;
    public static final int PERIDIC_MISSION_REDO = 3;
    static final int PERIDIC_MISSION_SEND_HART_BEAT = 4;
    static final int PERIDIC_MISSION_START_ENTERPRISE = 1;
    public static final int PERIDIC_MISSION_UNDO = 1;
    static final int PERIDIC_MISSION_UNINSTALL_YUNKE_HAMAL = 6;
    public static final int PERIDIC_MISSION_UPGRADE_APP = 2;
    public static final int PERIDIC_MISSION_UPGRADE_APP_THIRD = 5;
    private static final String TAG = "Mission";
    protected android.content.Context mContext;
    private int mStatus;
    private int mType;

    public Mission(android.content.Context p2, int p3)
    {
        this.mStatus = 1;
        this.mType = p3;
        this.mContext = p2;
        return;
    }

    public abstract boolean doMission();

    public int getStatus()
    {
        return this.mStatus;
    }

    public int getType()
    {
        return this.mType;
    }

    public void setmStatus(int p1)
    {
        this.mStatus = p1;
        return;
    }
}
