package com.yunke.phonebridge;
public interface IAudioDataCallback implements android.os.IInterface {

    public abstract void onAudioDataReceived(byte[] p0);
}
