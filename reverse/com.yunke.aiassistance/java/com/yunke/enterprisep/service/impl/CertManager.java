package com.yunke.enterprisep.service.impl;
public class CertManager {
    private static final String TAG = "CertManager";
    private static final java.util.HashMap checkRecordMap;
    private static final java.util.List md5s;

    static CertManager()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.enterprisep.service.impl.CertManager.md5s = v0_1;
        com.yunke.enterprisep.service.impl.CertManager.checkRecordMap = new java.util.HashMap();
        v0_1.add(com.yunke.enterprisep.service.impl.CertManager.getSelfMd5());
        v0_1.add("85a7d6d9120ff6f845750817d2de8986");
        v0_1.add("acf572526a907f2453d30e4cf172e91c");
        v0_1.add("c9d0587c15ba2edf487517b1dcac798a");
        v0_1.add("dc18c1412d8eea9c315f14945e60a86d");
        return;
    }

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

    public static boolean checkCert(int p4, String p5)
    {
        try {
            boolean v4_4 = String.valueOf(new StringBuilder().append(p5).append(",").append(p4).toString().hashCode());
            com.yunke.enterprisep.service.CustomLog.d("CertManager", new StringBuilder("get hashValue :").append(v4_4).toString());
            java.util.HashMap v1_3 = com.yunke.enterprisep.service.impl.CertManager.checkRecordMap;
            com.yunke.enterprisep.service.impl.CertManager$CheckRecord v2_4 = ((com.yunke.enterprisep.service.impl.CertManager$CheckRecord) v1_3.get(v4_4));
        } catch (boolean v4_5) {
            com.yunke.enterprisep.service.CustomLog.e("CertManager", "checkCert ", v4_5);
            return 0;
        }
        if (v2_4 == null) {
            v2_4 = new com.yunke.enterprisep.service.impl.CertManager$CheckRecord();
            v1_3.put(v4_4, v2_4);
        }
        return v2_4.isValid(p5);
    }

    public static boolean checkCert(String p8)
    {
        try {
            android.content.pm.Signature[] v1 = com.yunke.enterprisep.service.impl.CertManager.getSignature(p8);
            int v2 = v1.length;
            int v3 = 0;
        } catch (int v8_2) {
            v8_2.printStackTrace();
            return 0;
        }
        while (v3 < v2) {
            boolean v4_2 = v1[v3];
            if (v4_2) {
                boolean v4_0 = com.yunke.enterprisep.service.impl.CertManager.md5WithByte(v4_2.toByteArray());
                com.yunke.enterprisep.service.CustomLog.d("CertManager", new StringBuilder().append("get :").append(p8).append(" sign : ").append(v4_0).toString());
                if (com.yunke.enterprisep.service.impl.CertManager.md5s.contains(v4_0)) {
                    return 1;
                }
            } else {
            }
            v3++;
        }
        return 0;
    }

    private static String getApkPath(android.content.Context p1)
    {
        try {
            String v1_1 = p1.getApplicationInfo();
        } catch (Throwable) {
            return 0;
        }
        if (v1_1 != null) {
            return v1_1.sourceDir;
        } else {
            return 0;
        }
    }

    public static String getSelfMD5()
    {
        try {
            String v1_0 = com.yunke.enterprisep.service.impl.CertManager.md5WithByte(com.yunke.enterprisep.service.impl.CertManager.getSignature(com.yunke.enterprisep.service.impl.PluginEnv.getPackageName())[0].toByteArray());
            com.yunke.enterprisep.service.CustomLog.d("CertManager", new StringBuilder("self key :").append(v1_0).toString());
            return v1_0;
        } catch (int v0_3) {
            v0_3.printStackTrace();
            return 0;
        }
    }

    public static String getSelfMd5()
    {
        try {
            String v2_0 = com.yunke.enterprisep.service.impl.CertManager.md5WithByte(com.yunke.enterprisep.service.impl.CertManager.getSignature(com.yunke.enterprisep.service.impl.PluginEnv.getPackageName())[0].toByteArray());
            com.yunke.enterprisep.service.CustomLog.d("CertManager", new StringBuilder("self key :").append(v2_0).toString());
            return v2_0;
        } catch (String v1_3) {
            com.yunke.enterprisep.service.CustomLog.e("CertManager", v1_3.toString());
            return 0;
        }
    }

    private static android.content.pm.Signature[] getSignature(String p2)
    {
        try {
            android.content.pm.Signature[] v2_6 = com.yunke.enterprisep.service.impl.PluginEnv.getContext().getPackageManager().getPackageInfo(p2, 64);
        } catch (android.content.pm.Signature[] v2_1) {
            com.yunke.enterprisep.service.CustomLog.e("CertManager", v2_1.toString());
            android.content.pm.Signature[] v2_4 = new android.content.pm.Signature[0];
            return v2_4;
        }
        if ((v2_6 == null) || (v2_6.signatures == null)) {
            v2_4 = new android.content.pm.Signature[0];
            return v2_4;
        } else {
            return v2_6.signatures;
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
        return com.yunke.enterprisep.service.impl.CertManager.bytesToHexString(com.yunke.enterprisep.service.impl.CertManager.md5(p0));
    }
}
