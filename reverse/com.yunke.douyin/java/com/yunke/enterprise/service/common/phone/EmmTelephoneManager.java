package com.yunke.enterprise.service.common.phone;
public class EmmTelephoneManager {
    private static final int SLOT_INDEX_SIM_CARD_1 = 0;
    private static final int SLOT_INDEX_SIM_CARD_2 = 1;
    private static final String TAG = "EmmTelephoneManager";

    public EmmTelephoneManager()
    {
        return;
    }

    public static android.telecom.PhoneAccountHandle getPhoneAccountHandleForSubscriptionId(android.content.Context p6, int p7)
    {
        try {
            int v6_6 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
        } catch (int v6_9) {
            com.elvishew.xlog.XLog$Log.e("EmmTelephoneManager", new StringBuilder("getPhoneAccountHandleForSubscriptionId error:").append(p7).append(" | ").append(v6_9.getMessage()).toString());
            return 0;
        }
        if (v6_6 == 0) {
            return 0;
        } else {
            reflect.Method v0_2 = v6_6.getClass();
            Class[] v3 = new Class[1];
            v3[0] = Integer.TYPE;
            reflect.Method v0_3 = v0_2.getDeclaredMethod("getPhoneAccountHandleForSubscriptionId", v3);
            v0_3.setAccessible(1);
            Object[] v1_1 = new Object[1];
            v1_1[0] = Integer.valueOf(p7);
            return ((android.telecom.PhoneAccountHandle) v0_3.invoke(v6_6, v1_1));
        }
    }

    public static String getTelephonyLineNumber(android.content.Context p0, int p1)
    {
        return com.yunke.enterprise.service.common.phone.TelephonyImpl.getTelephonyLineNumber(p0, p1);
    }
}
