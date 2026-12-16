package android.telephony.data;

import android.util.ArrayMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IApnSettingExt {
    default int oemGetApnTypesBitmaskFromString(String types, String operatorNumeric) {
        return 0;
    }

    default boolean oemMergeApnIgnoreProtocolType(ApnSetting firstApn, ApnSetting secondApn) {
        return false;
    }

    default boolean oemMergeApnIgnoreUserPasswordAuthType(ApnSetting firstApn, ApnSetting secondApn) {
        return false;
    }

    default boolean oemEqualsProfileId(int oldProfileId, int newProfileId) {
        return true;
    }

    default ArrayMap oemGetSliceApnTypeStringMap() {
        return new ArrayMap();
    }

    default ArrayMap oemGetSliceApnTypeIntMap() {
        return new ArrayMap();
    }
}
