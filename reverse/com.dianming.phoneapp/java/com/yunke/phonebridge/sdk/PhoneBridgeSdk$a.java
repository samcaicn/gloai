package com.yunke.phonebridge.sdk;
 class PhoneBridgeSdk$a implements android.content.ServiceConnection {
    final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk a;

    PhoneBridgeSdk$a(com.yunke.phonebridge.sdk.PhoneBridgeSdk p1)
    {
        this.a = p1;
        return;
    }

    public void onServiceConnected(android.content.ComponentName p1, android.os.IBinder p2)
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.access$000(this.a, com.yunke.phonebridge.b$b.c(p2));
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p4)
    {
        int v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("onServiceDisconnected: ");
        v1_1.append(p4);
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.access$100(v0_0, v1_1.toString());
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.access$202(this.a, 0);
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.access$300(this.a);
        return;
    }
}
