package com.yunke.versioncontrol.widget.holder;
 class AppHolder$5$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder$5 this$1;

    public AppHolder$5$1(com.yunke.versioncontrol.widget.holder.AppHolder$5 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.activity.AutoUpdateActivity v0_5 = this.this$1.this$0.getRootView().getContext();
        if ((v0_5 == null) || (!(v0_5 instanceof com.yunke.versioncontrol.MainActivity))) {
            if ((v0_5 != null) && ((v0_5 instanceof com.yunke.versioncontrol.activity.AutoUpdateActivity))) {
                ((com.yunke.versioncontrol.activity.AutoUpdateActivity) v0_5).isAllNew();
            }
            return;
        } else {
            ((com.yunke.versioncontrol.MainActivity) v0_5).isAllNew();
            return;
        }
    }
}
