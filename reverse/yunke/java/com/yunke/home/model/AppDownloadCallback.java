package com.yunke.home.model;
public interface AppDownloadCallback {

    public abstract void onComplete(String p0, String p1, String p2);

    public abstract void onFailure(String p0, String p1, Exception p2);

    public abstract void onProgress(String p0, String p1, long p2, long p3);
}
