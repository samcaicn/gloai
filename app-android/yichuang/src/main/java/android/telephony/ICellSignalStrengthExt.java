package android.telephony;

import android.net.wifi.WifiNetworkScoreCache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ICellSignalStrengthExt {
    public static final int[] DEFAULT_LTE_RSRP_THRESHOLD_ARRAY = {WifiNetworkScoreCache.INVALID_NETWORK_SCORE, -118, -108, -98};
    public static final int[] DEFAULT_NR_RSRP_THRESHOLD_ARRAY = {-110, -90, -80, -65};

    default int[] getRsrpThresholds(int[] rsrpThresholds) {
        return rsrpThresholds;
    }

    default boolean isLteRsrpThresholdsEqualsDefault(int[] rsrpThresholds) {
        return false;
    }

    default boolean isNrRsrpThresholdsEqualsDefault(int[] rsrpThresholds) {
        return false;
    }
}
