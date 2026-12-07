package com.yunke.versioncontrol.receiver;
 class VersionReceiver$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.receiver.VersionReceiver this$0;
    final synthetic android.content.Intent val$intent;
    final synthetic String val$packageName;

    public VersionReceiver$1(com.yunke.versioncontrol.receiver.VersionReceiver p1, String p2, android.content.Intent p3)
    {
        this.this$0 = p1;
        this.val$packageName = p2;
        this.val$intent = p3;
        return;
    }

    public void run()
    {
        try {
            String v0_0 = this.val$packageName;
            String v0_6 = v0_0.substring((v0_0.lastIndexOf(58) + 1));
            com.yunke.versioncontrol.database.DBUtil.delete(v0_6, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP);
            com.yunke.versioncontrol.database.DBUtil.delete(v0_6, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO);
            String v0_2 = this.val$intent.getData();
        } catch (String v0_3) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.receiver.VersionReceiver.access$000(), v0_3.toString());
            return;
        }
        if (v0_2 == null) {
            return;
        } else {
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().onPackageDeleted(v0_2.getSchemeSpecificPart());
            return;
        }
    }
}
