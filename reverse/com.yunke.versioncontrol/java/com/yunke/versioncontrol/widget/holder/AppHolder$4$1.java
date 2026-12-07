package com.yunke.versioncontrol.widget.holder;
 class AppHolder$4$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder$4 this$1;

    public AppHolder$4$1(com.yunke.versioncontrol.widget.holder.AppHolder$4 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(com.yunke.versioncontrol.widget.holder.AppHolder.access$100(this.this$1.this$0).pkg);
        com.yunke.versioncontrol.widget.holder.AppHolder v0_5 = this.this$1.this$0;
        com.yunke.versioncontrol.widget.holder.AppHolder.access$200(v0_5, com.yunke.versioncontrol.widget.holder.AppHolder.access$100(v0_5));
        return;
    }
}
