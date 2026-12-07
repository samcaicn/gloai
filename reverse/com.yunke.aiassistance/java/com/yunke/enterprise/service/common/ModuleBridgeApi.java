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
        int v0_0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0_0 == 0) || (!v0_0.isDisableAccessibilityService())) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isDisableAccessibilityService(android.content.ComponentName p1)
    {
        com.yunke.enterprise.service.common.ModuleBridgeApi$ModuleBridgeInterface v0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0 == null) || (!v0.isDisableAccessibilityService(p1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isFreeTimeBackup()
    {
        int v0_0 = com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface;
        if ((v0_0 == 0) || (!v0_0.isFreeTimeBackup())) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void setModuleBridgeInterface(com.yunke.enterprise.service.common.ModuleBridgeApi$ModuleBridgeInterface p1)
    {
        com.yunke.enterprise.service.common.ModuleBridgeApi.sModuleBridgeInterface = p1;
        com.elvishew.xlog.XLog$Log.d("ModuleBridgeApi", "setModuleBridgeInterface");
        return;
    }
}
