package com.yunke.shenlanvoice.reciver;
public class CommonMessenger {
    private static final String TAG = "CommonMessenger";
    android.os.Handler handler;
    private final android.os.Handler mHandler;
    private final Object mLock;
    private com.yunke.shenlanvoice.reciver.CommonMessenger$Transport mTransport;

    public CommonMessenger()
    {
        this(android.os.Looper.getMainLooper());
        return;
    }

    private CommonMessenger(android.os.Looper p3)
    {
        this.mLock = new Object();
        this.handler = new com.yunke.shenlanvoice.reciver.CommonMessenger$1(this, android.os.Looper.getMainLooper());
        this.mHandler = new android.os.Handler(p3, new com.yunke.shenlanvoice.reciver.CommonMessenger$$ExternalSyntheticLambda0(this));
        return;
    }

    static synthetic android.os.Handler access$100(com.yunke.shenlanvoice.reciver.CommonMessenger p0)
    {
        return p0.mHandler;
    }

    public static void sendMessage(android.os.Messenger p2, android.os.Message p3)
    {
        try {
            p2.send(p3);
            android.util.Log.d("CommonMessenger", "sendMessage!!!");
        } catch (String v2_5) {
            android.util.Log.e("CommonMessenger", new StringBuilder().append("sendMessage cause error: ").append(v2_5.getMessage()).toString());
        }
        return;
    }

    public android.os.Messenger getContentObserver()
    {
        try {
            if (this.mTransport == null) {
                this.mTransport = new com.yunke.shenlanvoice.reciver.CommonMessenger$Transport(this);
            }
        } catch (android.os.Messenger v1_1) {
            throw v1_1;
        }
        return com.yunke.shenlanvoice.reciver.CommonMessenger$Transport.access$000(this.mTransport);
    }

    protected void handle(android.os.Bundle p1)
    {
        return;
    }

    public synthetic boolean lambda$new$0$CommonMessenger(android.os.Message p2)
    {
        android.os.Bundle v2_1 = p2.peekData();
        if (v2_1 != null) {
            this.handle(v2_1);
            return 1;
        } else {
            return 1;
        }
    }
}
