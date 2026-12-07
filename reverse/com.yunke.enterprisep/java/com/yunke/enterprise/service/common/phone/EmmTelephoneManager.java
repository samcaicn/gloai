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
            int v6_5 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
        } catch (int v6_8) {
            String v7_2 = g.t("getPhoneAccountHandleForSubscriptionId error:", p7, " | ");
            v7_2.append(v6_8.getMessage());
            com.elvishew.xlog.XLog$Log.e("EmmTelephoneManager", v7_2.toString());
            return 0;
        }
        if (v6_5 == 0) {
            return 0;
        } else {
            reflect.Method v0_1 = v6_5.getClass();
            Class[] v3 = new Class[1];
            v3[0] = Integer.TYPE;
            reflect.Method v0_2 = v0_1.getDeclaredMethod("getPhoneAccountHandleForSubscriptionId", v3);
            v0_2.setAccessible(1);
            Object[] v1_1 = new Object[1];
            v1_1[0] = Integer.valueOf(p7);
            return ((android.telecom.PhoneAccountHandle) v0_2.invoke(v6_5, v1_1));
        }
    }

    public static String getTelephonyLineNumber(android.content.Context p0, int p1)
    {
        return com.yunke.enterprise.service.common.phone.TelephonyImpl.getTelephonyLineNumber(p0, p1);
    }
}
