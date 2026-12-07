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
            String v0_5 = ((android.telecom.TelecomManager) p2.getSystemService("telecom"));
        } catch (String v2_7) {
            com.elvishew.xlog.XLog$Log.e("TelephonyImpl", new StringBuilder("getLine1Number error:").append(p3).append(" | ").append(v2_7.getMessage()).toString());
            return 0;
        }
        if ((v0_5 == null) || (androidx.core.app.ActivityCompat.checkSelfPermission(p2, "android.permission.READ_PHONE_STATE") != 0)) {
            return 0;
        } else {
            return v0_5.getLine1Number(p3);
        }
    }

    public static String getTelephonyLineNumber(android.content.Context p5, int p6)
    {
        if (p6 >= null) {
            try {
                String v1_8 = android.telephony.SubscriptionManager.from(p5).getActiveSubscriptionInfo(p6);
            } catch (String v1_0) {
                com.elvishew.xlog.XLog$Log.e("TelephonyImpl", new StringBuilder("getTelephonyLineNumber getActiveSubscriptionInfo err: ").append(v1_0).toString());
                String v1_5 = ((android.telephony.TelephonyManager) p5.getSystemService("phone"));
                if (v1_5 != null) {
                    String v1_7 = com.yunke.enterprise.service.common.phone.TelephonyImpl.invokeTelephonyMethod(v1_5, "getLine1Number", Integer.TYPE, Integer.valueOf(p6));
                    if (android.text.TextUtils.isEmpty(v1_7)) {
                        if (android.os.Build$VERSION.SDK_INT >= 29) {
                            android.telecom.PhoneAccountHandle v6_1 = com.yunke.enterprise.service.common.phone.EmmTelephoneManager.getPhoneAccountHandleForSubscriptionId(p5, p6);
                            if (v6_1 != null) {
                                v1_7 = com.yunke.enterprise.service.common.phone.TelephonyImpl.getLine1Number(p5, v6_1);
                            }
                        }
                        if (android.text.TextUtils.isEmpty(v1_7)) {
                            return 0;
                        } else {
                            return v1_7;
                        }
                    } else {
                        return v1_7;
                    }
                } else {
                    return 0;
                }
            }
            if (v1_8 != null) {
                if (android.text.TextUtils.isEmpty(v1_8.getNumber())) {
                } else {
                    return v1_8.getNumber();
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static String invokeTelephonyMethod(android.telephony.TelephonyManager p3, String p4, Class p5, Object p6)
    {
        try {
            Class[] v1_1 = new Class[1];
            v1_1[0] = p5;
            reflect.Method v4_1 = android.telephony.TelephonyManager.getDeclaredMethod(p4, v1_1);
        } catch (int v3_4) {
            v3_4.printStackTrace();
            return 0;
        }
        if (v4_1 == null) {
            return 0;
        } else {
            return ((String) v4_1.invoke(p3, new Object[] {p6})));
        }
    }
}
