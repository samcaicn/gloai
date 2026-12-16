package com.oplus.wrapper.provider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DeviceConfig {
    private DeviceConfig() {
    }

    public static boolean getBoolean(String namespace, String name, boolean defaultValue) {
        return android.provider.DeviceConfig.getBoolean(namespace, name, defaultValue);
    }
}
