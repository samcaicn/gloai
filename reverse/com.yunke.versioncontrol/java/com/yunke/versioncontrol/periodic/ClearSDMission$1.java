package com.yunke.versioncontrol.periodic;
 class ClearSDMission$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.periodic.ClearSDMission this$0;

    public ClearSDMission$1(com.yunke.versioncontrol.periodic.ClearSDMission p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.periodic.ClearSDMission.forceDeleteFolder();
        com.yunke.versioncontrol.periodic.ClearSDMission.access$000(this.this$0);
        return;
    }
}
