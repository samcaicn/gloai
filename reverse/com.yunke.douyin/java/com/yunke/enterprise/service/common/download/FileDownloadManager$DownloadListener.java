package com.yunke.enterprise.service.common.download;
public interface FileDownloadManager$DownloadListener {

    public abstract void onCanceled(long p0, long p1);

    public abstract void onComplete(java.io.File p0);

    public abstract void onError(Exception p0);

    public abstract void onProgress(long p0, long p1);

    public abstract void onStart(long p0, long p1);
}
