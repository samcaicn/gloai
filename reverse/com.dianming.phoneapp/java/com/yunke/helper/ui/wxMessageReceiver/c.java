package com.yunke.helper.ui.wxMessageReceiver;
public final synthetic class c implements java.util.concurrent.ThreadFactory {

    public synthetic c()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.c(p1);
    }
}
