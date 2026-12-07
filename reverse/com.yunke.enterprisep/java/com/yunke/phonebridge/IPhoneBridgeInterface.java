package com.yunke.phonebridge;
public interface IPhoneBridgeInterface implements android.os.IInterface {

    public abstract void registerCallback(com.yunke.phonebridge.IAudioDataCallback p0);

    public abstract void sendAudioData(byte[] p0);

    public abstract void startPhoneBridge(int p0, int p1);

    public abstract void startPhoneBridgeCustom(int p0, int p1, int p2, int p3, int p4, int p5);

    public abstract void stopPhoneBridge();

    public abstract void unregisterCallback(com.yunke.phonebridge.IAudioDataCallback p0);
}
