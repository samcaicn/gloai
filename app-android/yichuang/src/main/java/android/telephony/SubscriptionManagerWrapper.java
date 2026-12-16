package android.telephony;

import android.content.Context;
import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SubscriptionManagerWrapper {
    public static final String CROSS_SIM_CALLING_ENABLED = "cross_sim_calling_enabled";
    public static final int INVALID_PHONE_INDEX = -1;
    public static final Uri ADVANCED_CALLING_ENABLED_CONTENT_URI = SubscriptionManager.ADVANCED_CALLING_ENABLED_CONTENT_URI;
    public static final Uri WFC_ENABLED_CONTENT_URI = SubscriptionManager.WFC_ENABLED_CONTENT_URI;
    public static final Uri WFC_MODE_CONTENT_URI = SubscriptionManager.WFC_MODE_CONTENT_URI;
    public static final Uri WFC_ROAMING_MODE_CONTENT_URI = SubscriptionManager.WFC_ROAMING_MODE_CONTENT_URI;
    public static final Uri CROSS_SIM_ENABLED_CONTENT_URI = SubscriptionManager.CROSS_SIM_ENABLED_CONTENT_URI;

    public static int getIntegerSubscriptionProperty(int subscriptionId, String columnName, int defaultValue, Context context) {
        return SubscriptionManager.getIntegerSubscriptionProperty(subscriptionId, columnName, defaultValue, context);
    }

    public static boolean isValidPhoneId(int phoneId) {
        return SubscriptionManager.isValidPhoneId(phoneId);
    }

    public static boolean isValidSlotIndex(int slotIndex) {
        return SubscriptionManager.isValidSlotIndex(slotIndex);
    }

    public static int getDefaultVoicePhoneId() {
        return SubscriptionManager.getDefaultVoicePhoneId();
    }

    public static int getPhoneId(int subId) {
        return SubscriptionManager.getPhoneId(subId);
    }

    public static int getPreferredDataSubscriptionId(SubscriptionManager sm) {
        return sm.getPreferredDataSubscriptionId();
    }

    public static void setDefaultDataSubId(SubscriptionManager sm, int subId) {
        sm.setDefaultDataSubId(subId);
    }

    public static int[] getActiveSubscriptionIdList(SubscriptionManager sm) {
        return sm.getActiveSubscriptionIdList();
    }
}
