package com.yunke.whats4b.mydbcall;
public class AmrEncoder {
    private static final String TAG = "AmrEncoder";
    private static int mId;

    static AmrEncoder()
    {
        System.loadLibrary("amr-codec-jni");
        return;
    }

    public AmrEncoder()
    {
        int v0 = com.yunke.whats4b.mydbcall.AmrEncoder.getId();
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("AmrEncoder: get id ").append(v0).toString());
        this.init(v0);
        return;
    }

    public static int getId()
    {
        int v0 = com.yunke.whats4b.mydbcall.AmrEncoder.mId;
        com.yunke.whats4b.mydbcall.AmrEncoder.mId = (v0 + 1);
        return v0;
    }

    private native void init(int p0);

    public native int encode(int p0, byte[] p1, byte[] p2);

    public native void exit();

    public int getThisId()
    {
        return com.yunke.whats4b.mydbcall.AmrEncoder.mId;
    }

    public void release()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("AmrEncoder.release: ").append(this.getThisId()).toString());
        this.exit();
        return;
    }

    public native void reset();
}
