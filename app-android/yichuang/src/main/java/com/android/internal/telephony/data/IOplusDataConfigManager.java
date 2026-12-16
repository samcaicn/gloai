package com.android.internal.telephony.data;

import android.os.PersistableBundle;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataConfigManager extends IOplusCommonFeature {
    public static final IOplusDataConfigManager DEFAULT = new IOplusDataConfigManager() { // from class: com.android.internal.telephony.data.IOplusDataConfigManager.1
    };
    public static final int ROAMING_DATA_SETTING_DEFAULT = 0;
    public static final int ROAMING_DATA_SETTING_ONE = 1;
    public static final int ROAMING_DATA_SETTING_UNIQUE = 2;
    public static final String TAG = "IOplusDataConfigManager";

    default String[] getApnsWithSameGID() {
        return null;
    }

    default long getAutoDataSwitchAvailabilityStabilityTimeThreshold() {
        return -1L;
    }

    default boolean getDataFdnSupported() {
        return false;
    }

    default boolean getDomesticRoamingConfig() {
        return false;
    }

    default boolean getHandleDialingDuringCall() {
        return true;
    }

    default boolean getInternationalRoamingConfig() {
        return false;
    }

    default int getMtuForTestSim() {
        return 0;
    }

    default long getPdpRejectRetryDelay() {
        return -1L;
    }

    default int getUniqueRoamingSettingConfig() {
        return 0;
    }

    default boolean getVolteIotFirewallConfig() {
        return false;
    }

    default boolean isApnFilteringWithRadioCapabilityRequired() {
        return false;
    }

    default boolean isPdpRejectConfigEnabled() {
        return false;
    }

    default boolean shouldSkipDataStall(String str) {
        return false;
    }

    default void updateExtendConfig(PersistableBundle persistableBundle) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataConfigManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default Set<Integer> getSkipRoamingOnIwlanApnTypes() {
        return new HashSet();
    }

    default String getPdpRejectDialogTitle() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getPdpRejectCauseUserAuthentication() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getPdpRejectCauseServiceNotSubscribed() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getPdpRejectCauseSamePdnNotAllowed() {
        return PhoneConfigurationManager.SSSS;
    }
}
