package com.android.internal.telephony.gsm;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Message;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusGsmSMSDispatcher extends IOplusCommonFeature {
    public static final IOplusGsmSMSDispatcher DEFAULT = new IOplusGsmSMSDispatcher() { // from class: com.android.internal.telephony.gsm.IOplusGsmSMSDispatcher.1
    };
    public static final String TAG = "IOplusGsmSMSDispatcher";

    default boolean isImsEx(boolean z) {
        return z;
    }

    default boolean isPhoneIccChanged(Message message, Phone phone) {
        return true;
    }

    default boolean isSatelliteInservice() {
        return false;
    }

    default void sendMultipartTextOem(String str, String str2, ArrayList<String> arrayList, ArrayList<PendingIntent> arrayList2, ArrayList<PendingIntent> arrayList3, Uri uri, String str3, boolean z, int i, boolean z2, int i2, long j, int i3) {
    }

    default void sendTextOem(String str, String str2, String str3, PendingIntent pendingIntent, PendingIntent pendingIntent2, Uri uri, String str4, boolean z, int i, boolean z2, int i2, boolean z3, long j, int i3) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusGsmSMSDispatcher;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
