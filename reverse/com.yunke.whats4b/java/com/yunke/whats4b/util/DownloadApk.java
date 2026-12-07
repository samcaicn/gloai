package com.yunke.whats4b.util;
public class DownloadApk {
    private static com.yunke.whats4b.util.ApkInstallReceiver apkInstallReceiver;

    public DownloadApk()
    {
        return;
    }

    private static boolean compare(android.content.pm.PackageInfo p2, android.content.Context p3, String p4)
    {
        if (p2 != 0) {
            try {
                if ((p4.equals(p2.packageName)) && (p2.versionCode > p3.getPackageManager().getPackageInfo(p4, 0).versionCode)) {
                    return 1;
                }
            } catch (int v2_2) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("DownloadApk compare caught >").append(v2_2.toString()).toString(), v2_2);
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static void downloadApk(android.content.Context p7, String p8, String p9, String p10, String p11)
    {
        System.out.println("test update app info71:");
        long v0_2 = com.yunke.whats4b.other.SystemParams.getInstance().getLong("extra_download_id", -1);
        if (v0_2 == -1) {
            com.yunke.whats4b.util.DownloadApk.start(p7, p8, p9, p10);
        } else {
            long[] v2_0 = com.yunke.whats4b.util.DownLoadUtils.getInstance(p7);
            android.net.Uri v3_0 = v2_0.getDownloadStatus(v0_2);
            System.out.println(new StringBuilder().append("test update app info72:").append(v3_0).toString());
            if (8 != v3_0) {
                android.app.DownloadManager v11_1 = v2_0.getDownloadManager();
                long[] v2_1 = new long[1];
                v2_1[0] = v0_2;
                v11_1.remove(v2_1);
                com.yunke.whats4b.util.DownloadApk.start(p7, p8, p9, p10);
            } else {
                android.net.Uri v3_1 = v2_0.getDownloadUri(v0_2);
                if (v3_1 != null) {
                    if (!com.yunke.whats4b.util.DownloadApk.compare(com.yunke.whats4b.util.DownloadApk.getApkInfo(p7, v3_1.getPath()), p7, p11)) {
                        android.app.DownloadManager v11_3 = v2_0.getDownloadManager();
                        long[] v2_2 = new long[1];
                        v2_2[0] = v0_2;
                        v11_3.remove(v2_2);
                    } else {
                        com.yunke.util.YunkeLog.e("-----------", new StringBuilder().append("-----app------").append(v3_1.getPath().toString()).toString());
                        com.yunke.whats4b.util.DownloadApk.startInstall(p7, v3_1);
                        return;
                    }
                }
                com.yunke.whats4b.util.DownloadApk.start(p7, p8, p9, p10);
            }
        }
        return;
    }

    private static android.content.pm.PackageInfo getApkInfo(android.content.Context p1, String p2)
    {
        int v1_2 = p1.getPackageManager().getPackageArchiveInfo(p2, 1);
        if (v1_2 == 0) {
            return 0;
        } else {
            return v1_2;
        }
    }

    private static boolean hasSDKCard()
    {
        return android.os.Environment.getExternalStorageState().equals("mounted");
    }

    public static void registerBroadcast(android.content.Context p3)
    {
        com.yunke.whats4b.util.ApkInstallReceiver v0_1 = new com.yunke.whats4b.util.ApkInstallReceiver();
        com.yunke.whats4b.util.DownloadApk.apkInstallReceiver = v0_1;
        p3.registerReceiver(v0_1, new android.content.IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        return;
    }

    public static void removeFile(android.content.Context p3, String p4)
    {
        android.content.pm.PackageInfo v0_2 = com.yunke.whats4b.other.SystemParams.getInstance().getString("downloadApk", 0);
        if (v0_2 != null) {
            java.io.File v1_2 = new java.io.File(v0_2);
            if ((v1_2.exists()) && (!com.yunke.whats4b.util.DownloadApk.compare(com.yunke.whats4b.util.DownloadApk.getApkInfo(p3, v0_2), p3, p4))) {
                v1_2.delete();
                com.yunke.util.YunkeLog.e("----", "已删除");
            }
        }
        return;
    }

    public static void setApkInstallReceiver(android.content.Context p1)
    {
        com.yunke.whats4b.util.ApkInstallReceiver v0 = com.yunke.whats4b.util.DownloadApk.apkInstallReceiver;
        if (v0 != null) {
            p1.unregisterReceiver(v0);
        }
        return;
    }

    private static void start(android.content.Context p3, String p4, String p5, String p6)
    {
        System.out.println(new StringBuilder().append("test update app info73:").append(com.yunke.whats4b.util.DownloadApk.hasSDKCard()).toString());
        if (!com.yunke.whats4b.util.DownloadApk.hasSDKCard()) {
            android.widget.Toast.makeText(p3, "手机未安装SD卡，下载失败", 1).show();
        } else {
            com.yunke.whats4b.other.SystemParams.getInstance().setLong("extra_download_id", com.yunke.whats4b.util.DownLoadUtils.getInstance(p3).download(p4, p5, "下载完成后点击打开", p6));
        }
        return;
    }

    private static void startInstall(android.content.Context p2, android.net.Uri p3)
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.VIEW");
        v0_1.setDataAndType(p3, "application/vnd.android.package-archive");
        v0_1.addFlags(268435456);
        p2.startActivity(v0_1);
        return;
    }
}
