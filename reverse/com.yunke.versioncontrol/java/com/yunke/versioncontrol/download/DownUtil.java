package com.yunke.versioncontrol.download;
public class DownUtil {

    public DownUtil()
    {
        return;
    }

    public static declared_synchronized void increaseFailCount(com.yunke.versioncontrol.model.DownloadInfo p6)
    {
        if (p6 != null) {
            if (!android.text.TextUtils.isEmpty(p6.pkg)) {
                String v2_0;
                android.net.Uri v1_2 = com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP;
                String v2_7 = com.yunke.versioncontrol.database.DBUtil.queryThirdApp(v1_2, p6.pkg);
                if (v2_7 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v2_7.failDownCount;
                }
                String v2_1 = (v2_0 + 1);
                android.content.ContentValues v3_1 = new android.content.ContentValues();
                v3_1.put("pkg", p6.pkg);
                v3_1.put("failDownCount", Integer.valueOf(v2_1));
                v3_1.put("versionCode", Long.valueOf(p6.versionCode));
                v3_1.put("downUrl", p6.url);
                v3_1.put("apkType", Integer.valueOf(p6.apkType));
                com.yunke.versioncontrol.database.DBUtil.insertOrReplaceValue(v3_1, v1_2, p6.pkg);
                return;
            } else {
            }
        }
        return;
    }

    public static declared_synchronized void markFailCountExhausted(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        if (p5 != null) {
            if (!android.text.TextUtils.isEmpty(p5.pkg)) {
                android.content.ContentValues v1_3 = new android.content.ContentValues();
                v1_3.put("pkg", p5.pkg);
                v1_3.put("failDownCount", Integer.valueOf(5));
                v1_3.put("versionCode", Long.valueOf(p5.versionCode));
                v1_3.put("downUrl", p5.url);
                v1_3.put("apkType", Integer.valueOf(p5.apkType));
                com.yunke.versioncontrol.database.DBUtil.insertOrReplaceValue(v1_3, com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP, p5.pkg);
                return;
            } else {
            }
        }
        return;
    }
}
