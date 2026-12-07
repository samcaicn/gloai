package com.yunke.aoq;
public class AoqTransport {
    private final com.yunke.aoq.AoqTransport$Callback callback;

    static AoqTransport()
    {
        System.loadLibrary("aoq_transport");
        return;
    }

    public AoqTransport(com.yunke.aoq.AoqTransport$Callback p1)
    {
        this.callback = p1;
        return;
    }

    private native void nativeClose();

    private native boolean nativeConnect(String p0, int p1, String p2, String p3, String p4, String p5);

    private native boolean nativeConnectWithTimeout(String p0, int p1, String p2, String p3, String p4, String p5, int p6);

    private native void nativeInit();

    private native boolean nativeSendAudio(byte[] p0);

    private native boolean nativeSendEvent(String p0);

    private native void nativeSetUpRed(int p0);

    private native void nativeSetWeak(boolean p0);

    public void close()
    {
        this.nativeClose();
        return;
    }

    public boolean connect(String p8, int p9, String p10, String p11, String p12)
    {
        return this.connect(p8, p9, p10, p11, p12, "");
    }

    public boolean connect(String p1, int p2, String p3, String p4, String p5, String p6)
    {
        return this.nativeConnect(p1, p2, p3, p4, p5, p6);
    }

    public boolean connectWithTimeout(String p1, int p2, String p3, String p4, String p5, String p6, int p7)
    {
        return this.nativeConnectWithTimeout(p1, p2, p3, p4, p5, p6, p7);
    }

    public void init()
    {
        this.nativeInit();
        return;
    }

    public void onAudio(int p1, int p2, byte[] p3)
    {
        this.callback.onAudio(p1, p2, p3);
        return;
    }

    public void onEvent(String p1)
    {
        this.callback.onEvent(p1);
        return;
    }

    public void onStateChanged(String p1)
    {
        this.callback.onStateChanged(p1);
        return;
    }

    public boolean sendAudio(byte[] p1)
    {
        return this.nativeSendAudio(p1);
    }

    public boolean sendEvent(String p1)
    {
        return this.nativeSendEvent(p1);
    }

    public void setUpRed(int p1)
    {
        this.nativeSetUpRed(p1);
        return;
    }

    public void setWeak(boolean p1)
    {
        this.nativeSetWeak(p1);
        return;
    }
}
