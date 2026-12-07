package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$5 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager this$0;
    final synthetic boolean val$delete;
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$downloadInfo;

    public YunkeDownloadManager$5(com.yunke.versioncontrol.manager.YunkeDownloadManager p1, com.yunke.versioncontrol.model.DownloadInfo p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$downloadInfo = p2;
        this.val$delete = p3;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(this.val$downloadInfo);
        this.this$0.clearStallRecord(this.val$downloadInfo.pkg);
        if ((!android.text.TextUtils.isEmpty(this.val$downloadInfo.path)) && ((!android.text.TextUtils.isEmpty(this.val$downloadInfo.name)) && (this.val$delete))) {
            com.yunke.versioncontrol.utils.FileUtils.deleteFile(this.val$downloadInfo.path.concat(java.io.File.separator).concat(this.val$downloadInfo.name));
        }
        com.yunke.versioncontrol.database.DBUtil.delete(this.val$downloadInfo.pkg, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
        return;
    }
}
