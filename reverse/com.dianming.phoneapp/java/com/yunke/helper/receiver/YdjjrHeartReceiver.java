package com.yunke.helper.receiver;
public final class YdjjrHeartReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static YdjjrHeartReceiver()
    {
        return;
    }

    public YdjjrHeartReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        com.yunke.util.j.c("YdjjrHeartReceiver", "---YdjjrHeartReceiver----onReceive----");
        if (p4 != null) {
            int v3_1;
            int v3_3 = p4.getIntExtra("userIndex", -1);
            String v4_4 = new StringBuilder();
            v4_4.append("---YdjjrHeart---");
            v4_4.append(v3_3);
            com.yunke.util.j.c("YdjjrHeartReceiver", v4_4.toString());
            if (v3_3 != 0) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            com.yunke.common.utils.b0.p("key_ydjjr_flag", v3_1);
            return;
        } else {
            return;
        }
    }
}
