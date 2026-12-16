package android.telephony;

import android.annotation.SystemApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Telephony;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class CellBroadcastIntents {
    public static final String ACTION_AREA_INFO_UPDATED = "android.telephony.action.AREA_INFO_UPDATED";
    private static final String EXTRA_MESSAGE = "message";
    private static final String LOG_TAG = "CellBroadcastIntents";

    private CellBroadcastIntents() {
    }

    public static void sendSmsCbReceivedBroadcast(Context context, UserHandle user, SmsCbMessage smsCbMessage, BroadcastReceiver resultReceiver, Handler scheduler, int initialCode, int slotIndex) {
        Intent backgroundIntent = new Intent(Telephony.Sms.Intents.SMS_CB_RECEIVED_ACTION);
        backgroundIntent.putExtra(EXTRA_MESSAGE, smsCbMessage);
        putPhoneIdAndSubIdExtra(context, backgroundIntent, slotIndex);
        if (user != null) {
            context.createContextAsUser(user, 0).sendOrderedBroadcast(backgroundIntent, "android.permission.RECEIVE_SMS", "android:receive_sms", resultReceiver, scheduler, initialCode, (String) null, (Bundle) null);
        } else {
            context.sendOrderedBroadcast(backgroundIntent, "android.permission.RECEIVE_SMS", "android:receive_sms", resultReceiver, scheduler, initialCode, (String) null, (Bundle) null);
        }
    }

    private static void putPhoneIdAndSubIdExtra(Context context, Intent intent, int phoneId) {
        int subId = SubscriptionManager.getSubscriptionId(phoneId);
        if (subId != -1) {
            intent.putExtra("subscription", subId);
            intent.putExtra("android.telephony.extra.SUBSCRIPTION_INDEX", subId);
        }
        intent.putExtra("phone", phoneId);
        intent.putExtra("android.telephony.extra.SLOT_INDEX", phoneId);
    }
}
