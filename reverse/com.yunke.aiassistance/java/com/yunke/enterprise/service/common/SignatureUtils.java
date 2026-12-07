package com.yunke.enterprise.service.common;
public class SignatureUtils {

    public SignatureUtils()
    {
        return;
    }

    private static String formatHash(byte[] p7, boolean p8, boolean p9)
    {
        String v0_1 = new StringBuilder();
        int v1 = p7.length;
        int v3 = 0;
        while (v3 < v1) {
            String v5_2 = Integer.toHexString((p7[v3] & 255));
            if (v5_2.length() == 1) {
                v0_1.append(48);
            }
            v0_1.append(v5_2);
            v3++;
        }
        String v7_2 = v0_1.toString();
        if (p8 != 0) {
            v7_2 = v7_2.replaceAll("(.{2})", "$1:").trim();
            if (v7_2.endsWith(":")) {
                v7_2 = v7_2.substring(0, (v7_2.length() - 1));
            }
        }
        if (p9) {
            v7_2 = v7_2.toUpperCase();
        }
        return v7_2;
    }

    public static java.util.List getAllSHA256(android.content.Context p5, String p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        try {
            Exception v5_3 = com.yunke.enterprise.service.common.SignatureUtils.getSignatures(p5, p6);
        } catch (Exception v5_2) {
            v5_2.printStackTrace();
            return v0_1;
        } catch (Exception v5_1) {
            v5_1.printStackTrace();
            return v0_1;
        }
        if (v5_3 == null) {
            return v0_1;
        } else {
            if (v5_3.length != 0) {
                int v6_2 = v5_3.length;
                int v2 = 0;
                while (v2 < v6_2) {
                    v0_1.add(com.yunke.enterprise.service.common.SignatureUtils.formatHash(java.security.MessageDigest.getInstance("SHA-256").digest(v5_3[v2].toByteArray()), 0, 0));
                    v2++;
                }
                return v0_1;
            } else {
                return v0_1;
            }
        }
    }

    public static String getSHA256(android.content.Context p2)
    {
        return com.yunke.enterprise.service.common.SignatureUtils.getSHA256(p2, 0, 0, 0);
    }

    public static String getSHA256(android.content.Context p1, String p2)
    {
        return com.yunke.enterprise.service.common.SignatureUtils.getSHA256(p1, p2, 0, 0);
    }

    public static String getSHA256(android.content.Context p1, String p2, boolean p3, boolean p4)
    {
        if ((p2 == null) || (p2.isEmpty())) {
            p2 = p1.getPackageName();
        }
        try {
            String v1_7 = com.yunke.enterprise.service.common.SignatureUtils.getSignatures(p1, p2);
        } catch (String v1_6) {
            v1_6.printStackTrace();
            return 0;
        } catch (String v1_5) {
            v1_5.printStackTrace();
            return 0;
        }
        if (v1_7 != null) {
            if (v1_7.length != 0) {
                return com.yunke.enterprise.service.common.SignatureUtils.formatHash(java.security.MessageDigest.getInstance("SHA-256").digest(v1_7[0].toByteArray()), p3, p4);
            } else {
            }
        }
        return 0;
    }

    public static String getSignatureHash(android.content.Context p1, String p2, String p3)
    {
        if ((p2 == 0) || (p2.isEmpty())) {
            p2 = p1.getPackageName();
        }
        try {
            String v1_6 = com.yunke.enterprise.service.common.SignatureUtils.getSignatures(p1, p2);
        } catch (String v1_5) {
            v1_5.printStackTrace();
            return 0;
        }
        if (v1_6 != null) {
            if (v1_6.length != 0) {
                return com.yunke.enterprise.service.common.SignatureUtils.formatHash(java.security.MessageDigest.getInstance(p3).digest(v1_6[0].toByteArray()), 0, 0);
            } else {
            }
        }
        return 0;
    }

    private static android.content.pm.Signature[] getSignatures(android.content.Context p3, String p4)
    {
        try {
            android.content.pm.Signature[] v3_4 = p3.getPackageManager();
        } catch (android.content.pm.Signature[] v3_7) {
            v3_7.printStackTrace();
            return 0;
        } catch (android.content.pm.Signature[] v3_6) {
            v3_6.printStackTrace();
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT < 28) {
            return v3_4.getPackageInfo(p4, 64).signatures;
        } else {
            android.content.pm.Signature[] v3_2 = v3_4.getPackageInfo(p4, 134217728).signingInfo;
            if (!v3_2.hasMultipleSigners()) {
                return v3_2.getSigningCertificateHistory();
            } else {
                return v3_2.getApkContentsSigners();
            }
        }
    }

    public static boolean isSignatureMatch(android.content.Context p1, String p2)
    {
        return com.yunke.enterprise.service.common.SignatureUtils.isSignatureMatch(p1, p2, 0);
    }

    public static boolean isSignatureMatch(android.content.Context p1, String p2, String p3)
    {
        if ((p3 == null) || (p3.isEmpty())) {
            p3 = p1.getPackageName();
        }
        boolean v1_2 = com.yunke.enterprise.service.common.SignatureUtils.getSHA256(p1, p3, 0, 0);
        if (v1_2) {
            return v1_2.equalsIgnoreCase(p2);
        } else {
            return 0;
        }
    }
}
