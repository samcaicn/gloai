package com.yunke.enterprise.service.common.telephoney;
public class SimCardUtils {
    private static final String TAG = "SimCardUtils";

    public SimCardUtils()
    {
        return;
    }

    public static int getCallState(android.content.Context p6, int p7)
    {
        try {
            Object v0_2 = p6.getSystemService("phone_msim");
        } catch (int v6_7) {
            com.elvishew.xlog.XLog$Log.e("SimCardUtils", new StringBuilder("getCallState err: ").append(v6_7).toString(), v6_7);
            return -1;
        }
        if (v0_2 == null) {
            v0_2 = p6.getSystemService("phone");
        }
        int v6_2 = v0_2.getClass();
        Class[] v3 = new Class[1];
        v3[0] = Integer.TYPE;
        int v6_3 = v6_2.getDeclaredMethod("getCallState", v3);
        v6_3.setAccessible(1);
        Object[] v1_1 = new Object[1];
        v1_1[0] = Integer.valueOf(p7);
        return ((Integer) v6_3.invoke(v0_2, v1_1)).intValue();
    }

    public static int getSlotIdFromCalling(android.content.Context p8)
    {
        String v1_4 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getSubIdFromSlotId(p8, 0);
        if (v1_4 != -1) {
            StringBuilder v5_2 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getCallState(p8, v1_4);
            com.elvishew.xlog.XLog$Log.d("SimCardUtils", new StringBuilder("getSlotIdFromCalling subId1: ").append(v1_4).append(" callState: ").append(v5_2).toString());
            if ((v5_2 != -1) && (v5_2 != null)) {
                return 0;
            }
        }
        String v1_5 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getSubIdFromSlotId(p8, 1);
        if (v1_5 != -1) {
            int v8_1 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getCallState(p8, v1_5);
            com.elvishew.xlog.XLog$Log.d("SimCardUtils", new StringBuilder("getSlotIdFromCalling subId2: ").append(v1_5).append(" callState: ").append(v8_1).toString());
            if ((v8_1 != -1) && (v8_1 != 0)) {
                return 1;
            }
        }
        return -1;
    }

    public static int getSubIdFromSlotId(android.content.Context p2, int p3)
    {
        int v2_3 = ((android.telephony.SubscriptionManager) p2.getSystemService("telephony_subscription_service"));
        if (v2_3 != 0) {
            int v2_4 = v2_3.getActiveSubscriptionInfoForSimSlotIndex(p3);
            if (v2_4 != 0) {
                int v2_1 = v2_4.getSubscriptionId();
                com.elvishew.xlog.XLog$Log.d("SimCardUtils", new StringBuilder("getSubIdFromSlotId slotId: ").append(p3).append(" subId: ").append(v2_1).toString());
                return v2_1;
            }
        }
        return -1;
    }
}
