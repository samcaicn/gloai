package com.oplus.evolution;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteCallback {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface AudioAntennaTypeListener {
        void onAudioAntennaTypeChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface CallStateChangedListener {
        void onCallStateChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ModeCapabilityChangedListener {
        void onModeCapabilityChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ModeStateChangedListener {
        void onModeStateStateChanged(int i, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RadioStateChangedListener {
        void onRadioStateChanged(boolean z, boolean z2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RmscSendStatusListener {
        void onRsmcSendStatus(int i, RsmcSendStatus rsmcSendStatus);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcEnableListener {
        void onRsmcEnableStatus(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcKeyAuthResultListener {
        void onRsmcKeyAuthResult(int i, RsmcKeyAuthResult rsmcKeyAuthResult);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcOperatorChangedListener {
        void onRsmcOperatorStatus(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcProcessStateListener {
        void onRsmcProcessStateResult(boolean z, boolean z2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcReceiveSmcSmsListener {
        void onRsmcReceiveSmcSms(int i, RsmcReceiveSms rsmcReceiveSms);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcServiceStatusListener {
        void onRsmcServiceStatus(boolean z, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcStateInfoListener {
        void onRsmcStateInfo(RsmcStateInfo rsmcStateInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcSyncMailListener {
        void onRsmcSyncMailResult(int i, RsmcMailSynchronizeData[] rsmcMailSynchronizeDataArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RsmcSysStatusListener {
        void onRsmcSysStatus(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SatelliteNasInfoListener {
        void onNasInfoChanged(SatelliteNasInfo satelliteNasInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ServiceStateChangedListener {
        void onServiceStateChanged(SatelliteServiceState satelliteServiceState);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SignalStrengthChangedListener {
        void onSignalStrengthChanged(SatelliteSignalStrength satelliteSignalStrength);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SmsStateChangedListener {
        void onSmsStateChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface TemperatureChangedListener {
        void onTemperatureChanged(int i, double d);
    }
}
