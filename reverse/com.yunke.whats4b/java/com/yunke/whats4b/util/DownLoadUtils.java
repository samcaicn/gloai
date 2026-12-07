package com.yunke.whats4b.util;
public class DownLoadUtils {
    private static volatile com.yunke.whats4b.util.DownLoadUtils instance;
    private android.content.Context mContext;
    private android.app.DownloadManager mDownloadManager;

    private DownLoadUtils(android.content.Context p2)
    {
        this.mContext = p2.getApplicationContext();
        this.mDownloadManager = ((android.app.DownloadManager) p2.getSystemService("download"));
        return;
    }

    public static com.yunke.whats4b.util.DownLoadUtils getInstance(android.content.Context p2)
    {
        if (com.yunke.whats4b.util.DownLoadUtils.instance == null) {
            try {
                if (com.yunke.whats4b.util.DownLoadUtils.instance != null) {
                } else {
                    com.yunke.whats4b.util.DownLoadUtils.instance = new com.yunke.whats4b.util.DownLoadUtils(p2);
                    return com.yunke.whats4b.util.DownLoadUtils.instance;
                }
            } catch (com.yunke.whats4b.util.DownLoadUtils v2_2) {
                throw v2_2;
            }
        }
        return com.yunke.whats4b.util.DownLoadUtils.instance;
    }

    public boolean canDownload()
    {
        int v0 = 0;
        try {
            Exception v1_2 = this.mContext.getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        } catch (Exception v1_3) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("canDownload caught > ").append(v1_3.toString()).toString(), v1_3);
            return 0;
        }
        if ((v1_2 != 2) && ((v1_2 != 3) && (v1_2 != 4))) {
            v0 = 1;
        }
        return v0;
    }

    public long download(String p4, String p5, String p6, String p7)
    {
        android.app.DownloadManager$Request v0_1 = new android.app.DownloadManager$Request(android.net.Uri.parse(p4));
        v0_1.setAllowedNetworkTypes(3);
        v0_1.setNotificationVisibility(0);
        v0_1.setAllowedOverRoaming(0);
        v0_1.setVisibleInDownloadsUi(1);
        v0_1.setDestinationInExternalFilesDir(this.mContext, android.os.Environment.DIRECTORY_DOWNLOADS, new StringBuilder().append(p7).append(".apk").toString());
        v0_1.setTitle(p5);
        v0_1.setDescription(p6);
        return this.mDownloadManager.enqueue(v0_1);
    }

    public android.app.DownloadManager getDownloadManager()
    {
        return this.mDownloadManager;
    }

    public String getDownloadPath(long p4)
    {
        String v0_1 = new android.app.DownloadManager$Query();
        String v1_2 = new long[1];
        v1_2[0] = p4;
        int v4_1 = this.mDownloadManager.query(v0_1.setFilterById(v1_2));
        if (v4_1 != 0) {
            try {
                if (!v4_1.moveToFirst()) {
                    v4_1.close();
                } else {
                    String v5_5 = v4_1.getString(v4_1.getColumnIndex("local_uri")).replace("file://", "");
                    v4_1.close();
                    return v5_5;
                }
            } catch (String v5_1) {
                v4_1.close();
                throw v5_1;
            }
        }
        return 0;
    }

    public int getDownloadStatus(long p4)
    {
        android.app.DownloadManager$Query v0_1 = new android.app.DownloadManager$Query();
        long[] v1_1 = new long[1];
        v1_1[0] = p4;
        int v4_1 = this.mDownloadManager.query(v0_1.setFilterById(v1_1));
        if (v4_1 != 0) {
            try {
                if (!v4_1.moveToFirst()) {
                    v4_1.close();
                } else {
                    int v5_4 = v4_1.getInt(v4_1.getColumnIndexOrThrow("status"));
                    v4_1.close();
                    return v5_4;
                }
            } catch (int v5_1) {
                v4_1.close();
                throw v5_1;
            }
        }
        return -1;
    }

    public android.net.Uri getDownloadUri(long p2)
    {
        return this.mDownloadManager.getUriForDownloadedFile(p2);
    }

    public void skipToDownloadManager()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        v0_1.setData(android.net.Uri.parse(new StringBuilder().append("package:").append("com.android.providers.downloads").toString()));
        this.mContext.startActivity(v0_1);
        return;
    }
}
