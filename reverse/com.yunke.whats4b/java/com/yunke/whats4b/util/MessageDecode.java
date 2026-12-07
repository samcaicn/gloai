package com.yunke.whats4b.util;
public class MessageDecode {
    private static final String TAG = "MessageDecode";
    public String imeiID;
    public int imeiLen;

    public MessageDecode(String p1)
    {
        this.imeiID = p1;
        this.imeiLen = p1.length();
        return;
    }

    public boolean isChinese(byte p1)
    {
        if ((p1 & 128) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public String msgDecode(byte[] p7)
    {
        try {
            String v0_1 = this.imeiID.getBytes();
            String v1_4 = new byte[p7.length];
            int v2 = 0;
            int v3 = 0;
        } catch (String v7_2) {
            com.yunke.util.YunkeLog.e("MessageDecode", new StringBuilder().append("msgDecode caught > ").append(v7_2.toString()).toString(), v7_2);
            String v7_1 = "";
            return v7_1;
        }
        while (v2 < p7.length) {
            v1_4[v2] = ((byte) (p7[v2] ^ v0_1[(v3 % this.imeiLen)]));
            v3++;
            v2++;
        }
        v7_1 = new String(v1_4);
        return v7_1;
    }

    public String nameDecode(String p8)
    {
        if ((!android.text.TextUtils.isEmpty(p8)) && (!"null".equals(p8))) {
            try {
                String v0_8 = p8.toCharArray();
                String v2_1 = this.imeiID.toCharArray();
                char[] v3_1 = new char[p8.length()];
                int v4 = 0;
            } catch (String v8_3) {
                com.yunke.util.YunkeLog.e("MessageDecode", new StringBuilder().append("nameDecode caught > ").append(v8_3.toString()).toString(), v8_3);
            }
            while (v4 < p8.length()) {
                v3_1[v4] = ((char) (v0_8[v4] ^ v2_1[(v4 % this.imeiID.length())]));
                v4++;
            }
            return new String(v3_1);
        }
        return "";
    }

    public String timeDecode(String p6)
    {
        try {
            String v6_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date((Long.parseLong(p6) * 1000)));
        } catch (String v6_2) {
            v6_2.printStackTrace();
            v6_1 = "1970-01-01 08:00:00";
        }
        return v6_1;
    }

    public String uinDecode(String p8)
    {
        if ((!android.text.TextUtils.isEmpty(p8)) && (!"null".equals(p8))) {
            try {
                String v8_4 = p8.getBytes();
                String v0_2 = this.imeiID.getBytes();
                String v2_1 = new byte[v8_4.length];
                int v3 = 0;
                int v4 = 0;
            } catch (String v8_3) {
                com.yunke.util.YunkeLog.e("MessageDecode", new StringBuilder().append("uinDecode caught > ").append(v8_3.toString()).toString(), v8_3);
            }
            while (v3 < v8_4.length) {
                v2_1[v3] = ((byte) (v8_4[v3] ^ v0_2[(v4 % this.imeiLen)]));
                v4++;
                v3++;
            }
            return new String(v2_1);
        }
        return "";
    }
}
