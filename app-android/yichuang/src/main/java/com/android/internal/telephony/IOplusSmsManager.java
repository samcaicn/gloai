package com.android.internal.telephony;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.telephony.SmsMessage;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSmsManager extends IOplusCommonFeature {
    public static final IOplusSmsManager DEFAULT = new IOplusSmsManager() { // from class: com.android.internal.telephony.IOplusSmsManager.1
    };
    public static final String TAG = "IOplusSmsManager";

    default void filterOutByPpl(Context context, String str, String str2, String str3, int i, boolean z) {
    }

    default void initRegisterSmsInfoExt(Handler handler, Phone phone) {
    }

    default void initUnregisterSmsInfoExt(Handler handler, Phone phone) {
    }

    default boolean oemCheck(String str, Context context) {
        return false;
    }

    default String oemGetPackageNameViaProcessId(Context context, String str) {
        return str;
    }

    default long oemGetUndeliveredSmsExpirationTime(PersistableBundle persistableBundle) {
        return 0L;
    }

    default boolean oemIsMtSmsBlock(Context context, String str) {
        return false;
    }

    default boolean oemIsMtSmsBlockByVirtualRemote(String str) {
        return false;
    }

    default int phonePrivacyLockCheck(byte[][] bArr, String str, Context context, int i) {
        return 0;
    }

    default void setRecpAddr(SmsMessage smsMessage) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSmsManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default Bundle oemGetMmsConfig(BaseBundle baseBundle) {
        return new Bundle();
    }

    default Boolean setPesistMsg() {
        return Boolean.TRUE;
    }

    default String getDesAddr() {
        return PhoneConfigurationManager.SSSS;
    }
}
