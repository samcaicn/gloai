package com.yunke.versioncontrol.utils;
public class SignUtil {
    private static final String TAG = "SignUtil";

    public SignUtil()
    {
        return;
    }

    public static int getApkSignature(android.content.Context p3, String p4)
    {
        String v3_1 = p3.getPackageManager();
        int v0 = 0;
        if (android.os.Build$VERSION.SDK_INT < 35) {
            v0 = v3_1.getPackageInfo(p4, 64).signatures[0].hashCode();
        } else {
            String v3_3 = v3_1.getPackageInfo(p4, 134217728);
            if (com.bumptech.glide.load.resource.a.d(v3_3) != null) {
                String v3_5 = com.bumptech.glide.load.resource.a.s(com.bumptech.glide.load.resource.a.d(v3_3));
                if ((v3_5 != null) && (v3_5.length > 0)) {
                    v0 = v3_5[0].hashCode();
                }
            }
        }
        int v4_5 = new StringBuilder("APK 文件签名：==");
        v4_5.append(v0);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.SignUtil.TAG, v4_5.toString());
        return v0;
    }

    public static int getSignature(android.content.Context p3, String p4)
    {
        String v3_1 = p3.getPackageManager();
        int v0 = 0;
        if (android.os.Build$VERSION.SDK_INT < 35) {
            v0 = v3_1.getPackageInfo(p4, 64).signatures[0].hashCode();
        } else {
            String v3_3 = v3_1.getPackageInfo(p4, 134217728);
            if (com.bumptech.glide.load.resource.a.d(v3_3) != null) {
                String v3_5 = com.bumptech.glide.load.resource.a.s(com.bumptech.glide.load.resource.a.d(v3_3));
                if ((v3_5 != null) && (v3_5.length > 0)) {
                    v0 = v3_5[0].hashCode();
                }
            }
        }
        int v4_5 = new StringBuilder("签名：==");
        v4_5.append(v0);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.SignUtil.TAG, v4_5.toString());
        return v0;
    }

    public static boolean isApkSignEqual(android.content.Context p1, String p2, String p3)
    {
        try {
            C1.a.a(new java.io.File(p3));
            throw 0;
        } catch (int v1_5) {
            StringBuilder v3_2 = new StringBuilder("isApkSignEqual error");
            v3_2.append(v1_5);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.SignUtil.TAG, v3_2.toString());
            return 0;
        }
    }

    public static boolean isApkSignEqualImproved(android.content.Context p5, String p6, String p7)
    {
        try {
            String v1_0 = com.yunke.versioncontrol.utils.SignUtil.getApkSignature(p5, p7);
            StringBuilder v2_2 = com.yunke.versioncontrol.utils.SignUtil.getSignature(p5, p6);
            StringBuilder v4_1 = new StringBuilder("Improved - apkSignature: ");
            v4_1.append(v1_0);
            v4_1.append(" installedAppSignature: ");
            v4_1.append(v2_2);
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.SignUtil.TAG, v4_1.toString());
        } catch (Throwable v0_2) {
            B2.a.C(v0_2, new StringBuilder("isApkSignEqualImproved error: "), com.yunke.versioncontrol.utils.SignUtil.TAG);
            return com.yunke.versioncontrol.utils.SignUtil.isApkSignEqual(p5, p6, p7);
        }
        if ((v1_0 != v2_2) || (v1_0 == null)) {
            return com.yunke.versioncontrol.utils.SignUtil.isApkSignEqual(p5, p6, p7);
        } else {
            p5 = 1;
            return 1;
        }
    }
}
