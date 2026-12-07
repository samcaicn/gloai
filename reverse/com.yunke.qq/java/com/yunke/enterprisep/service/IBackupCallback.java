package com.yunke.enterprisep.service;
public interface IBackupCallback implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.enterprisep.service.IBackupCallback";

    public abstract void onEnd(String p0, int p1, int p2);

    public abstract void onError(String p0, int p1, int p2, int p3);

    public abstract void onProgress(String p0, int p1, long p2, long p3, int p4);

    public abstract void onStart(String p0, int p1, int p2);
}
