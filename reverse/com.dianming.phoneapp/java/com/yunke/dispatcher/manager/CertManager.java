package com.yunke.dispatcher.manager;
public class CertManager {
    private static final String TAG = "CertManager";
    private static final java.util.HashMap checkRecordMap;
    private static final java.util.List md5s;

    static CertManager()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.dispatcher.manager.CertManager.md5s = v0_1;
        com.yunke.dispatcher.manager.CertManager.checkRecordMap = new java.util.HashMap();
        v0_1.add("85a7d6d9120ff6f845750817d2de8986");
        v0_1.add("acf572526a907f2453d30e4cf172e91c");
        v0_1.add("c9d0587c15ba2edf487517b1dcac798a");
        v0_1.add("dc18c1412d8eea9c315f14945e60a86d");
        v0_1.add("4871aebdb9c4ebc62039972ab7e67554");
        v0_1.add("b2ea96766bc1dc74540f66d9376a9ba7");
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

    public static boolean checkCert(int p2, String p3)
    {
        try {
            String v0_1 = new StringBuilder();
            v0_1.append(p3);
            v0_1.append(",");
            v0_1.append(p2);
            boolean v2_1 = String.valueOf(v0_1.toString().hashCode());
            String v0_2 = com.yunke.dispatcher.manager.CertManager.checkRecordMap;
            com.yunke.dispatcher.manager.CertManager$CheckRecord v1_1 = ((com.yunke.dispatcher.manager.CertManager$CheckRecord) v0_2.get(v2_1));
        } catch (boolean v2_2) {
            String v3_2 = new StringBuilder();
            v3_2.append("checkCert e: ");
            v3_2.append(v2_2);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v3_2.toString());
            return 0;
        }
        if (v1_1 == null) {
            v1_1 = new com.yunke.dispatcher.manager.CertManager$CheckRecord();
            v0_2.put(v2_1, v1_1);
        }
        return v1_1.isValid(p3);
    }

    public static boolean checkCert(String p8)
    {
        try {
            StringBuilder v2_0 = com.yunke.dispatcher.manager.CertManager.getSignature(p8);
            String v3_1 = v2_0.length;
            int v4 = 0;
        } catch (int v8_2) {
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("checkCert e: ");
            v2_2.append(v8_2);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v2_2.toString());
            return 0;
        }
        while (v4 < v3_1) {
            boolean v5_3 = v2_0[v4];
            if (v5_3) {
                boolean v5_1 = com.yunke.dispatcher.manager.CertManager.md5WithByte(v5_3.toByteArray());
                java.util.List v6_1 = new StringBuilder();
                v6_1.append("get :");
                v6_1.append(p8);
                v6_1.append(" sign : ");
                v6_1.append(v5_1);
                com.yunke.dispatcher.api.AssistLog.info("CertManager", v6_1.toString());
                if (com.yunke.dispatcher.manager.CertManager.md5s.contains(v5_1)) {
                    return 1;
                }
            } else {
            }
            v4++;
        }
        return 0;
    }

    public static String getSelfMd5()
    {
        try {
            String v1_5 = com.yunke.dispatcher.manager.CertManager.getSignature(com.yunke.dispatcher.api.base.AppEnv.getAppPackage());
        } catch (String v1_6) {
            String v2_0 = new StringBuilder();
            v2_0.append("getSelfMd5 e: ");
            v2_0.append(v1_6);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v2_0.toString());
            return "";
        }
        if ((v1_5 == null) || (v1_5.length <= 0)) {
            return "";
        } else {
            String v1_4 = com.yunke.dispatcher.manager.CertManager.md5WithByte(v1_5[0].toByteArray());
            String v2_3 = new StringBuilder();
            v2_3.append("self key :");
            v2_3.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v2_3.toString());
            return v1_4;
        }
    }

    private static android.content.pm.Signature[] getSignature(String p3)
    {
        try {
            boolean v0_3 = com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageManager();
        } catch (android.content.pm.Signature[] v3_6) {
            boolean v0_5 = new StringBuilder();
            v0_5.append("getSignature e: ");
            v0_5.append(v3_6);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v0_5.toString());
            android.content.pm.Signature[] v3_9 = new android.content.pm.Signature[0];
            return v3_9;
        }
        if (android.os.Build$VERSION.SDK_INT < 28) {
            android.content.pm.Signature[] v3_10 = v0_3.getPackageInfo(p3, 64);
            if (v3_10 == null) {
                v3_9 = new android.content.pm.Signature[0];
                return v3_9;
            } else {
                android.content.pm.Signature[] v3_1 = v3_10.signatures;
                if (v3_1 == null) {
                    v3_9 = new android.content.pm.Signature[0];
                    return v3_9;
                } else {
                    return v3_1;
                }
            }
        } else {
            android.content.pm.Signature[] v3_2 = v0_3.getPackageInfo(p3, 134217728);
            if ((v3_2 == null) || (androidx.core.content.pm.a.a(v3_2) == null)) {
                v3_9 = new android.content.pm.Signature[0];
                return v3_9;
            } else {
                android.content.pm.Signature[] v3_3 = androidx.core.content.pm.a.a(v3_2);
                if (!com.blankj.utilcode.util.d.a(v3_3)) {
                    return com.blankj.utilcode.util.f.a(v3_3);
                } else {
                    return com.blankj.utilcode.util.e.a(v3_3);
                }
            }
        }
    }

    public static boolean isAllowAccess()
    {
        String v2_1 = android.os.Binder.getCallingUid();
        if ((v2_1 <= null) || (v2_1 != android.os.Process.myUid())) {
            StringBuilder v4_2 = com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageManager().getPackagesForUid(v2_1);
            if (v4_2 != null) {
                int v6 = 0;
                while (v6 < v4_2.length) {
                    String v8 = v4_2[v6];
                    if (!com.yunke.dispatcher.manager.CertManager.checkCert(v2_1, v8)) {
                        v6++;
                    } else {
                        StringBuilder v4_5 = new StringBuilder();
                        v4_5.append("isAllowAccess pkg: ");
                        v4_5.append(v8);
                        v4_5.append(" uid: ");
                        v4_5.append(v2_1);
                        v4_5.append(" valid: ");
                        v4_5.append(1);
                        com.yunke.dispatcher.api.AssistLog.info("CertManager", v4_5.toString());
                        return 1;
                    }
                }
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("isAllowAccess uid: ");
                v3_1.append(v2_1);
                v3_1.append(" valid: ");
                v3_1.append(0);
                com.yunke.dispatcher.api.AssistLog.info("CertManager", v3_1.toString());
                return 0;
            } else {
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("isAllowAccess pkgArray is null, uid: ");
                v3_4.append(v2_1);
                com.yunke.dispatcher.api.AssistLog.info("CertManager", v3_4.toString());
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static byte[] md5(byte[] p2)
    {
        try {
            String v0_2 = java.security.MessageDigest.getInstance("MD5");
        } catch (int v2_4) {
            String v0_4 = new StringBuilder();
            v0_4.append("md5 e: ");
            v0_4.append(v2_4);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v0_4.toString());
            return 0;
        }
        if (v0_2 == null) {
            return 0;
        } else {
            v0_2.update(p2);
            return v0_2.digest();
        }
    }

    public static String md5WithByte(byte[] p0)
    {
        return com.yunke.dispatcher.manager.CertManager.bytesToHexString(com.yunke.dispatcher.manager.CertManager.md5(p0));
    }
}
