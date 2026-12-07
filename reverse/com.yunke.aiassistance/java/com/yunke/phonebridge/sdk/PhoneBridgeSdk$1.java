package com.yunke.phonebridge.sdk;
 class PhoneBridgeSdk$1 implements android.content.ServiceConnection {
    final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk this$0;

    PhoneBridgeSdk$1(com.yunke.phonebridge.sdk.PhoneBridgeSdk p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onServiceConnected(android.content.ComponentName p1, android.os.IBinder p2)
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.-$$Nest$monConnected(this.this$0, com.yunke.phonebridge.IPhoneBridgeInterface$Stub.asInterface(p2));
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p3)
    {
        android.util.Log.w("PhoneBridgeSdk", new StringBuilder("onServiceDisconnected: ").append(p3).toString());
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.-$$Nest$fputremoteInterface(this.this$0, 0);
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.-$$Nest$mscheduleReconnect(this.this$0);
        return;
    }
}
