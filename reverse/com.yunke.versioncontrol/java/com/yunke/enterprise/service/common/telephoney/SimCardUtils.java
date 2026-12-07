package com.yunke.enterprise.service.common.telephoney;
public class SimCardUtils {
    private static final String TAG = "SimCardUtils";

    public SimCardUtils()
    {
        return;
    }

    public static int getCallState(android.content.Context p3, int p4)
    {
        try {
            Object v0_2 = p3.getSystemService("phone_msim");
        } catch (int v3_7) {
            Object[] v4_1 = new StringBuilder("getCallState err: ");
            v4_1.append(v3_7);
            com.elvishew.xlog.XLog$Log.e("SimCardUtils", v4_1.toString(), v3_7);
            return -1;
        }
        if (v0_2 == null) {
            v0_2 = p3.getSystemService("phone");
        }
        int v3_3 = v0_2.getClass().getDeclaredMethod("getCallState", new Class[] {Integer.TYPE}));
        v3_3.setAccessible(1);
        return ((Integer) v3_3.invoke(v0_2, new Object[] {Integer.valueOf(p4)}))).intValue();
    }

    public static int getSlotIdFromCalling(android.content.Context p8)
    {
        String v1_1 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getSubIdFromSlotId(p8, 0);
        if (v1_1 != -1) {
            StringBuilder v5_2 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getCallState(p8, v1_1);
            String v6_0 = new StringBuilder("getSlotIdFromCalling subId1: ");
            v6_0.append(v1_1);
            v6_0.append(" callState: ");
            v6_0.append(v5_2);
            com.elvishew.xlog.XLog$Log.d("SimCardUtils", v6_0.toString());
            if ((v5_2 != -1) && (v5_2 != null)) {
                return 0;
            }
        }
        String v1_2 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getSubIdFromSlotId(p8, 1);
        if (v1_2 != -1) {
            int v8_1 = com.yunke.enterprise.service.common.telephoney.SimCardUtils.getCallState(p8, v1_2);
            StringBuilder v5_1 = new StringBuilder("getSlotIdFromCalling subId2: ");
            v5_1.append(v1_2);
            v5_1.append(" callState: ");
            v5_1.append(v8_1);
            com.elvishew.xlog.XLog$Log.d("SimCardUtils", v5_1.toString());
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
                String v0_2 = new StringBuilder("getSubIdFromSlotId slotId: ");
                v0_2.append(p3);
                v0_2.append(" subId: ");
                v0_2.append(v2_1);
                com.elvishew.xlog.XLog$Log.d("SimCardUtils", v0_2.toString());
                return v2_1;
            }
        }
        return -1;
    }
}
