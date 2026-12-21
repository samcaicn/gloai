package com.android.internal.telephony;

import android.app.PendingIntent;
import android.net.Uri;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusImsSMSDispatcher extends IOplusCommonFeature {
    public static final IOplusImsSMSDispatcher DEFAULT = new IOplusImsSMSDispatcher() { // from class: com.android.internal.telephony.IOplusImsSMSDispatcher.1
    };
    public static final String TAG = "IOplusImsSMSDispatcher";

    default int customizeStatusfollowReasonCode(int i, int i2) {
        return i;
    }

    default boolean isAvailable() {
        return false;
    }

    default boolean isEmergencySmsSupport(String str) {
        return false;
    }

    default boolean isFallbackSmsNotAllowInRoaming() {
        return false;
    }

    default void sendMultipartTextOem(String str, String str2, ArrayList<String> arrayList, ArrayList<PendingIntent> arrayList2, ArrayList<PendingIntent> arrayList3, Uri uri, String str3, boolean z, int i, boolean z2, int i2, long j, int i3) {
    }

    default void sendTextOem(String str, String str2, String str3, PendingIntent pendingIntent, PendingIntent pendingIntent2, Uri uri, String str4, boolean z, int i, boolean z2, int i2, boolean z3, long j, int i3) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusImsSMSDispatcher;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default boolean isAvailable(ImsSmsDispatcher imsSmsDispatcher) {
        return imsSmsDispatcher.isAvailable();
    }

    default boolean isEmergencySmsSupport(ImsSmsDispatcher imsSmsDispatcher, String str) {
        return imsSmsDispatcher.isEmergencySmsSupport(str);
    }

    default boolean isCdmaMo(ImsSmsDispatcher imsSmsDispatcher) {
        return imsSmsDispatcher.isCdmaMo();
    }
}
