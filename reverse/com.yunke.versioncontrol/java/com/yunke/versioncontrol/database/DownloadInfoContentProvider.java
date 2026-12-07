package com.yunke.versioncontrol.database;
public class DownloadInfoContentProvider extends android.content.ContentProvider {
    public static final String AUTHORITY = "com.yunke.versioncontrol.DownloadInfoContentProvider";
    public static final int TABLE_CODE_downloadinfo = 1;
    public static final int TABLE_CODE_thirdapp = 2;
    public static final int TABLE_CODE_unreinstall = 3;
    private static final String TAG = "DownloadInfoContentProvider";
    public static final String URI_AUTHORITY = "content://com.yunke.versioncontrol.DownloadInfoContentProvider/";
    public static com.yunke.versioncontrol.database.DBOpenHelper mDBOpenHelper;
    public static android.database.sqlite.SQLiteDatabase sqLiteDatabase;
    private static final android.content.UriMatcher uriMatcher;
    private android.content.Context context;

    static DownloadInfoContentProvider()
    {
        android.content.UriMatcher v0_1 = new android.content.UriMatcher(-1);
        com.yunke.versioncontrol.database.DownloadInfoContentProvider.uriMatcher = v0_1;
        v0_1.addURI("com.yunke.versioncontrol.DownloadInfoContentProvider", "downloadinfo", 1);
        v0_1.addURI("com.yunke.versioncontrol.DownloadInfoContentProvider", "downlimitapp", 2);
        v0_1.addURI("com.yunke.versioncontrol.DownloadInfoContentProvider", "unreinstall", 3);
        return;
    }

    public DownloadInfoContentProvider()
    {
        return;
    }

    private String getTableName(android.net.Uri p2)
    {
        String v2_3 = com.yunke.versioncontrol.database.DownloadInfoContentProvider.uriMatcher.match(p2);
        if (v2_3 == 1) {
            return "downloadinfo";
        } else {
            if (v2_3 == 2) {
                return "downlimitapp";
            } else {
                if (v2_3 == 3) {
                    return "unreinstall";
                } else {
                    return 0;
                }
            }
        }
    }

    public int delete(android.net.Uri p3, String p4, String[] p5)
    {
        int v0_0 = this.getTableName(p3);
        if (android.text.TextUtils.isEmpty(v0_0)) {
            android.content.ContentResolver v5_4 = new StringBuilder("Unsupported URI:");
            v5_4.append(p3);
            throw new IllegalArgumentException(v5_4.toString());
        } else {
            IllegalArgumentException v4_2 = com.yunke.versioncontrol.database.DownloadInfoContentProvider.sqLiteDatabase.delete(v0_0, p4, p5);
            if (v4_2 > null) {
                this.context.getContentResolver().notifyChange(p3, 0);
            }
            return v4_2;
        }
    }

    public String getType(android.net.Uri p2)
    {
        return String.valueOf(com.yunke.versioncontrol.database.DownloadInfoContentProvider.uriMatcher.match(p2));
    }

    public declared_synchronized android.net.Uri insert(android.net.Uri p6, android.content.ContentValues p7)
    {
        try {
            StringBuilder v1_0 = this.getTableName(p6);
        } catch (String v6_2) {
            throw v6_2;
        }
        if (android.text.TextUtils.isEmpty(v1_0)) {
            StringBuilder v1_2 = new StringBuilder("Unsupported URI:");
            v1_2.append(p6);
            throw new IllegalArgumentException(v1_2.toString());
        } else {
            if (com.yunke.versioncontrol.database.DownloadInfoContentProvider.sqLiteDatabase.insert(v1_0, 0, p7) >= 0) {
                return p6;
            } else {
                return 0;
            }
        }
    }

    public boolean onCreate()
    {
        try {
            int v0_0 = this.getContext();
            this.context = v0_0;
            com.yunke.versioncontrol.database.DBOpenHelper v1_0 = new com.yunke.versioncontrol.database.DBOpenHelper(this.context, v0_0.getDatabasePath("yunke").getAbsolutePath());
            com.yunke.versioncontrol.database.DownloadInfoContentProvider.mDBOpenHelper = v1_0;
            com.yunke.versioncontrol.database.DownloadInfoContentProvider.sqLiteDatabase = v1_0.getWritableDatabase();
            return 1;
        } catch (Exception) {
            return 0;
        }
    }

    public android.database.Cursor query(android.net.Uri p9, String[] p10, String p11, String[] p12, String p13)
    {
        String v1 = this.getTableName(p9);
        if (android.text.TextUtils.isEmpty(v1)) {
            StringBuilder v11_2 = new StringBuilder("Unsupported URI:");
            v11_2.append(p9);
            throw new IllegalArgumentException(v11_2.toString());
        } else {
            return com.yunke.versioncontrol.database.DownloadInfoContentProvider.sqLiteDatabase.query(v1, p10, p11, p12, 0, 0, p13);
        }
    }

    public int update(android.net.Uri p3, android.content.ContentValues p4, String p5, String[] p6)
    {
        String v0 = this.getTableName(p3);
        if (android.text.TextUtils.isEmpty(v0)) {
            StringBuilder v5_2 = new StringBuilder("Unsupported URI:");
            v5_2.append(p3);
            throw new IllegalArgumentException(v5_2.toString());
        } else {
            int v3_3 = com.yunke.versioncontrol.database.DownloadInfoContentProvider.sqLiteDatabase.update(v0, p4, p5, p6);
            if (v3_3 <= 0) {
                v3_3 = -1;
            }
            return v3_3;
        }
    }
}
