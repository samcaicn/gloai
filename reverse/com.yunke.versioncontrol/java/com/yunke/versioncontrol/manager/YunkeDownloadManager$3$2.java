package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$3$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager$3 this$1;

    public YunkeDownloadManager$3$2(com.yunke.versioncontrol.manager.YunkeDownloadManager$3 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        if (new java.io.File(this.this$1.val$info.path.concat(java.io.File.separator).concat(this.this$1.val$info.name)).exists()) {
            com.yunke.versioncontrol.manager.ApKInstallManager v0_4 = this.this$1;
            com.yunke.versioncontrol.model.DownloadInfo v1_2 = v0_4.val$info;
            v1_2.currentState = 5;
            v0_4.this$0.clearStallRecord(v1_2.pkg);
            com.yunke.versioncontrol.manager.ApKInstallManager v0_8 = new StringBuilder("下载完毕: ");
            v0_8.append(this.this$1.val$info);
            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_8.toString());
            com.yunke.versioncontrol.manager.ApKInstallManager v0_10 = this.this$1;
            v0_10.this$0.notifyDownloadStateChanged(v0_10.val$info);
            com.yunke.versioncontrol.manager.ApKInstallManager v0_12 = this.this$1;
            v0_12.this$0.cancelTask(v0_12.val$info);
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(this.this$1.val$info);
        }
        return;
    }
}
