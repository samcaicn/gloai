package com.yunke.tingwuasr;
public interface TingwuAsrManager$TingwuAsrListener {

    public abstract void onAsrComplete(String p0);

    public abstract void onAsrError(String p0, String p1);

    public abstract void onAsrReady();

    public abstract void onAsrResult(String p0, String p1, long p2, long p3, boolean p4, String p5);

    public abstract void onSentenceEnd();

    public abstract void onSentenceStart();

    public abstract void onVolumeChanged(float p0);

    public abstract void onWarning(String p0, String p1);
}
