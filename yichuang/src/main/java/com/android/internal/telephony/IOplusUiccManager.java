package com.android.internal.telephony;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.android.internal.telephony.cat.CatCmdMessage;
import com.android.internal.telephony.cat.CatService;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.uicc.AdnRecord;
import com.android.internal.telephony.uicc.AnswerToReset;
import com.android.internal.telephony.uicc.IccCardApplicationStatus;
import com.android.internal.telephony.uicc.IccCardStatus;
import com.android.internal.telephony.uicc.IccFileHandler;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.IsimRecords;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccProfile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusUiccManager extends IOplusCommonFeature {
    public static final int CARD_NOT_PRESENT = -2;
    public static final IOplusUiccManager DEFAULT = new IOplusUiccManager() { // from class: com.android.internal.telephony.IOplusUiccManager.1
    };
    public static final int INVALID_STATE = -1;
    public static final String KEY_IMS_NUMBER_FOR_SUB = "key_ims_number_for_sub";
    public static final int NOT_PROVISIONED = 0;
    public static final int PROVISIONED = 1;
    public static final String TAG = "IOplusUiccManager";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface IOplusUiccManagerCallback {
        int getValidAddNumCount();

        int getValidEmailCount();

        void setValidAddNumCount(int i);

        void setValidEmailCount(int i);
    }

    default boolean allowUpdateImsServiceConfig(int i) {
        return false;
    }

    default void broadcastManualProvisionStatusChanged(Context context, int i, int i2) {
    }

    default void broadcastSimCardTypeReady(Context context, String str, String str2, int i) {
    }

    default int calculateDataSubId(Context context) {
        return -1;
    }

    default boolean checkEfCfis(IccRecords iccRecords) {
        return false;
    }

    default void checkEmailAndAnrNumber(AdnRecord adnRecord, AdnRecord adnRecord2, int i, IOplusUiccManagerCallback iOplusUiccManagerCallback) {
    }

    default void checkRadioRegister(UiccController uiccController, CommandsInterface[] commandsInterfaceArr) {
    }

    default void checkSoftSimCard(Context context) {
    }

    default void cleanDuplicateRecords(Cursor cursor, ContentResolver contentResolver) {
    }

    default void clearVoiceSubId(Context context) {
    }

    default void enableHypnusAction() {
    }

    default void enableHypnusAction(String str, int i) {
    }

    default String get5GEonsIfExist(IccRecords iccRecords, String str, int i, boolean z) {
        return null;
    }

    default int getAdnIndex() {
        return -1;
    }

    default int[] getAllOtherSameIccidSlot(String str, int i) {
        return null;
    }

    default int getCardIdByRemovableEsim() {
        return 0;
    }

    default int getCardType(int i) {
        return -1;
    }

    default int getCardType(String str, String str2) {
        return -1;
    }

    default int getCarrierRetryInterval() {
        return 0;
    }

    default byte[] getEfPsismsc(IsimRecords isimRecords) {
        return null;
    }

    default String getEonsIfExist(IccRecords iccRecords, String str, int i, boolean z) {
        return null;
    }

    default boolean getIccFdnAvailable(IccRecords iccRecords, int i) {
        return false;
    }

    default String getIccid(int i) {
        return null;
    }

    default String getImsNumberForSub(Context context, int i) {
        return null;
    }

    default String getIsimGbabp(IsimRecords isimRecords) {
        return null;
    }

    default String getIsimImpiForSubscriber(int i) {
        return null;
    }

    default String getMvnoMatchType(IccRecords iccRecords, int i) {
        return null;
    }

    default IccCardStatus.CardState getOemCardState(int i) {
        return null;
    }

    default void getPhbRecordInfo(Message message) {
    }

    default int getPreferedRsimSlot() {
        return -1;
    }

    default String getSIMCPHSOns(IccRecords iccRecords) {
        return null;
    }

    default int getSimOnOffState(int i) {
        return -1;
    }

    default boolean getSlotRemovable(int i) {
        return true;
    }

    default int getSoftSimCardSlotId() {
        return -1;
    }

    default String getSpNameInEfSpn(IccRecords iccRecords, int i) {
        return null;
    }

    default String getSpnByNumeric(String str, boolean z, Context context) {
        return null;
    }

    default String getSpnByPattern(int i, String str) {
        return null;
    }

    default Object getVsimEvent(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        return null;
    }

    default void handleCotaSimLoaded(Phone phone) {
    }

    default boolean hasModemPhbEnhanceCapability(IccFileHandler iccFileHandler) {
        return false;
    }

    default boolean ifInterceptPopupTextMsg(CatCmdMessage catCmdMessage, CatService catService) {
        return false;
    }

    default void importindex(int i) {
    }

    default void initUiccController(Context context) {
    }

    default boolean isCT3GCard(int i) {
        return false;
    }

    default boolean isCardExistWithoutPIN(int i) {
        return false;
    }

    default boolean isCarrierConfigNotReady(int i) {
        return false;
    }

    default boolean isCtCard(Phone phone) {
        return false;
    }

    default boolean isNeedAddSubInfo(Context context, int i) {
        return false;
    }

    default boolean isNot4GCard(int i) {
        return false;
    }

    default String isOperatorMvnoForEfPnn(IccRecords iccRecords, int i) {
        return null;
    }

    default String isOperatorMvnoForImsi(IccRecords iccRecords, int i) {
        return null;
    }

    default boolean isPhbReady(Phone phone) {
        return false;
    }

    default boolean isRecordsDoNotExist(String str, int i, Cursor cursor) {
        return false;
    }

    default boolean isSimPowerDown(Context context) {
        return false;
    }

    default boolean isSimProtectContact(Context context, String str) {
        return false;
    }

    default boolean isSimProtectSms(Context context, String str) {
        return false;
    }

    default boolean isSkipAllApplicationsReady() {
        return false;
    }

    default boolean isSoftSimSubId(int i) {
        return false;
    }

    default boolean isTextEqual(int i, String str, Context context) {
        return false;
    }

    default boolean isUiccSlotForbid(int i) {
        return false;
    }

    default boolean isUsimWithCsim(int i) {
        return false;
    }

    default boolean isValidAtr(int i) {
        return false;
    }

    default boolean isVsimEnabled(int i) {
        return false;
    }

    default void makeOplusUiccCardProvisioner(Context context, CommandsInterface[] commandsInterfaceArr) {
    }

    default boolean mvnoMatches(int i, int i2, String str, IccRecords iccRecords) {
        return false;
    }

    default boolean needSkipCheckFdnListForSms(int i, Context context) {
        return false;
    }

    default boolean needUpdateSubInfoForIccidRefresh(Context context, int i) {
        return false;
    }

    default MatrixCursor oemMSimAdnCapacity(int i) {
        return null;
    }

    default MatrixCursor oemMixSimAllSpace(Context context, Uri uri) {
        return null;
    }

    default MatrixCursor oemMixSimNameLen(Context context, Uri uri) {
        return null;
    }

    default MatrixCursor oemMixSimUsedSpace(Context context, Uri uri) {
        return null;
    }

    default AdnRecord oplusGetAndRecordByIndexUsingSubId(int i, int i2, int i3) {
        return null;
    }

    default void registerForVsimIndication(Handler handler, int i, Object obj, int i2) {
    }

    default void resetDisplayNameIfNeed(Context context, int i) {
    }

    default boolean sendVsimNotification(int i, int i2, int i3, Message message, int i4) {
        return false;
    }

    default boolean sendVsimOperation(int i, int i2, int i3, int i4, byte[] bArr, Message message, int i5) {
        return false;
    }

    default void setIsimGbabp(IsimRecords isimRecords, String str, Message message) {
    }

    default void setOemCardState(int i, IccCardStatus.CardState cardState) {
    }

    default void setOperatorSwitchEnable(Context context, boolean z) {
    }

    default void setPhoneUx(int i) {
    }

    default void setSimKeyLogAddSubInfo(int i) {
    }

    default void setSimKeyLogPrivilegeLoaded(int i) {
    }

    default boolean specialProcessForLockState(Intent intent, int i) {
        return false;
    }

    default CatCmdMessage syncCurrentCmd(CatCmdMessage catCmdMessage, CatCmdMessage catCmdMessage2, CatService catService, int i) {
        return catCmdMessage;
    }

    default void turnOffHotspot(Context context, int i) {
    }

    default void unregisterForVsimIndication(Handler handler, int i) {
    }

    default void updateDataSubId(Context context) {
    }

    default void updateIccRecords(IccRecords iccRecords, Context context, IccCardApplicationStatus.AppType appType, UiccProfile uiccProfile) {
    }

    default void updateImsNumberForSub(Context context, int i, String str) {
    }

    default void updateMccmncAdvance(String str, int i) {
    }

    default boolean updateMsisdnToSim(Context context, String str, int i, Phone phone) {
        return false;
    }

    default void updateNumberForSubInfo(Context context, int i) {
    }

    default void updateSimAtr(int i, AnswerToReset answerToReset) {
    }

    default String updateSimNameIfNeed(Context context, int i, int i2, String str, String str2) {
        return str2;
    }

    default void updateSimNameIfSimDisabled(Context context, int i, String str) {
    }

    default void updateSubscriptionInfoByIccIdExt(Context context, String[] strArr) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusUiccManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getOemOperator(Context context, String str) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getCarrierName(Context context, String str, String str2, String str3, int i) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getCardTypeName(String str, String str2) {
        return "UNKNOWN";
    }

    default IccCardApplicationStatus.PersoSubState PersoSubstateFromRILInt(int i) {
        return IccCardApplicationStatus.PersoSubState.PERSOSUBSTATE_UNKNOWN;
    }
}
