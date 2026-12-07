package com.yunke.versioncontrol.widget.holder;
 class RecommendAppHolder$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.RecommendAppHolder$1 this$1;

    public RecommendAppHolder$1$1(com.yunke.versioncontrol.widget.holder.RecommendAppHolder$1 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.VersionManager.loadInstalledApkVersionCode(com.yunke.versioncontrol.widget.holder.RecommendAppHolder.access$000(this.this$1.this$0).pkg);
        com.yunke.versioncontrol.widget.holder.RecommendAppHolder v0_5 = this.this$1.this$0;
        com.yunke.versioncontrol.widget.holder.RecommendAppHolder.access$100(v0_5, com.yunke.versioncontrol.widget.holder.RecommendAppHolder.access$000(v0_5));
        return;
    }
}
