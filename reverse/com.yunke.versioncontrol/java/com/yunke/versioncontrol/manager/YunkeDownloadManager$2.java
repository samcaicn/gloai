package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager this$0;
    final synthetic com.yunke.versioncontrol.model.DownloadInfo val$info;

    public YunkeDownloadManager$2(com.yunke.versioncontrol.manager.YunkeDownloadManager p1, com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        this.this$0 = p1;
        this.val$info = p2;
        return;
    }

    public void run()
    {
        if (!com.yunke.versioncontrol.manager.YunkeDownloadManager.mDownloadTaskMap.containsKey(this.val$info.pkg)) {
            com.yunke.versioncontrol.manager.YunkeDownloadManager.access$000(this.this$0).remove(this.val$info.pkg);
            this.this$0.clearStallRecord(this.val$info.pkg);
            this.val$info.path = com.yunke.versioncontrol.utils.FileUtils.getFilePath();
            com.yunke.versioncontrol.manager.ApKInstallManager v0_18 = this.val$info;
            v0_18.name = com.yunke.versioncontrol.utils.FileUtils.getFileNameFromInfo(v0_18);
            com.yunke.versioncontrol.database.DBUtil.insertOrReplaceDownloadInfo(this.val$info);
            this.this$0.cancelTask(this.val$info);
            String v2_21 = this.val$info;
            this.this$0.mDownloadInfoMap.put(v2_21.pkg, v2_21);
            com.yunke.versioncontrol.manager.ApKInstallManager v0_23 = this.val$info;
            v0_23.currentState = 1;
            this.this$0.notifyDownloadStateChanged(v0_23);
            com.yunke.versioncontrol.manager.ApKInstallManager v0_28 = this.val$info.path.concat(java.io.File.separator).concat(this.val$info.name);
            String v3_19 = new java.io.File(v0_28);
            if ((v3_19.exists()) && (this.val$info.totalSize > 0)) {
                com.yunke.versioncontrol.model.DownloadInfo v4_8 = this.val$info;
                if (v3_19.length() == v4_8.totalSize) {
                    if (!android.text.TextUtils.isEmpty(v4_8.md5)) {
                        String v3_0 = com.yunke.versioncontrol.utils.FileUtils.getApkMD5(v3_19);
                        if (!android.text.TextUtils.isEmpty(v3_0)) {
                            if (!this.val$info.md5.equals(v3_0.toUpperCase())) {
                                com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", "ApkMD5 is not equal");
                                com.yunke.versioncontrol.download.DownUtil.increaseFailCount(this.val$info);
                                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(this.val$info, 1);
                                String v2_8 = new StringBuilder("check apk format fail:");
                                v2_8.append(v0_28);
                                com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v2_8.toString());
                                return;
                            }
                        } else {
                            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", "getApkMD5 is null");
                            com.yunke.versioncontrol.download.DownUtil.increaseFailCount(this.val$info);
                            com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(this.val$info, 0);
                            String v2_13 = new StringBuilder("check apk format fail:");
                            v2_13.append(v0_28);
                            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v2_13.toString());
                            return;
                        }
                    }
                    String v3_4 = com.yunke.versioncontrol.utils.FileUtils.getApkPackageInfo(v0_28, com.yunke.versioncontrol.utils.UIUtils.getContext());
                    if ((v3_4 == null) || (android.text.TextUtils.isEmpty(v3_4.packageName))) {
                        com.yunke.versioncontrol.download.DownUtil.increaseFailCount(this.val$info);
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(this.val$info, 1);
                        com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", "file delete because apk packageInfo null");
                        return;
                    } else {
                        com.yunke.versioncontrol.manager.ApKInstallManager v0_5 = B2.a.q("下载的apk已存在,调用直接安装：", v0_28, ",pkg url:");
                        v0_5.append(this.val$info.url);
                        com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_5.toString());
                        com.yunke.versioncontrol.manager.ApKInstallManager v0_7 = this.val$info;
                        v0_7.currentState = 5;
                        this.this$0.notifyDownloadStateChanged(v0_7);
                        this.this$0.cancelTask(this.val$info);
                        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(this.val$info);
                        return;
                    }
                }
            }
            if ((v3_19.exists()) && (this.val$info.totalSize > 0)) {
                com.yunke.versioncontrol.manager.ApKInstallManager v0_33 = this.val$info;
                if (v3_19.length() > v0_33.totalSize) {
                    com.yunke.versioncontrol.download.DownUtil.increaseFailCount(v0_33);
                    com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().restDownloadStatus(this.val$info, 1);
                    com.yunke.versioncontrol.manager.ApKInstallManager v0_37 = new StringBuilder("file delete because file.length() > :");
                    v0_37.append(this.val$info.totalSize);
                    com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_37.toString());
                    return;
                }
            }
            com.yunke.versioncontrol.manager.YunkeDownloadManager.access$100(this.this$0, this.val$info);
            return;
        } else {
            com.yunke.versioncontrol.manager.ApKInstallManager v0_14 = new StringBuilder("download skip, task already in progress: ");
            v0_14.append(this.val$info.pkg);
            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_14.toString());
            com.yunke.versioncontrol.model.DownloadInfo v1_5 = this.val$info;
            this.this$0.mDownloadInfoMap.put(v1_5.pkg, v1_5);
            return;
        }
    }
}
