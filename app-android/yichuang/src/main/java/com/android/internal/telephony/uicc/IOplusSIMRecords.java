package com.android.internal.telephony.uicc;

import android.content.Context;
import android.os.Message;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSIMRecords extends IOplusCommonFeature {
    public static final IOplusSIMRecords DEFAULT = new IOplusSIMRecords() { // from class: com.android.internal.telephony.uicc.IOplusSIMRecords.1
    };
    public static final String TAG = "IOplusSIMRecords";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class OperatorName {
        public String sFullName;
        public String sShortName;
    }

    default boolean checkCdma3gCard() {
        return false;
    }

    default void dispose() {
    }

    default void fetchCPHSOns() {
    }

    default void fetchPnnAndOpl(byte[] bArr) {
    }

    default String get5GEonsIfExist(String str, int i, boolean z) {
        return null;
    }

    default String getBrandNumericForUnifyDevice(String str) {
        return null;
    }

    default OperatorName getEFpnnNetworkNames(int i) {
        return null;
    }

    default String getEonsIfExist(String str, int i, boolean z) {
        return null;
    }

    default String getMvnoMatchType() {
        return null;
    }

    default String getOperatorNumeric() {
        return null;
    }

    default void getPreferedOperatorList(Message message) {
    }

    default String getSIMCPHSOns() {
        return null;
    }

    default String getSpNameInEfSpn() {
        return null;
    }

    default void getSpnFsmInternal(Message message) {
    }

    default void handleEfPOLResponse(int i, byte[] bArr, Message message) {
    }

    default void handleFileUpdateExt(int i) {
    }

    default void handlePlmnListData(Message message, byte[] bArr, Throwable th) {
    }

    default void handleRefresh(IccRefreshResponse iccRefreshResponse) {
    }

    default void initSIMRecordsImpl(IccRecords iccRecords, Context context) {
    }

    default boolean isIccFdnAvailable() {
        return false;
    }

    default boolean isInitialized() {
        return false;
    }

    default String isOperatorMvnoForEfPnn() {
        return null;
    }

    default String isOperatorMvnoForImsi() {
        return null;
    }

    default boolean isPhbReady() {
        return false;
    }

    default void onAllRecordsLoaded() {
    }

    default void parseEFopl(ArrayList arrayList) {
    }

    default void parseEFpnn(ArrayList arrayList) {
    }

    default void processChangeRegion(Context context, int i) {
    }

    default void processImsiReadComplete(String str) {
    }

    default void sendUSKUBroadcast(Context context, String str, String str2) {
    }

    default void sendUnifyBroadcast(Context context, String str) {
    }

    default void setEfSST(byte[] bArr) {
    }

    default void setPOLEntry(String str, int i, int i2, Message message) {
    }

    default void setSimOperatorNumericForPhone() {
    }

    default void setSpnFromConfig(String str) {
    }

    default void updateMccMncConfiguration(String str) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSIMRecords;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getPrlVersion() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getFirstFullNameInEfPnn() {
        return PhoneConfigurationManager.SSSS;
    }
}
