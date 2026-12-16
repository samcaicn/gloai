package com.android.internal.telephony;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.telephony.Rlog;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusSmsDispatchersController extends IOplusCommonFeature {
    public static final IOplusSmsDispatchersController DEFAULT = new IOplusSmsDispatchersController() { // from class: com.android.internal.telephony.IOplusSmsDispatchersController.1
    };
    public static final String TAG = "IOplusSmsDispatchersController";

    default void handleSatelliteSmsStatusReport(String str, byte[] bArr) {
    }

    default boolean isSmsAllowed(String str, String str2, PendingIntent pendingIntent) {
        return true;
    }

    default boolean isSmsAllowed(String str, String str2, ArrayList<PendingIntent> arrayList) {
        return true;
    }

    default void oemSendData(Context context, String str) {
    }

    default void sendMultipartTextOem(String str, String str2, ArrayList<String> arrayList, ArrayList<PendingIntent> arrayList2, ArrayList<PendingIntent> arrayList3, Uri uri, String str3, boolean z, int i, boolean z2, int i2, long j, int i3) {
    }

    default void sendTextOem(String str, String str2, String str3, PendingIntent pendingIntent, PendingIntent pendingIntent2, Uri uri, String str4, boolean z, int i, boolean z2, int i2, boolean z3, long j, int i3) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusSmsDispatchersController;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default boolean isCdmaMo(SmsDispatchersController smsDispatchersController) {
        boolean isCdmaMo = smsDispatchersController.isCdmaMo();
        Rlog.d(TAG, "isCdmaMo=" + isCdmaMo);
        return isCdmaMo;
    }
}
