package com.yunke.audio.hook;
public interface IHookAudioListener implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.audio.hook.IHookAudioListener";

    public abstract void hookProcessRecordBuffer(int p0, byte[] p1, int p2);

    public abstract void hookStartRecord(int p0, int p1, int p2, int p3);

    public abstract void hookStopRecord(int p0);
}
