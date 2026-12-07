package com.yunke.versioncontrol.download;
public class DownloadTask implements java.lang.Runnable {
    private static final String TAG = "DownloadTask";
    private final com.yunke.versioncontrol.model.DownloadInfo downloadInfo;
    private final H1.d fileCallBack;

    public DownloadTask(com.yunke.versioncontrol.model.DownloadInfo p1, H1.d p2)
    {
        this.downloadInfo = p1;
        this.fileCallBack = p2;
        return;
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.download.DownloadTask.TAG;
    }

    public static synthetic com.yunke.versioncontrol.model.DownloadInfo access$100(com.yunke.versioncontrol.download.DownloadTask p0)
    {
        return p0.downloadInfo;
    }

    public static synthetic H1.d access$200(com.yunke.versioncontrol.download.DownloadTask p0)
    {
        return p0.fileCallBack;
    }

    public void run()
    {
        String v0_0 = this.downloadInfo;
        if (v0_0 != null) {
            if (!android.text.TextUtils.isEmpty(v0_0.url)) {
                this.downloadInfo.currentState = 2;
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().notifyDownloadStateChanged(this.downloadInfo);
                com.yunke.versioncontrol.net.OkHttpHelper.executeHeadRequset(this.downloadInfo.url, new com.yunke.versioncontrol.download.DownloadTask$1(this));
                return;
            } else {
                com.yunke.versioncontrol.download.DownloadTask$1 v1_4 = new StringBuilder("downloadInfo can not run: ");
                v1_4.append(this.downloadInfo);
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.TAG, v1_4.toString());
                this.downloadInfo.currentState = 741;
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().notifyDownloadStateChanged(this.downloadInfo);
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().cancelTask(this.downloadInfo);
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.download.DownloadTask.TAG, "downloadInfo null");
            return;
        }
    }
}
