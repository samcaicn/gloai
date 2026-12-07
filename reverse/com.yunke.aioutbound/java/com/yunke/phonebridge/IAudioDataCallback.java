package com.yunke.phonebridge;
public interface IAudioDataCallback implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.phonebridge.IAudioDataCallback";

    public abstract void onAudioDataReceived(byte[] p0);
}
