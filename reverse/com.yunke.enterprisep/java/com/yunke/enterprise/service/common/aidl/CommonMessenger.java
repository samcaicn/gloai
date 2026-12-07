package com.yunke.enterprise.service.common.aidl;
public class CommonMessenger {
    private static final String TAG = "CommonMessenger";
    private final android.os.Handler mHandler;
    private final Object mLock;
    private com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport mTransport;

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

    public static bridge synthetic android.os.Handler a(com.yunke.enterprise.service.common.aidl.CommonMessenger p0)
    {
        return p0.mHandler;
    }

    public static void sendMessage(android.os.Messenger p1, android.os.Message p2)
    {
        try {
            p1.send(p2);
        } catch (String v1_1) {
            String v2_3 = new StringBuilder("sendMessage cause error: ");
            v2_3.append(v1_1.getMessage());
            com.elvishew.xlog.XLog$Log.e("CommonMessenger", v2_3.toString());
        }
        return;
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
        return com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport.a(this.mTransport);
    }

    public void handle(android.os.Bundle p1)
    {
        return;
    }
}
