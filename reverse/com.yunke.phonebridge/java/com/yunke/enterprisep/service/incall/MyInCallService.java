package com.yunke.enterprisep.service.incall;
public class MyInCallService extends android.telecom.InCallService {
    public static final synthetic int i;
    public final W1.d h;

    public MyInCallService()
    {
        this.h = new W1.d(this);
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p3)
    {
        q0.j.f("MyInCallService", "onBind");
        return super.onBind(p3);
    }

    public final void onCallAdded(android.telecom.Call p2)
    {
        super.onCallAdded(p2);
        p2.registerCallback(this.h);
        return;
    }

    public final void onCallRemoved(android.telecom.Call p2)
    {
        super.onCallRemoved(p2);
        p2.unregisterCallback(this.h);
        return;
    }

    public final int onStartCommand(android.content.Intent p3, int p4, int p5)
    {
        q0.j.f("MyInCallService", "onStartCommand");
        return super.onStartCommand(p3, p4, p5);
    }
}
