package com.yunke.enterprise.service.common.manager;
public class YkScreenManager {

    public YkScreenManager()
    {
        return;
    }

    public static boolean inKeyguardRestrictedInputMode()
    {
        try {
            return ((android.app.KeyguardManager) com.yunke.enterprise.service.common.AppEnv.getContext().getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (int v0_5) {
            v0_5.printStackTrace();
            return 0;
        }
    }

    public static boolean isScreenOn(android.content.Context p1)
    {
        try {
            return ((android.os.PowerManager) p1.getSystemService("power")).isInteractive();
        } catch (int v1_4) {
            v1_4.printStackTrace();
            return 0;
        }
    }

    public static boolean isUnlockState()
    {
        if ((com.yunke.enterprise.service.common.manager.YkScreenManager.inKeyguardRestrictedInputMode()) || (!com.yunke.enterprise.service.common.manager.YkScreenManager.isScreenOn(com.yunke.enterprise.service.common.AppEnv.getContext()))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }
}
