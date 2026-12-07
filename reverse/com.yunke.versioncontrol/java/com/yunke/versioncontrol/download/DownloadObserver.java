package com.yunke.versioncontrol.download;
public interface DownloadObserver {

    public abstract void onDownloadProgressChanged(com.yunke.versioncontrol.model.DownloadInfo p0);

    public abstract void onDownloadStateChanged(com.yunke.versioncontrol.model.DownloadInfo p0);
}
