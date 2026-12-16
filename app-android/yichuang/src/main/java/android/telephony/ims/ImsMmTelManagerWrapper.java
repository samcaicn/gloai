package android.telephony.ims;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsMmTelManagerWrapper {
    public static boolean isCapable(ImsMmTelManager manager, int capability, int imsRegTech) {
        return manager.isCapable(capability, imsRegTech);
    }

    public static ImsMmTelManager createForSubscriptionId(int subId) {
        return ImsMmTelManager.createForSubscriptionId(subId);
    }

    public static void setAdvancedCallingSettingEnabled(ImsMmTelManager manager, boolean isEnabled) {
        manager.setAdvancedCallingSettingEnabled(isEnabled);
    }

    public static int getVoWiFiRoamingModeSetting(ImsMmTelManager manager) {
        return manager.getVoWiFiRoamingModeSetting();
    }

    public static void setVoWiFiSettingEnabled(ImsMmTelManager manager, boolean isEnabled) {
        manager.setVoWiFiSettingEnabled(isEnabled);
    }
}
