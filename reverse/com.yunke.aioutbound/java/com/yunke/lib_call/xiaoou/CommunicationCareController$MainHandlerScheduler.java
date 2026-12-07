package com.yunke.lib_call.xiaoou;
public final class CommunicationCareController$MainHandlerScheduler {
    public final android.os.Handler a;

    public CommunicationCareController$MainHandlerScheduler()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public final void a(Runnable p1)
    {
        p1.getClass();
        this.a.removeCallbacks(p1);
        return;
    }
}
