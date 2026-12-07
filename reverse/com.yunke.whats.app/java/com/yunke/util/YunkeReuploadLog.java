package com.yunke.util;
public class YunkeReuploadLog extends com.yunke.util.YunkeLogBase {
    private static final String TAG = "YunkeReuploadLog";

    public YunkeReuploadLog()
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
        return new StringBuilder().append(v0_0).append("Reupload/").toString();
    }
}
