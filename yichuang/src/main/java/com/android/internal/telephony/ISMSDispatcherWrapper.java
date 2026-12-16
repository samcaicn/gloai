package com.android.internal.telephony;

import android.app.PendingIntent;
import android.content.Context;
import com.android.internal.telephony.SMSDispatcher;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ISMSDispatcherWrapper {
    default void persistOrUpdateMessage(Context context, int i, int i2) {
    }

    default void sendData(String str, String str2, String str3, int i, byte[] bArr, PendingIntent pendingIntent, PendingIntent pendingIntent2, boolean z) {
    }

    default void sendMultipartTextOem(String str, ArrayList<String> arrayList, SMSDispatcher.SmsTracker[] smsTrackerArr) {
    }

    default void setTrackerPersistMessage(SMSDispatcher.SmsTracker smsTracker, boolean z) {
    }
}
