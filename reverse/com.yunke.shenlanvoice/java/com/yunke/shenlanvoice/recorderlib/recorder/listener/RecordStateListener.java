package com.yunke.shenlanvoice.recorderlib.recorder.listener;
public interface RecordStateListener {

    public abstract void onError(String p0);

    public abstract void onStateChange(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState p0, java.io.File p1);
}
