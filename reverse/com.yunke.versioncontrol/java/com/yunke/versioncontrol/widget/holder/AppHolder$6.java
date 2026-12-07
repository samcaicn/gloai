package com.yunke.versioncontrol.widget.holder;
 class AppHolder$6 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.AppHolder this$0;

    public AppHolder$6(com.yunke.versioncontrol.widget.holder.AppHolder p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            com.yunke.versioncontrol.widget.holder.AppHolder.access$300(this.this$0);
            return;
        } catch (Exception v0_1) {
            com.elvishew.xlog.XLog$Log.e("AppHolder", "Error in onDownloadStateChanged", v0_1);
            return;
        }
    }
}
