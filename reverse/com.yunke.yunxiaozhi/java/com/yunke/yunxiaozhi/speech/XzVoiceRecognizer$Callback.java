package com.yunke.yunxiaozhi.speech;
public interface XzVoiceRecognizer$Callback {

    public abstract void onEnd();

    public abstract void onError(String p0, String p1);

    public abstract void onResult(String p0, boolean p1);
}
