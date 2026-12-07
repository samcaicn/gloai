package com.yunke.whats4b.util;
public class UmInitConfig {
    private static final String TAG = "UmInitConfig";
    public static final String UPDATE_STATUS_ACTION = "com.umeng.message.example.action.UPDATE_STATUS";
    private android.os.Handler handler;

    public UmInitConfig()
    {
        return;
    }

    public void UMinit(android.content.Context p5)
    {
        com.umeng.commonsdk.UMConfigure.init(p5, "69b104226f259537c774b786", "Yunke_WhatsAppBusiness_Main", 1, 0);
        return;
    }
}
