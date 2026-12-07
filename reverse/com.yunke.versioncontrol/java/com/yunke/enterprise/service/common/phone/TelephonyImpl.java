package com.yunke.enterprise.service.common.phone;
public class TelephonyImpl {
    private static final String TAG = "TelephonyImpl";

    public TelephonyImpl()
    {
        return;
    }

    private static String getLine1Number(android.content.Context p2, android.telecom.PhoneAccountHandle p3)
    {
        try {
            StringBuilder v0_4 = ((android.telecom.TelecomManager) p2.getSystemService("telecom"));
        } catch (String v2_4) {
            StringBuilder v0_2 = new StringBuilder("getLine1Number error:");
            v0_2.append(p3);
            v0_2.append(" | ");
            B2.a.C(v2_4, v0_2, "TelephonyImpl");
            return 0;
        }
        if ((v0_4 == null) || (D.j.a(p2, "android.permission.READ_PHONE_STATE") != 0)) {
            return 0;
        } else {
            return v0_4.getLine1Number(p3);
        }
    }

    public static String getTelephonyLineNumber(android.content.Context p6, int p7)
    {
        if (p7 >= null) {
            try {
                String v1_7 = android.telephony.SubscriptionManager.from(p6).getActiveSubscriptionInfo(p7);
            } catch (String v1_0) {
                int v2_2 = new StringBuilder("getTelephonyLineNumber getActiveSubscriptionInfo err: ");
                v2_2.append(v1_0);
                com.elvishew.xlog.XLog$Log.e("TelephonyImpl", v2_2.toString());
                String v1_4 = ((android.telephony.TelephonyManager) p6.getSystemService("phone"));
                if (v1_4 != null) {
                    String v1_6 = com.yunke.enterprise.service.common.phone.TelephonyImpl.invokeTelephonyMethod(v1_4, "getLine1Number", Integer.TYPE, Integer.valueOf(p7));
                    if (android.text.TextUtils.isEmpty(v1_6)) {
                        if (android.os.Build$VERSION.SDK_INT >= 29) {
                            android.telecom.PhoneAccountHandle v7_1 = com.yunke.enterprise.service.common.phone.EmmTelephoneManager.getPhoneAccountHandleForSubscriptionId(p6, p7);
                            if (v7_1 != null) {
                                v1_6 = com.yunke.enterprise.service.common.phone.TelephonyImpl.getLine1Number(p6, v7_1);
                            }
                        }
                        if (android.text.TextUtils.isEmpty(v1_6)) {
                            return 0;
                        } else {
                            return v1_6;
                        }
                    } else {
                        return v1_6;
                    }
                } else {
                    return 0;
                }
            }
            if (v1_7 != null) {
                if (android.text.TextUtils.isEmpty(v1_7.getNumber())) {
                } else {
                    return v1_7.getNumber();
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static String invokeTelephonyMethod(android.telephony.TelephonyManager p1, String p2, Class p3, Object p4)
    {
        try {
            reflect.Method v2_1 = android.telephony.TelephonyManager.getDeclaredMethod(p2, new Class[] {p3}));
        } catch (int v1_3) {
            v1_3.printStackTrace();
            return 0;
        }
        if (v2_1 == null) {
            return 0;
        } else {
            return ((String) v2_1.invoke(p1, new Object[] {p4})));
        }
    }
}
