package com.yunke.phonebridge;
public interface IAudioDataCallback implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.phonebridge.IAudioDataCallback";

    public abstract String getCallbackId();

    public abstract int getReceivedSampleRate();

    public abstract int getReceivedSource();

    public abstract void onAudioDataReceived(byte[] p0);
}
