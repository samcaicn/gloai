package com.yunke.enterprise.service.common.aidl;
public class CommonMessenger {
    private static final String TAG = "CommonMessenger";
    private final android.os.Handler mHandler;
    private final Object mLock;
    private com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport mTransport;

    static bridge synthetic android.os.Handler -$$Nest$fgetmHandler(com.yunke.enterprise.service.common.aidl.CommonMessenger p0)
    {
        return p0.mHandler;
    }

    public CommonMessenger()
    {
        this(android.os.Looper.getMainLooper());
        return;
    }

    private CommonMessenger(android.os.Looper p3)
    {
        this.mLock = new Object();
        this.mHandler = new android.os.Handler(p3, new com.yunke.enterprise.service.common.aidl.CommonMessenger$1(this));
        return;
    }

    public static void sendMessage(android.os.Messenger p1, android.os.Message p2)
    {
        try {
            p1.send(p2);
            return;
        } catch (String v1_2) {
            com.elvishew.xlog.XLog$Log.e("CommonMessenger", new StringBuilder("sendMessage cause error: ").append(v1_2.getMessage()).toString());
            return;
        }
    }

    public android.os.Messenger getContentObserver()
    {
        try {
            if (this.mTransport == null) {
                this.mTransport = new com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport(this);
            }
        } catch (android.os.Messenger v1_1) {
            throw v1_1;
        }
        return com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport.-$$Nest$fgetmessenger(this.mTransport);
    }

    protected void handle(android.os.Bundle p1)
    {
        return;
    }
}
