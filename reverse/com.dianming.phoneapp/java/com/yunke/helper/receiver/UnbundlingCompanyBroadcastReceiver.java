package com.yunke.helper.receiver;
public class UnbundlingCompanyBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static UnbundlingCompanyBroadcastReceiver()
    {
        return;
    }

    public UnbundlingCompanyBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        com.yunke.util.j.d("----UnbundlingCompanyBroadcastReceiver---收到了解绑");
        if (p3 != null) {
            try {
                com.yunke.common.i.c().i();
                com.yunke.common.utils.a.b();
            } catch (String v2_3) {
                String v2_4 = v2_3.getMessage();
                String v3_2 = new StringBuilder();
                v3_2.append("解了");
                v3_2.append(v2_4);
                com.yunke.util.j.c("wxz", v3_2.toString());
            }
        }
        return;
    }
}
