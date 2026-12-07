package com.yunke.enterprisep.miui;
public interface IVOIPRecorderCallback implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.enterprisep.miui.IVOIPRecorderCallback";

    public abstract void recordReadCB(byte[] p0, int p1, int p2);

    public abstract void recordStopCB();

    public abstract void recorderReleaseCB();

    public abstract void startRecordingCB();
}
