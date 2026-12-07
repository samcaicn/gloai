package com.yunke.enterprisep.service.impl;
public class PluginEnv {
    private static android.content.Context sContext;
    private static com.yunke.enterprisep.service.impl.CustomLogCallback sCustomLogCallback;
    private static com.yunke.enterprisep.service.impl.GlobalBridgeCallback sGlobalBridgeCallback;
    private static String sPackageName;

    public PluginEnv()
    {
        return;
    }

    public static android.content.Context getContext()
    {
        return com.yunke.enterprisep.service.impl.PluginEnv.sContext;
    }

    public static com.yunke.enterprisep.service.impl.GlobalBridgeCallback getGlobalBridgeCallback()
    {
        return com.yunke.enterprisep.service.impl.PluginEnv.sGlobalBridgeCallback;
    }

    public static com.yunke.enterprisep.service.impl.CustomLogCallback getLogCallback()
    {
        return com.yunke.enterprisep.service.impl.PluginEnv.sCustomLogCallback;
    }

    public static String getPackageName()
    {
        if (com.yunke.enterprisep.service.impl.PluginEnv.sPackageName == null) {
            com.yunke.enterprisep.service.impl.PluginEnv.sPackageName = com.yunke.enterprisep.service.impl.PluginEnv.sContext.getPackageName();
        }
        return com.yunke.enterprisep.service.impl.PluginEnv.sPackageName;
    }

    public static void setContext(android.content.Context p0)
    {
        com.yunke.enterprisep.service.impl.PluginEnv.sContext = p0;
        return;
    }

    public static void setGlobalBridgeCallback(com.yunke.enterprisep.service.impl.GlobalBridgeCallback p0)
    {
        com.yunke.enterprisep.service.impl.PluginEnv.sGlobalBridgeCallback = p0;
        return;
    }

    public static void setLogCallback(com.yunke.enterprisep.service.impl.CustomLogCallback p0)
    {
        com.yunke.enterprisep.service.impl.PluginEnv.sCustomLogCallback = p0;
        return;
    }
}
