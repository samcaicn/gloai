package com.oplus.evolution;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface SatelliteConstants {
    public static final int AUDIO_ANTENNA_TYPE_DEF = 1;
    public static final int AUDIO_ANTENNA_TYPE_EARPIECE = 2;
    public static final int AUDIO_ANTENNA_TYPE_SPEAKER = 1;
    public static final String KEY_IS_SATELLITE_CALL = "is_satellite_call";
    public static final String KEY_SATELLITE_CALL_INDEX = "satellite_call_index";
    public static final String SATELLITE_CT_AUTO_REG_INTENT = "oplus.intent.action.satellite_ct_regist";
    public static final int SATELLITE_MODE_BD = 2;
    public static final int SATELLITE_MODE_TT = 1;
    public static final int SATELLITE_MODE_UNKNOWN = 0;
    public static final int SATELLITE_RADIO_FTM = 2;
    public static final int SATELLITE_RADIO_OFF = 0;
    public static final int SATELLITE_RADIO_ON = 10;
    public static final int SATELLITE_RADIO_UNAVAILBLE = 1;
    public static final int SATELLITE_TEMPERATURE_PA = 2;
    public static final int SATELLITE_TEMPERATURE_SHELL = 1;
    public static final int STATELLITE_CALL_IDLE = 0;
    public static final int STATELLITE_CALL_OFFHOOK = 2;
    public static final int STATELLITE_CALL_RINGING = 1;
    public static final int STATELLITE_SMS_IDLE = 0;
    public static final int STATELLITE_SMS_RECEIVING = 2;
    public static final int STATELLITE_SMS_SENDINGING = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteAudioAntennaType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteCallState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteRadioState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteSmsState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteTemperatureType {
    }
}
