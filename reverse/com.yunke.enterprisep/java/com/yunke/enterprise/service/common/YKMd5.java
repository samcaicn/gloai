package com.yunke.enterprise.service.common;
public class YKMd5 {
    private static final char[] hexDigits;

    public static YKMd5()
    {
        char[] v0_1 = new char[16];
        v0_1 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
        com.yunke.enterprise.service.common.YKMd5.hexDigits = v0_1;
        return;
    }

    public YKMd5()
    {
        return;
    }

    public static String MD5(String p1)
    {
        try {
            int v0_1 = java.security.MessageDigest.getInstance("MD5");
        } catch (int v0_2) {
            v0_2.printStackTrace();
            v0_1 = 0;
        }
        v0_1.reset();
        return com.yunke.enterprise.service.common.YKMd5.byteToString(v0_1.digest(p1.getBytes()));
    }

    public static String byteToString(byte[] p8)
    {
        int v0 = p8.length;
        char[] v1_1 = new char[(v0 * 2)];
        int v2 = 0;
        int v3 = 0;
        while (v2 < v0) {
            char v4_2 = p8[v2];
            int v5 = (v3 + 1);
            char[] v6 = com.yunke.enterprise.service.common.YKMd5.hexDigits;
            v1_1[v3] = v6[((v4_2 >> 4) & 15)];
            v3 = (v5 + 1);
            v1_1[v5] = v6[(v4_2 & 15)];
            v2++;
        }
        return new String(v1_1);
    }

    private static String bytesToHexString(byte[] p6)
    {
        StringBuilder v0_1 = new StringBuilder();
        if ((p6 != null) && (p6.length > 0)) {
            int v2 = 0;
            while (v2 < p6.length) {
                String v3_2 = Integer.toHexString((p6[v2] & 255));
                if (v3_2.length() < 2) {
                    v0_1.append(0);
                }
                v0_1.append(v3_2);
                v2++;
            }
            return v0_1.toString();
        } else {
            return 0;
        }
    }

    public static String getMD5(java.io.File p7)
    {
        try {
            if ((p7 != null) && ((p7.isFile()) && (p7.exists()))) {
                byte[] v2 = new byte[2048];
                java.security.MessageDigest v3_1 = java.security.MessageDigest.getInstance("MD5");
                java.io.FileInputStream v4_1 = new java.io.FileInputStream(p7);
                while(true) {
                    int v5 = v4_1.read(v2, 0, 2048);
                    if (v5 == -1) {
                        break;
                    }
                    v3_1.update(v2, 0, v5);
                }
                v4_1.close();
                return com.yunke.enterprise.service.common.YKMd5.bytesToHexString(v3_1.digest());
            } else {
                return 0;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static String getUUIDStr(String p1, long p2)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(p1);
        v0_1.append(p2);
        v0_1.append("");
        return com.yunke.enterprise.service.common.YKMd5.md5Decode(v0_1.toString()).toLowerCase();
    }

    public static String md5Decode(String p5)
    {
        try {
            String v5_5 = java.security.MessageDigest.getInstance("MD5").digest(p5.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            String v0_1 = new StringBuilder((v5_5.length * 2));
            String v1_1 = v5_5.length;
            int v2 = 0;
        } catch (String v5_1) {
            String v0_3 = new StringBuilder("getBlackWhiteModeJson caught > ");
            v0_3.append(v5_1);
            com.elvishew.xlog.XLog$Log.e("Md5", v0_3.toString(), v5_1);
            return "";
        }
        while (v2 < v1_1) {
            String v3_1 = (v5_5[v2] & 255);
            if (v3_1 < 16) {
                v0_1.append("0");
            }
            v0_1.append(Integer.toHexString(v3_1));
            v2++;
        }
        return v0_1.toString();
    }
}
