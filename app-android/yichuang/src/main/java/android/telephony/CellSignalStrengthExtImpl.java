package android.telephony;

import android.os.SystemProperties;
import android.text.TextUtils;
import com.android.internal.telephony.OplusFeatureHelper;
import com.android.internal.telephony.OplusTelephonyProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CellSignalStrengthExtImpl implements ICellSignalStrengthExt {
    private static final String LOG_TAG = "CellSignalStrengthExtImpl";

    public CellSignalStrengthExtImpl() {
    }

    public CellSignalStrengthExtImpl(Object base) {
    }

    public int[] getRsrpThresholds(int[] rsrpThresholds) {
        String oplusRsrpThresholds = SystemProperties.get(OplusTelephonyProperties.PROPERTY_LTE_RSRP_THRESHOLDS, "");
        int[] thresholds = new int[0];
        if (!TextUtils.isEmpty(oplusRsrpThresholds)) {
            thresholds = convertStringToIntArray(oplusRsrpThresholds);
        }
        if (thresholds != null) {
            System.arraycopy(thresholds, 0, rsrpThresholds, 0, thresholds.length - 1);
        }
        return rsrpThresholds;
    }

    public static int[] convertStringToIntArray(String str) {
        if (str != null) {
            String[] split = str.split(",");
            int[] ret = new int[split.length];
            for (int i = 0; i < split.length; i++) {
                ret[i] = Integer.parseInt(split[i]);
            }
            return ret;
        }
        return null;
    }

    public boolean isLteRsrpThresholdsEqualsDefault(int[] rsrpThresholds) {
        if (!OplusFeatureHelper.getInstance().hasFeature("oplus.software.radio.use_customized_thresholds") || rsrpThresholds.length != DEFAULT_LTE_RSRP_THRESHOLD_ARRAY.length) {
            return false;
        }
        for (int i = 0; i < rsrpThresholds.length; i++) {
            if (rsrpThresholds[i] != DEFAULT_LTE_RSRP_THRESHOLD_ARRAY[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean isNrRsrpThresholdsEqualsDefault(int[] rsrpThresholds) {
        if (!OplusFeatureHelper.getInstance().hasFeature("oplus.software.radio.use_customized_thresholds") || rsrpThresholds.length != DEFAULT_NR_RSRP_THRESHOLD_ARRAY.length) {
            return false;
        }
        for (int i = 0; i < rsrpThresholds.length; i++) {
            if (rsrpThresholds[i] != DEFAULT_NR_RSRP_THRESHOLD_ARRAY[i]) {
                return false;
            }
        }
        return true;
    }
}
