package com.yunke.whats4b.util;
public class WechatLocalContactManager {

    public WechatLocalContactManager()
    {
        return;
    }

    private static byte[] copyOfRange(byte[] p3, int p4, int p5)
    {
        String v0_0 = (p5 - p4);
        if (v0_0 < null) {
            throw new IllegalArgumentException(new StringBuilder().append(p4).append(">").append(p5).toString());
        } else {
            byte[] v5_1 = new byte[v0_0];
            System.arraycopy(p3, p4, v5_1, 0, Math.min((p3.length - p4), v0_0));
            return v5_1;
        }
    }

    public static String getRegion(byte[] p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        try {
            int v2_3 = p4[48];
        } catch (byte[] v4_5) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("WechatLocalContactManager getRegion caught exception -> ").append(v4_5.toString()).toString(), v4_5);
            return v0_1.toString();
        }
        if (v2_3 < 0) {
            v2_3 &= 255;
        }
        int v2_8 = ((v2_3 + 48) + 2);
        int v1_10 = p4[v2_8];
        if (v1_10 != 0) {
            int v2_0 = (v2_8 + 1);
            int v1_0 = (v1_10 + v2_0);
            if (v2_0 < v1_0) {
                v0_1.append(new String(com.yunke.whats4b.util.WechatLocalContactManager.copyOfRange(p4, v2_0, v1_0)));
                int v2_2 = (v1_0 + 2);
                int v1_1 = (v1_0 + 1);
                if (v2_2 < (p4[v1_1] + v2_2)) {
                    v0_1.append(" ");
                    v0_1.append(new String(com.yunke.whats4b.util.WechatLocalContactManager.copyOfRange(p4, v2_2, (p4[v1_1] + v2_2))));
                    return v0_1.toString();
                } else {
                    return v0_1.toString();
                }
            } else {
                return v0_1.toString();
            }
        } else {
            return v0_1.toString();
        }
    }
}
