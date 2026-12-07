package com.yunke.stream;
 class PhoneStreamClient$1 implements android.content.ServiceConnection {
    final synthetic com.yunke.stream.PhoneStreamClient this$0;

    public PhoneStreamClient$1(com.yunke.stream.PhoneStreamClient p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onServiceConnected(android.content.ComponentName p2, android.os.IBinder p3)
    {
        com.yunke.stream.PhoneStreamClient.a(this.this$0, com.yunke.stream.IPhoneStreamService$Stub.asInterface(p3));
        StringBuilder v3_3 = new StringBuilder("PhoneStreamClient onServiceConnected: ");
        v3_3.append(p2.getPackageName());
        com.elvishew.xlog.XLog.d(v3_3.toString());
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p2)
    {
        com.yunke.stream.PhoneStreamClient.a(this.this$0, 0);
        com.elvishew.xlog.XLog.d("PhoneStreamClient onServiceDisconnected, reconnecting...");
        com.yunke.stream.PhoneStreamClient.b(this.this$0);
        return;
    }
}
