package com.yunke.enterprise.service.common;
public class ModuleBridgeApi {
    private static final String TAG = "ModuleBridgeApi";
    private static com.yunke.enterprise.service.common.ModuleBridgeApi$ModuleBridgeInterface sModuleBridgeInterface;

    public ModuleBridgeApi()
    {
        return;
    }

    public static boolean isDisableAccessibilityService()
    {
        int v0_2;
        int v0_0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0_0 == 0) || (!v0_0.isDisableAccessibilityService())) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isDisableAccessibilityService(android.content.ComponentName p1)
    {
        int v1_2;
        com.yunke.enterprise.service.common.ModuleBridgeApi$ModuleBridgeInterface v0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0 == null) || (!v0.isDisableAccessibilityService(p1))) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }

    public static boolean isFreeTimeBackup()
    {
        int v0_2;
        int v0_0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0_0 == 0) || (!v0_0.isFreeTimeBackup())) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static void setModuleBridgeInterface(com.yunke.enterprise.service.common.ModuleBridgeApi$ModuleBridgeInterface p1)
    {
        com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface = p1;
        com.elvishew.xlog.XLog$Log.d("ModuleBridgeApi", "setModuleBridgeInterface");
        return;
    }
}
