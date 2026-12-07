package com.yunke.common.event;
public class DownloadNewApkProgressEvent implements s2.a {
    private int max;
    private int progress;

    public DownloadNewApkProgressEvent()
    {
        return;
    }

    public int getMax()
    {
        return this.max;
    }

    public int getProgress()
    {
        return this.progress;
    }

    public com.yunke.common.event.DownloadNewApkProgressEvent max(int p1)
    {
        this.max = p1;
        return this;
    }

    public com.yunke.common.event.DownloadNewApkProgressEvent progress(int p1)
    {
        this.progress = p1;
        return this;
    }

    public void setMax(int p1)
    {
        this.max = p1;
        return;
    }

    public void setProgress(int p1)
    {
        this.progress = p1;
        return;
    }
}
