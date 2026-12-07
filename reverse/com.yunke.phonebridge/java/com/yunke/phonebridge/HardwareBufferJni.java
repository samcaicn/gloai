package com.yunke.phonebridge;
public class HardwareBufferJni {
    public static final com.yunke.phonebridge.HardwareBufferJni a;

    static HardwareBufferJni()
    {
        com.yunke.phonebridge.HardwareBufferJni.a = new com.yunke.phonebridge.HardwareBufferJni();
        System.loadLibrary("hardware-buffer-jni");
        return;
    }

    public native void nativeInitCrashMonitor(String p0);

    public native byte[] resamplePcmData(byte[] p0, int p1, int p2, int p3, int p4);
}
