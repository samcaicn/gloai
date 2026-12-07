package com.yunke.enterprise.service.common.phone;
public class EmmTelephoneManager {
    private static final int SLOT_INDEX_SIM_CARD_1 = 0;
    private static final int SLOT_INDEX_SIM_CARD_2 = 1;
    private static final String TAG = "EmmTelephoneManager";

    public EmmTelephoneManager()
    {
        return;
    }

    public static android.telecom.PhoneAccountHandle getPhoneAccountHandleForSubscriptionId(android.content.Context p3, int p4)
    {
        try {
            int v3_4 = ((android.telephony.TelephonyManager) p3.getSystemService("phone"));
        } catch (int v3_6) {
            B2.a.C(v3_6, B2.a.p(p4, "getPhoneAccountHandleForSubscriptionId error:", " | "), "EmmTelephoneManager");
            return 0;
        }
        if (v3_4 == 0) {
            return 0;
        } else {
            reflect.Method v0_3 = v3_4.getClass().getDeclaredMethod("getPhoneAccountHandleForSubscriptionId", new Class[] {Integer.TYPE}));
            v0_3.setAccessible(1);
            return ((android.telecom.PhoneAccountHandle) v0_3.invoke(v3_4, new Object[] {Integer.valueOf(p4)})));
        }
    }

    public static String getTelephonyLineNumber(android.content.Context p0, int p1)
    {
        return com.yunke.enterprise.service.common.phone.TelephonyImpl.getTelephonyLineNumber(p0, p1);
    }
}
