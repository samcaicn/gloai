package com.oplus.internal.evolution;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface EvolutionConstant {
    public static final int EVOLUTION_CAPABILITY_SATELLITE_CALL = 1;
    public static final int EVOLUTION_CAPABILITY_SATELLITE_DATA = 3;
    public static final int EVOLUTION_CAPABILITY_SATELLITE_SMS = 2;
    public static final int EVOLUTION_CAPABILITY_UNKNOWN = 0;
    public static final String HANDSET_THERMAL_THREHOLD_KEY = "satellite_handset_temp_threhold";
    public static final String NL_MODE_KEY = "networkless_mode_key";
    public static final String NL_SWITCH_KEY = "networkless_switch_key";
    public static final String PA_THREHOLD_KEY = "satellite_pa_temp_threhold";
    public static final String POWERSAVING_SUPER_THREHOLD_KEY = "satellite_powersaving_super_battery_threhold";
    public static final String POWERSAVING_THREHOLD_KEY = "satellite_powersaving_battery_threhold";
    public static final String SATELLITE_ACTIVE_SLOT = "satellite_active_slot";
    public static final String SATELLITE_AIRPLANE_MODE_ON = "satellite_airplane_mode_on";
    public static final int SATELLITE_RADIO_RESULT_FAILURE = 1;
    public static final int SATELLITE_RADIO_RESULT_SUCCESS = 0;
    public static final String SATELLITE_RADIO_STATE = "satellite_radio_state";
    public static final int SATELLITE_SIGNALSTRENGTH_MIDIUM = 2;
    public static final int SATELLITE_SIGNALSTRENGTH_STRONG = 3;
    public static final int SATELLITE_SIGNALSTRENGTH_UNKNOWN = 0;
    public static final int SATELLITE_SIGNALSTRENGTH_WEKAEN = 1;
    public static final String SCREEN_OFF_THREHOLD_KEY = "satellite_screen_off_temp_threhold";
    public static final String SERVICE_NAME = "evolution";
    public static final String SHELL_THREHOLD_KEY = "satellite_shell_temp_threhold";
    public static final String SILICON_BATTERY_SATELLITE_THREHOLD_KEY = "silicon_battery_satellite_threhold";
    public static final String TOAST_INTERVAL_KEY = "satellite_pa_toast_interval";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface EvolutionCapability {
    }
}
