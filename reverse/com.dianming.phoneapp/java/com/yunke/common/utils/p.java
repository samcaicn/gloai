package com.yunke.common.utils;
public class p {

    public p()
    {
        return;
    }

    public static boolean a(android.content.Context p2, android.app.Activity p3, int p4)
    {
        if (p2.getPackageManager().canRequestPackageInstalls()) {
            return 1;
        } else {
            if (p3 != null) {
                android.net.Uri v0_0 = new StringBuilder();
                v0_0.append("package:");
                v0_0.append(p3.getPackageName());
                p3.startActivityForResult(new android.content.Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", android.net.Uri.parse(v0_0.toString())), p4);
            }
            return 0;
        }
    }

    private static boolean b(android.content.pm.PackageInfo p3, android.content.Context p4)
    {
        if (p3 != 0) {
            String v1 = p4.getPackageName();
            try {
                if ((!v1.equals(p3.packageName)) || (p3.versionCode <= p4.getPackageManager().getPackageInfo(v1, 0).versionCode)) {
                    return 0;
                } else {
                    return 1;
                }
            } catch (android.content.pm.PackageManager$NameNotFoundException) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static android.content.pm.PackageInfo c(android.content.Context p1, String p2)
    {
        int v1_2 = p1.getPackageManager().getPackageArchiveInfo(p2, 1);
        if (v1_2 == 0) {
            return 0;
        } else {
            return v1_2;
        }
    }

    private static boolean d()
    {
        return android.os.Environment.getExternalStorageState().equals("mounted");
    }

    public static void e(android.content.Context p3, java.io.File p4)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.VIEW");
        int v1_6 = new StringBuilder();
        v1_6.append(com.blankj.utilcode.util.h.n());
        v1_6.append(".fileProvider");
        int v4_1 = androidx.core.content.FileProvider.getUriForFile(p3, v1_6.toString(), p4);
        v0_1.addFlags(268435456);
        v0_1.setDataAndType(v4_1, "application/vnd.android.package-archive");
        v0_1.addFlags(1);
        if (p3.getPackageManager().canRequestPackageInstalls()) {
            if (p3.getPackageManager().queryIntentActivities(v0_1, 0).size() > 0) {
                p3.startActivity(v0_1);
            }
            return;
        } else {
            com.yunke.common.utils.p.f(p3);
            return;
        }
    }

    private static void f(android.content.Context p3)
    {
        int v1_3 = new StringBuilder();
        v1_3.append("package:");
        v1_3.append(p3.getPackageName());
        android.content.Intent v0_1 = new android.content.Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", android.net.Uri.parse(v1_3.toString()));
        v0_1.addFlags(268435456);
        p3.startActivity(v0_1);
        return;
    }
}
