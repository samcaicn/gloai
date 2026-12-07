package com.yunke.enterprise.service.common;
public class YLog {

    public YLog()
    {
        return;
    }

    public static void e(String p0, String p1)
    {
        com.elvishew.xlog.XLog$Log.e(p0, p1);
        return;
    }

    public static void i(String p0, String p1)
    {
        com.elvishew.xlog.XLog$Log.i(p0, p1);
        return;
    }
}
