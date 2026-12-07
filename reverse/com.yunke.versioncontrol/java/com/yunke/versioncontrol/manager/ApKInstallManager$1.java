package com.yunke.versioncontrol.manager;
 class ApKInstallManager$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.ApKInstallManager this$0;
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$downloadInfo;

    public ApKInstallManager$1(com.yunke.versioncontrol.manager.ApKInstallManager p1, com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        this.this$0 = p1;
        this.val$downloadInfo = p2;
        return;
    }

    public void run()
    {
        String v1_12 = com.yunke.versioncontrol.manager.ApKInstallManager.access$000();
        int v2_3 = new StringBuilder();
        v2_3.append(this.val$downloadInfo.pkg);
        v2_3.append(" downloadInfo.apkType : ");
        v2_3.append(this.val$downloadInfo.apkType);
        com.elvishew.xlog.XLog$Log.d(v1_12, v2_3.toString());
        if ((!android.text.TextUtils.isEmpty(this.val$downloadInfo.pkg)) && (this.val$downloadInfo.pkg.equals("com.yunke.aioutbound"))) {
            try {
                String v4_4;
                String v6_0 = 0;
                String v1_18 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.aioutbound.upgrade.guard"), "can_silent_upgrade", 0, 0);
            } catch (Exception v0_7) {
                v4_4 = 1;
                String v1_19 = com.yunke.versioncontrol.manager.ApKInstallManager.access$000();
                StringBuilder v5_3 = new StringBuilder("com.yunke.aioutbound error:");
                v5_3.append(v0_7.toString());
                com.elvishew.xlog.XLog$Log.e(v1_19, v5_3.toString());
                if (v4_4 == null) {
                    com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.ApKInstallManager.access$000(), "com.yunke.aioutbound not allowed!!!");
                    return;
                }
            }
            if ((v1_18 == null) || (!v1_18.getBoolean("allowed"))) {
                v4_4 = 0;
            } else {
                v4_4 = 1;
            }
            if (v1_18 != null) {
                v6_0 = v1_18.getString("reason");
            }
            String v1_20 = com.yunke.versioncontrol.manager.ApKInstallManager.access$000();
            StringBuilder v5_5 = new StringBuilder("com.yunke.aioutbound reason:");
            v5_5.append(v6_0);
            com.elvishew.xlog.XLog$Log.e(v1_20, v5_5.toString());
        }
        if ((android.text.TextUtils.isEmpty(this.val$downloadInfo.path)) || (android.text.TextUtils.isEmpty(this.val$downloadInfo.name))) {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.ApKInstallManager.access$000(), "downloadInfo.path null");
            com.yunke.versioncontrol.download.DownUtil.increaseFailCount(this.val$downloadInfo);
            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(this.val$downloadInfo, 1);
            return;
        } else {
            Exception v0_1 = this.val$downloadInfo.path.concat(java.io.File.separator).concat(this.val$downloadInfo.name);
            String v1_3 = new java.io.File(v0_1);
            if ((v1_3.isFile()) && (v1_3.exists())) {
                com.yunke.versioncontrol.manager.ApKInstallManager.access$100(this.this$0, this.val$downloadInfo);
                return;
            } else {
                String v1_6 = com.yunke.versioncontrol.manager.ApKInstallManager.access$000();
                StringBuilder v3_4 = new StringBuilder("checkMD5Apk filePath:");
                v3_4.append(v0_1);
                v3_4.append(" not exists");
                com.elvishew.xlog.XLog$Log.d(v1_6, v3_4.toString());
                Exception v0_5 = this.val$downloadInfo;
                v0_5.currentState = 0;
                this.this$0.notifyInstallResult(v0_5);
                return;
            }
        }
    }
}
