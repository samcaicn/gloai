package com.yunke.util;
 class YunkeWeixinLog extends com.yunke.util.YunkeLogBase {
    private static final String TAG = "YunkeWhatsAppLog";

    YunkeWeixinLog()
    {
        return;
    }

    protected String getYunkeLogPath()
    {
        String v0_0 = com.yunke.util.YunkeLog.getmYunkeLogHead();
        if (!v0_0.startsWith("/")) {
            v0_0 = new StringBuilder().append("/").append(v0_0).toString();
        }
        if (!v0_0.endsWith("/")) {
            v0_0 = new StringBuilder().append(v0_0).append("/").toString();
        }
        com.yunke.util.YunkeLogLog.v("YunkeWhatsAppLog", new StringBuilder().append("weixin log get path head: ").append(v0_0).toString());
        return new StringBuilder().append(v0_0).append("whatsapp_w4b_service/").toString();
    }
}
