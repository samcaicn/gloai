package com.yunke.versioncontrol.widget.holder;
 class AppHolder$3 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder this$0;

    public AppHolder$3(com.yunke.versioncontrol.widget.holder.AppHolder p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().reconcileStuckInstallStates();
        return;
    }
}
