package com.yunke.phonebridge.sdk;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.phonebridge.sdk.AudioDataListener a;
    public final synthetic byte[] b;

    public synthetic e(com.yunke.phonebridge.sdk.AudioDataListener p1, byte[] p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk$b.M(this.a, this.b);
        return;
    }
}
