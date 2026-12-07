package com.yunke.versioncontrol.widget.holder;
 class AppHolder$4 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder this$0;

    public AppHolder$4(com.yunke.versioncontrol.widget.holder.AppHolder p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.widget.holder.AppHolder$4$1(this));
        return;
    }
}
