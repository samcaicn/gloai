package com.yunke.phonebridge.sdk;
public final synthetic class d implements android.os.IBinder$DeathRecipient {
    public final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk a;

    public synthetic d(com.yunke.phonebridge.sdk.PhoneBridgeSdk p1)
    {
        this.a = p1;
        return;
    }

    public final void binderDied()
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.a(this.a);
        return;
    }
}
