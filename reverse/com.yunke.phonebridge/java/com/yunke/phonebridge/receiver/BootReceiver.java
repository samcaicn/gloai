package com.yunke.phonebridge.receiver;
public class BootReceiver extends android.content.BroadcastReceiver {

    public BootReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if ("android.intent.action.BOOT_COMPLETED".equals(p5.getAction())) {
            android.util.Log.i("BootReceiver", "系统开机完成，准备启动PhoneBridge");
            try {
                String v5_1 = new android.content.Intent(p4, com.yunke.phonebridge.MainActivity);
                v5_1.addFlags(276824064);
                v5_1.putExtra("needHide", 1);
                p4.startActivity(v5_1);
                android.util.Log.i("BootReceiver", "PhoneBridge MainActivity 启动成功");
                return;
            } catch (Exception v4_2) {
                android.util.Log.e("BootReceiver", "启动PhoneBridge MainActivity失败", v4_2);
            }
        }
        return;
    }
}
