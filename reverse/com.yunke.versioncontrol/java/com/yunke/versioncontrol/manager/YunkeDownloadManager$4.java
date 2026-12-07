package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$4 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager this$0;
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$info;

    public YunkeDownloadManager$4(com.yunke.versioncontrol.manager.YunkeDownloadManager p1, com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        this.this$0 = p1;
        this.val$info = p2;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.model.DownloadInfo v2_2 = this.val$info;
        if (v2_2.currentState == 1) {
            if (!com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.containsKey(v2_2.pkg)) {
                com.yunke.versioncontrol.manager.YunkeDownloadManager.access$100(this.this$0, this.val$info);
                return;
            } else {
            }
        }
        StringBuilder v3_1 = new StringBuilder("retry skip pkg:");
        v3_1.append(this.val$info.pkg);
        v3_1.append(" state:");
        v3_1.append(this.val$info.currentState);
        com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v3_1.toString());
        return;
    }
}
