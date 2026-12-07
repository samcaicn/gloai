package com.yunke.home.model;
public interface DownloadCallback {

    public abstract void onComplete(String p0, com.yunke.api.live.model.LivePlatform p1, String p2, String p3, String p4);

    public abstract void onFailure(String p0, com.yunke.api.live.model.LivePlatform p1, String p2, String p3, Exception p4);

    public abstract void onProgress(String p0, com.yunke.api.live.model.LivePlatform p1, String p2, String p3, long p4, long p5);
}
