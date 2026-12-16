package com.oplus.framework.flags;

import android.provider.DeviceConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class FeatureFlagsImpl implements FeatureFlags {
    private static boolean oplus_framework_is_cached = false;
    private static boolean coloros1500Toggle = true;
    private static boolean coloros1501Toggle = false;
    private static boolean coloros1510Toggle = false;

    private void load_overrides_oplus_framework() {
        try {
            DeviceConfig.Properties properties = DeviceConfig.getProperties("oplus_framework", new String[0]);
            coloros1500Toggle = properties.getBoolean(Flags.FLAG_COLOROS_1500_TOGGLE, true);
            coloros1501Toggle = properties.getBoolean(Flags.FLAG_COLOROS_1501_TOGGLE, false);
            coloros1510Toggle = properties.getBoolean(Flags.FLAG_COLOROS_1510_TOGGLE, false);
            oplus_framework_is_cached = true;
        } catch (NullPointerException e) {
            throw new RuntimeException("Cannot read value from namespace oplus_framework from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1500Toggle() {
        if (!oplus_framework_is_cached) {
            load_overrides_oplus_framework();
        }
        return coloros1500Toggle;
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1501Toggle() {
        if (!oplus_framework_is_cached) {
            load_overrides_oplus_framework();
        }
        return coloros1501Toggle;
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1510Toggle() {
        if (!oplus_framework_is_cached) {
            load_overrides_oplus_framework();
        }
        return coloros1510Toggle;
    }
}
