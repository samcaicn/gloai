package com.yunke.enterprisep.service;
public class CustomLog {

    public CustomLog()
    {
        return;
    }

    public static void d(String p1, String p2)
    {
        com.yunke.enterprisep.service.impl.CustomLogCallback v0 = com.yunke.enterprisep.service.impl.PluginEnv.getLogCallback();
        if (v0 != null) {
            v0.d(p1, p2);
        }
        return;
    }

    public static void e(String p1, String p2)
    {
        com.yunke.enterprisep.service.impl.CustomLogCallback v0 = com.yunke.enterprisep.service.impl.PluginEnv.getLogCallback();
        if (v0 != null) {
            v0.e(p1, p2);
        }
        return;
    }

    public static void e(String p1, String p2, Throwable p3)
    {
        com.yunke.enterprisep.service.impl.CustomLogCallback v0 = com.yunke.enterprisep.service.impl.PluginEnv.getLogCallback();
        if (v0 != null) {
            v0.e(p1, p2, p3);
        }
        return;
    }

    public static void i(String p1, String p2)
    {
        com.yunke.enterprisep.service.impl.CustomLogCallback v0 = com.yunke.enterprisep.service.impl.PluginEnv.getLogCallback();
        if (v0 != null) {
            v0.i(p1, p2);
        }
        return;
    }
}
