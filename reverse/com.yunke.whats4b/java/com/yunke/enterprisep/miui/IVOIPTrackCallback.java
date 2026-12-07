package com.yunke.enterprisep.miui;
public interface IVOIPTrackCallback implements android.os.IInterface {

    public abstract void startPlayCB();

    public abstract void trackReleaseCB();

    public abstract void trackStopCB();

    public abstract void trackWriteCB(byte[] p0, int p1, int p2);
}
