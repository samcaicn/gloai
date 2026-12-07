package com.yunke.whats4b;
public class PhoneReceiver extends android.content.BroadcastReceiver {

    public PhoneReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if ((p4.getAction().equals("android.intent.action.BOOT_COMPLETED")) || (p4.getAction().equals("broadcast.start.whats.app.main.service"))) {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", new StringBuilder().append("start whats app service form action:").append(p4.getAction()).toString());
            android.content.Intent v4_5 = new android.content.Intent(p3, com.yunke.whats4b.MainActivity);
            v4_5.setFlags(268435456);
            if (android.os.Build$VERSION.SDK_INT < 26) {
                p3.startService(v4_5);
            } else {
                p3.startForegroundService(v4_5);
            }
        }
        return;
    }
}
