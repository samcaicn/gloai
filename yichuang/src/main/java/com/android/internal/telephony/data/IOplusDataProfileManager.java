package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.os.Looper;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataProfileManager extends IOplusCommonFeature {
    public static final IOplusDataProfileManager DEFAULT = new IOplusDataProfileManager() { // from class: com.android.internal.telephony.data.IOplusDataProfileManager.1
    };
    public static final String TAG = "IOplusDataProfileManager";

    default void filterApnSettingsWithRadioCapability(ArrayList<ApnSetting> arrayList) {
    }

    @Nullable
    default ApnSetting getApnSettingForSliceNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        return null;
    }

    @Nullable
    default DataProfile getDataProfileForSliceNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        return null;
    }

    default String getImsi() {
        return null;
    }

    default int getMtu() {
        return 0;
    }

    default int getSliceApnType(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        return 0;
    }

    default int getSupportedSliceCap(DataProfile dataProfile) {
        return -1;
    }

    default List<DataProfile> handleSpecialDataProfile(List<DataProfile> list, @NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i, DataProfile dataProfile) {
        return list;
    }

    default boolean isAnyPreferredDataProfileExisting() {
        return false;
    }

    default boolean isApnLoaded() {
        return false;
    }

    default boolean isFdnConstraint() {
        return false;
    }

    default boolean isInstancePrepared() {
        return false;
    }

    default boolean isMmsBlock(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return false;
    }

    default boolean isMmsOverWifiSpecialApnNeed(@NonNull Phone phone, @NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        return false;
    }

    default boolean isSupportSliceCap(DataProfile dataProfile) {
        return false;
    }

    default boolean isUseDataService() {
        return true;
    }

    default DataProfile needSetPreferredApnAsInitApn(DataProfile dataProfile, DataProfile dataProfile2) {
        return dataProfile;
    }

    default boolean needSortPreferedAsFirstToModem(List<DataProfile> list, DataProfile dataProfile) {
        return false;
    }

    default boolean needToManualSelectApnForOperator(String str) {
        return false;
    }

    default boolean needToManualSelectApnOnUI(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return false;
    }

    default void oplusUpdateDataProfiles(List<DataProfile> list) {
    }

    default void registerEvents(Looper looper) {
    }

    default void reset() {
    }

    default boolean softFreeOperatorCheck() {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataProfileManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getOperatorNumeric() {
        return PhoneConfigurationManager.SSSS;
    }

    default String oplusGetOperatorNumeric() {
        return PhoneConfigurationManager.SSSS;
    }
}
