package com.yunke.helper.receiver;
public class ImeiBroadcastReceiver extends android.content.BroadcastReceiver {

    public ImeiBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        String v3_1 = p4.getStringExtra("imei");
        String v4_5 = p4.getStringExtra("imei1");
        com.yunke.helper.event.UpdateImeiEvent v0_10 = new StringBuilder();
        v0_10.append("获取到的广播Imei_1： ");
        v0_10.append(v3_1);
        v0_10.append("获取到的广播Imei_2: ");
        v0_10.append(v4_5);
        com.yunke.util.j.c("wxz", v0_10.toString());
        if (v3_1 == null) {
            if ((v4_5 == null) || (android.text.TextUtils.isEmpty(v4_5))) {
                v3_1 = "";
            } else {
                v3_1 = v4_5;
            }
        } else {
            if (v4_5 == null) {
                if (android.text.TextUtils.isEmpty(v3_1)) {
                }
            } else {
                if ((android.text.TextUtils.isEmpty(v4_5)) && (android.text.TextUtils.isEmpty(v3_1))) {
                } else {
                    if (v3_1.compareTo(v4_5) >= 0) {
                    }
                }
            }
        }
        String v4_2 = com.yunke.util.b.e();
        if (!android.text.TextUtils.isEmpty(v4_2)) {
            v3_1 = v4_2;
        }
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.UpdateImeiEvent().setImei(v3_1));
            com.yunke.common.utils.b0.s("key_miui_imei", v3_1);
        }
        return;
    }
}
