package com.yunke.versioncontrol.widget.holder;
 class AppHolder$5 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder this$0;

    public AppHolder$5(com.yunke.versioncontrol.widget.holder.AppHolder p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.versioncontrol.widget.holder.AppHolder.access$100(this.this$0) != null) {
            com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(com.yunke.versioncontrol.widget.holder.AppHolder.access$100(this.this$0).pkg);
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$5$1(this));
        }
        return;
    }
}
