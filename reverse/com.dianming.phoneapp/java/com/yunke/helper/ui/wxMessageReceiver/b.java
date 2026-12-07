package com.yunke.helper.ui.wxMessageReceiver;
public final synthetic class b implements java.util.concurrent.ThreadFactory {

    public synthetic b()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.b(p1);
    }
}
