package com.yunke.stream;
public interface IPhoneStreamService implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.stream.IPhoneStreamService";

    public abstract void onAudioData(byte[] p0, int p1, int p2);

    public abstract void onAudioDataWithDirection(byte[] p0, int p1, int p2, String p3);

    public abstract void onCallEnd(String p0, String p1);

    public abstract void onCallStart(String p0, String p1, String p2);
}
