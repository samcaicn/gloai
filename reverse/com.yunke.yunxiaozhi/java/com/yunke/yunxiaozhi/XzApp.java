package com.yunke.yunxiaozhi;
public class XzApp extends android.app.Application {

    public XzApp()
    {
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.yunxiaozhi.common.XzLog.init(this);
        com.yunke.yunxiaozhi.common.XzLog.i("应用", "云小智启动");
        return;
    }
}
