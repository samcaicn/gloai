package com.android.internal.telephony;

import android.os.Handler;
import android.os.Message;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusNetworkManager extends IOplusCommonFeature {
    public static final IOplusNetworkManager DEFAULT = new IOplusNetworkManager() { // from class: com.android.internal.telephony.IOplusNetworkManager.1
    };
    public static final String TAG = "IOplusNetworkManager";

    default int changeFastRecovRAT(int i, int i2) {
        return i2;
    }

    default boolean getAnchorCellInfo(Phone phone, Message message) {
        return false;
    }

    default void getCurrentPOLList(int i, Message message) {
    }

    default void getEcholocateMetrics(Phone phone, int i, Message message) {
    }

    default boolean getManualSearchingStatus() {
        return false;
    }

    default void getPOLCapability(int i, Message message) {
    }

    default boolean is2gForbidden(int i) {
        return false;
    }

    default boolean isAllowedSetNetworkType(int i, int i2, long j) {
        return false;
    }

    default boolean isCapabilitySwitching() {
        return false;
    }

    default boolean isNeedNotifyDisplayinfo(int i, TelephonyDisplayInfo telephonyDisplayInfo) {
        return false;
    }

    default boolean isNeedUseNetworktype() {
        return false;
    }

    default boolean isRegionLockNrSupported() {
        return true;
    }

    default void notifyServiceStateChanged(int i, ServiceState serviceState, ServiceState serviceState2) {
    }

    default void oemCountGetCellInfo(int i, int i2, String str) {
    }

    default void oemCountModemActivityData(int i, long j, int[] iArr, int[] iArr2) {
    }

    default void oemCountUnsolMsg(int i) {
    }

    default TelephonyDisplayInfo oplusUpdateTelephonyDisplayInfo(TelephonyDisplayInfo telephonyDisplayInfo, DisplayInfoController displayInfoController, NetworkTypeController networkTypeController, int i) {
        return telephonyDisplayInfo;
    }

    default void registerForDsdaStateChanged(Handler handler, int i, int i2) {
    }

    default void registerServiceStateChanged(IOplusSsChangedListener iOplusSsChangedListener) {
    }

    default void savePreferrdNetworkType(int i) {
    }

    default boolean sendPsDetachAttach(Phone phone, Message message) {
        return false;
    }

    default void setManualSearchingStatus(boolean z) {
    }

    default void setPOLEntry(int i, int i2, String str, int i3, Message message) {
    }

    default void unregisterServiceStateChanged(IOplusSsChangedListener iOplusSsChangedListener) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusNetworkManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
