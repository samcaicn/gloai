package com.yunke.versioncontrol.manager;
 class YunkeDownloadManager$3$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.manager.YunkeDownloadManager$3 this$1;
    final synthetic okhttp3.Call val$call;
    final synthetic Exception val$e;
    final synthetic int val$id;

    public YunkeDownloadManager$3$1(com.yunke.versioncontrol.manager.YunkeDownloadManager$3 p1, Exception p2, int p3, okhttp3.Call p4)
    {
        this.this$1 = p1;
        this.val$e = p2;
        this.val$id = p3;
        this.val$call = p4;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.model.DownloadInfo v0_6 = this.val$e.getMessage();
        com.yunke.versioncontrol.manager.YunkeDownloadManager v1_18 = new StringBuilder("下载 onError id: ");
        v1_18.append(this.val$id);
        v1_18.append(" message:");
        v1_18.append(v0_6);
        v1_18.append(" info.url :");
        v1_18.append(this.this$1.val$info.url);
        com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v1_18.toString());
        if ((android.text.TextUtils.isEmpty(v0_6)) || (!v0_6.contains("404"))) {
            if ((android.text.TextUtils.isEmpty(v0_6)) || (!v0_6.contains("416"))) {
                com.yunke.versioncontrol.manager.YunkeDownloadManager v1_13 = this.val$call;
                if (((v1_13 == null) || (!v1_13.isCanceled())) && ((android.text.TextUtils.isEmpty(v0_6)) || (!v0_6.contains("Canceled")))) {
                    com.yunke.versioncontrol.model.DownloadInfo v0_8 = this.this$1;
                    v0_8.this$0.cancelTask(v0_8.val$info);
                    com.yunke.versioncontrol.model.DownloadInfo v0_10 = this.this$1;
                    if (!v0_10.this$0.scheduleRetry(v0_10.val$info)) {
                        com.yunke.versioncontrol.model.DownloadInfo v0_13 = this.this$1;
                        v0_13.this$0.pause(v0_13.val$info);
                    }
                    return;
                } else {
                    com.yunke.versioncontrol.model.DownloadInfo v0_16 = new StringBuilder(" canceled, no retry : ");
                    v0_16.append(this.this$1.val$info.name);
                    com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_16.toString());
                    com.yunke.versioncontrol.model.DownloadInfo v0_18 = this.this$1;
                    v0_18.this$0.pause(v0_18.val$info);
                    return;
                }
            } else {
                com.yunke.versioncontrol.model.DownloadInfo v0_21 = new StringBuilder(" 416重新执行安装 : ");
                v0_21.append(this.this$1.val$info.name);
                com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_21.toString());
                com.yunke.versioncontrol.model.DownloadInfo v0_23 = this.this$1;
                v0_23.this$0.cancelTask(v0_23.val$info);
                com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(this.this$1.val$info);
                return;
            }
        } else {
            com.yunke.versioncontrol.model.DownloadInfo v0_27 = new StringBuilder(" 404 : ");
            v0_27.append(this.this$1.val$info.name);
            com.elvishew.xlog.XLog$Log.d("YunkeDownloadManager", v0_27.toString());
            com.yunke.versioncontrol.model.DownloadInfo v0_2 = this.this$1;
            com.yunke.versioncontrol.manager.YunkeDownloadManager v1_3 = v0_2.val$info;
            v1_3.currentState = 404;
            v0_2.this$0.notifyDownloadStateChanged(v1_3);
            com.yunke.versioncontrol.model.DownloadInfo v0_4 = this.this$1;
            v0_4.this$0.cancelTask(v0_4.val$info);
            return;
        }
    }
}
