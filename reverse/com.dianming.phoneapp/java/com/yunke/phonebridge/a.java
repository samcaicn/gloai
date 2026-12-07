package com.yunke.phonebridge;
public interface a implements android.os.IInterface {
    public static final String i = "com.yunke.phonebridge.IAudioDataCallback";

    public abstract String getCallbackId();

    public abstract int getReceivedSampleRate();

    public abstract int getReceivedSource();

    public abstract void onAudioDataReceived(byte[] p0);
}
