package com.yunke.versioncontrol.database;
public class DBOpenHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final String AUTHORITY = "com.yunke.versioncontrol.DownloadInfoContentProvider";
    public static final String TABLE_NAME_DOWNLOADINFO = "downloadinfo";
    public static final String TABLE_NAME_DOWN_LIMIT_APP = "downlimitapp";
    public static final String TABLE_NAME_UNREINSTALL = "unreinstall";
    private static final String URI_AUTHORITY = "content://com.yunke.versioncontrol.DownloadInfoContentProvider/";
    public static final android.net.Uri URI_TABLE_NAME_DOWNLOADINFO;
    public static final android.net.Uri URI_TABLE_NAME_DOWN_LIMIT_APP;
    public static final android.net.Uri URI_TABLE_NAME_UNREINSTALL;

    static DBOpenHelper()
    {
        com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWNLOADINFO = android.net.Uri.parse("content://com.yunke.versioncontrol.DownloadInfoContentProvider/downloadinfo");
        com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_DOWN_LIMIT_APP = android.net.Uri.parse("content://com.yunke.versioncontrol.DownloadInfoContentProvider/downlimitapp");
        com.yunke.versioncontrol.database.DBOpenHelper.URI_TABLE_NAME_UNREINSTALL = android.net.Uri.parse("content://com.yunke.versioncontrol.DownloadInfoContentProvider/unreinstall");
        return;
    }

    public DBOpenHelper(android.content.Context p3, String p4)
    {
        super(p3, B2.a.m(p4, "/Yunke.db"), 0, 16);
        return;
    }

    public void onCreate(android.database.sqlite.SQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE downloadinfo ( pkg TEXT default \'\'  PRIMARY KEY ,  version TEXT, versionCode LONG,  url TEXT, desc TEXT,  \'update\' INTEGER,force INTEGER,empower INTEGER,  title TEXT,platform INTEGER, md5 TEXT, startupClass TEXT,otherStart TEXT,accessbility TEXT,  grayscale INTEGER,currentState INTEGER,  downloadPosition LONG, currentPostion LONG, progress FLOAT,size LONG, totalSize LONG,  path TEXT,  name TEXT,  isDownloadContinue INTEGER)");
        p2.execSQL("CREATE TABLE downlimitapp ( pkg TEXT default \'\' PRIMARY KEY ,versionCode LONG,downUrl TEXT,failDownCount INTEGER,apkType INTEGER DEFAULT 0)");
        p2.execSQL("CREATE TABLE unreinstall ( pkg TEXT default \'\' PRIMARY KEY ,versioncode INTEGER,deleteTimes INTEGER)");
        return;
    }

    public void onUpgrade(android.database.sqlite.SQLiteDatabase p1, int p2, int p3)
    {
        try {
            if (p2 != 15) {
                p1.execSQL("DROP TABLE IF EXISTS downloadinfo");
                p1.execSQL("DROP TABLE IF EXISTS downlimitapp");
                p1.execSQL("DROP TABLE IF EXISTS unreinstall");
                this.onCreate(p1);
                return;
            } else {
                p1.execSQL("ALTER TABLE downlimitapp ADD COLUMN apkType INTEGER DEFAULT 0");
                return;
            }
        } catch (Exception) {
            p1.execSQL("DROP TABLE IF EXISTS downloadinfo");
            p1.execSQL("DROP TABLE IF EXISTS downlimitapp");
            p1.execSQL("DROP TABLE IF EXISTS unreinstall");
            this.onCreate(p1);
            return;
        }
    }
}
