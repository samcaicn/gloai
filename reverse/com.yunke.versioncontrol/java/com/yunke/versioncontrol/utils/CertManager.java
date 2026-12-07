package com.yunke.versioncontrol.utils;
public class CertManager {
    private static final String TAG = "CertManager";

    public CertManager()
    {
        return;
    }

    public static String bytesToHexString(byte[] p6)
    {
        if (p6 != null) {
            StringBuilder v0_1 = new StringBuilder((p6.length * 2));
            int v1_2 = p6.length;
            int v2 = 0;
            while (v2 < v1_2) {
                char v3_0 = p6[v2];
                v0_1.append("0123456789abcdef".charAt(((v3_0 >> 4) & 15)));
                v0_1.append("0123456789abcdef".charAt((v3_0 & 15)));
                v2++;
            }
            return v0_1.toString();
        } else {
            return 0;
        }
    }

    public static String getSelfMD5()
    {
        try {
            String v1_1 = com.yunke.versioncontrol.utils.CertManager.md5WithByte(com.yunke.versioncontrol.utils.CertManager.getSignature(com.yunke.versioncontrol.utils.UIUtils.getContext().getPackageName())[0].toByteArray());
            StringBuilder v3_1 = new StringBuilder("self key :");
            v3_1.append(v1_1);
            com.elvishew.xlog.XLog$Log.d("CertManager", v3_1.toString());
            return v1_1;
        } catch (int v0_2) {
            v0_2.printStackTrace();
            return 0;
        }
    }

    private static android.content.pm.Signature[] getSignature(String p2)
    {
        try {
            android.content.pm.Signature[] v2_5 = com.yunke.versioncontrol.utils.UIUtils.getContext().getPackageManager().getPackageInfo(p2, 64);
        } catch (android.content.pm.Signature[] v2_6) {
            com.elvishew.xlog.XLog$Log.e("CertManager", v2_6.toString());
            android.content.pm.Signature[] v2_4 = new android.content.pm.Signature[0];
            return v2_4;
        }
        if (v2_5 == null) {
            v2_4 = new android.content.pm.Signature[0];
            return v2_4;
        } else {
            android.content.pm.Signature[] v2_2 = v2_5.signatures;
            if (v2_2 == null) {
                v2_4 = new android.content.pm.Signature[0];
                return v2_4;
            } else {
                return v2_2;
            }
        }
    }

    public static byte[] md5(byte[] p1)
    {
        try {
            java.security.MessageDigest v0_1 = java.security.MessageDigest.getInstance("MD5");
        } catch (int v1_2) {
            v1_2.printStackTrace();
            return 0;
        }
        if (v0_1 == null) {
            return 0;
        } else {
            v0_1.update(p1);
            return v0_1.digest();
        }
    }

    public static String md5WithByte(byte[] p0)
    {
        return com.yunke.versioncontrol.utils.CertManager.bytesToHexString(com.yunke.versioncontrol.utils.CertManager.md5(p0));
    }
}
