package com.yunke.net;
public class YunkeNet {
    private static final com.yunke.net.YunkeNet ourInstance;
    private com.yunke.net.CallBackHandler mCallBackHandler;
    private android.content.Context mContext;
    private String mHost;
    private okhttp3.Interceptor mInterceptor;

    static YunkeNet()
    {
        com.yunke.net.YunkeNet.ourInstance = new com.yunke.net.YunkeNet();
        return;
    }

    private YunkeNet()
    {
        return;
    }

    public static com.yunke.net.YunkeNet getInstance()
    {
        return com.yunke.net.YunkeNet.ourInstance;
    }

    public android.content.Context getContext()
    {
        java.util.Objects.requireNonNull(this.mContext);
        return this.mContext;
    }

    public com.yunke.net.CallBackHandler getmCallBackHandler()
    {
        return this.mCallBackHandler;
    }

    public String getmHost()
    {
        return this.mHost;
    }

    public okhttp3.Interceptor getmInterceptor()
    {
        return this.mInterceptor;
    }

    public void init(android.content.Context p1, String p2, okhttp3.Interceptor p3, com.yunke.net.CallBackHandler p4)
    {
        this.mContext = p1;
        this.mHost = p2;
        this.mInterceptor = p3;
        this.mCallBackHandler = p4;
        return;
    }

    public void setDebug(boolean p1)
    {
        com.yunke.util.L.setDebug(p1);
        return;
    }
}
