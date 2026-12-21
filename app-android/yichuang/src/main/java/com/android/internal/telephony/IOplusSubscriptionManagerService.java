package com.android.internal.telephony;

import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSubscriptionManagerService extends IOplusCommonFeature {
    public static final IOplusSubscriptionManagerService DEFAULT = new IOplusSubscriptionManagerService() { // from class: com.android.internal.telephony.IOplusSubscriptionManagerService.1
    };
    public static final String TAG = "IOplusSubscriptionManagerService";

    default void handleSimAbsentExt(int i) {
    }

    default void handleSimLoadedExt(int i) {
    }

    default String handleSimLockedExt(int i) {
        return null;
    }

    default void handleSimMeLock(int i, String str) {
    }

    default void handleSimNotReadyExt(int i) {
    }

    default void handleSimReadyExt(int i) {
    }

    default boolean isInWhiteListForIdentityAccess(String str) {
        return false;
    }

    default boolean isNeedIgnoreReEnableSubinfo() {
        return false;
    }

    default boolean isSubscriptionSwitchedBySimRefresh(int i) {
        return false;
    }

    default boolean needUpdateSubscriptionInfo(int i) {
        return false;
    }

    default void notifySubscriptionsChanged() {
    }

    default boolean onCheckIfSubscriptionLoaded(int i) {
        return false;
    }

    default void onMultiSimConfigChanged(int i) {
    }

    default void onSubscriptionDatabaseManagerInitialized() {
    }

    default int setUiccApplicationsEnabledExt(boolean z, int i) {
        return -1;
    }

    default void updateSimName(int i, String str, int i2, SubscriptionInfoInternal subscriptionInfoInternal) {
    }

    default void updateSubscriptionExt(SubscriptionInfoInternal subscriptionInfoInternal, int i, int i2) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSubscriptionManagerService;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
