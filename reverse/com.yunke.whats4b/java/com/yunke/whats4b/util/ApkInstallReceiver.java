package com.yunke.whats4b.util;
public class ApkInstallReceiver extends android.content.BroadcastReceiver {

    public ApkInstallReceiver()
    {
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

    private void installApk(android.content.Context p5, long p6)
    {
        if (p6 == com.yunke.whats4b.other.SystemParams.getInstance().getLong("extra_download_id", -1)) {
            String v0_4;
            String v0_3 = ((android.app.DownloadManager) p5.getSystemService("download")).getUriForDownloadedFile(p6);
            com.yunke.whats4b.other.SystemParams v1_0 = com.yunke.whats4b.other.SystemParams.getInstance();
            if (v0_3 != null) {
                v0_4 = v0_3.getPath();
            } else {
                v0_4 = 0;
            }
            v1_0.setString("downloadApk", v0_4);
            int v6_1 = com.yunke.whats4b.util.DownLoadUtils.getInstance(p5).getDownloadPath(p6);
            if (v6_1 == 0) {
                android.widget.Toast.makeText(p5, "下载失败", 0).show();
            } else {
                com.yunke.whats4b.util.ApkInstallReceiver.getApkInfo(p5, v6_1);
                String v7_2 = new android.content.Intent("com.yunke.silenceinstall");
                v7_2.putExtra("filePath", v6_1);
                v7_2.setPackage("com.android.mydb");
                p5.sendBroadcast(v7_2);
            }
        }
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if (p5.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
            long v0_3 = p5.getLongExtra("extra_download_id", -1);
            com.yunke.util.YunkeLog.e("--------", "---app-----ApkInstallReceiver-");
            this.installApk(p4, v0_3);
        }
        return;
    }
}
