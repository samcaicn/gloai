package com.yunke.versioncontrol.database;
 class DBUtil$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$info;

    public DBUtil$1(com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        this.val$info = p1;
        return;
    }

    public void run()
    {
        String v1_0 = com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO;
        if (com.yunke.versioncontrol.database.DBUtil.query(this.val$info, v1_0) != 0) {
            com.yunke.versioncontrol.database.DBUtil.update(this.val$info, v1_0);
            return;
        } else {
            com.yunke.versioncontrol.database.DBUtil.insert(this.val$info, v1_0);
            return;
        }
    }
}
