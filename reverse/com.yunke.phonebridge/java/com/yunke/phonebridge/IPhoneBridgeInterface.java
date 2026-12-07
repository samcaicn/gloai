package com.yunke.phonebridge;
public interface IPhoneBridgeInterface implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.phonebridge.IPhoneBridgeInterface";

    public abstract void flushAudioTrack();

    public abstract boolean isSupportDevice();

    public abstract void registerCallback(com.yunke.phonebridge.IAudioDataCallback p0);

    public abstract boolean restartAudioInjection();

    public abstract void sendAudioData(byte[] p0);

    public abstract void setAiAmbientPaused(boolean p0);

    public abstract void setModelChannelConfig(String p0, int p1, boolean p2);

    public abstract void setNotSupportAmbientModel(String p0, boolean p1);

    public abstract void startPhoneBridge(int p0, int p1);

    public abstract void startPhoneBridgeCustom(int p0, int p1, int p2, int p3, int p4, int p5);

    public abstract void startPhoneBridgeCustomV2(int p0, int p1, int p2, int p3, int p4, int p5, boolean p6);

    public abstract void stopPhoneBridge();

    public abstract void unregisterCallback(com.yunke.phonebridge.IAudioDataCallback p0);
}
