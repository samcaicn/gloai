package com.yunke.tingwuasr.sdk;
public interface TingwuListener {

    public abstract void onComplete(String p0);

    public abstract void onError(String p0, String p1);

    public abstract void onPartialResult(String p0);

    public abstract void onReady();

    public abstract void onResult(com.yunke.tingwuasr.sdk.TranscriptResult p0);

    public abstract void onSentenceEnd();

    public abstract void onSentenceStart();

    public abstract void onTaskStarted(String p0);

    public abstract void onVolumeChanged(float p0);

    public abstract void onWarning(String p0, String p1);
}
