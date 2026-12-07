package com.yunke.whats4b.database;
public class WhatsAppDatabaseHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final String DATABASE_NAME = "WhatsApp.db";
    private static final int DATABASE_VERSION = 2;
    public static final String TABLE_WHATS_APP = "WhatsApp";
    public static final String TABLE_WHATS_APP_FILE = "WhatsAppFile";
    public static final String TABLE_WHATS_APP_FRIEND = "WhatsAppFriend";
    public static final String TABLE_WHATS_APP_HEAD = "WhatsAppHead";
    public static final String TABLE_WHATS_APP_MESSAGE_LAST_DATE = "WhatsAppMessageLastDate";
    public static final String TABLE_WHATS_APP_PICTURE = "WhatsAppPicture";
    public static final String TABLE_WHATS_APP_VIDEO = "WhatsAppVideo";
    public static final String TABLE_WHATS_APP_VOICE = "WhatsAppVoice";
    private static final String TAG = "WhatsAppDatabaseHelper";

    public WhatsAppDatabaseHelper(android.content.Context p4)
    {
        super(p4, "WhatsApp.db", 0, 2);
        return;
    }

    public WhatsAppDatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4)
    {
        super(p1, p2, p3, p4);
        return;
    }

    public WhatsAppDatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4, android.database.DatabaseErrorHandler p5)
    {
        super(p1, p2, p3, p4, p5);
        return;
    }

    private void createAllTablesVersion1(android.database.sqlite.SQLiteDatabase p18)
    {
        String v1_10 = new StringBuffer();
        v1_10.append("CREATE TABLE IF NOT EXISTS [WhatsAppMessageLastDate] (");
        v1_10.append("[uid] TEXT NOT NULL , ");
        v1_10.append("[time] LONG)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppMessageLastDate sql=").append(v1_10.toString()).toString());
        p18.execSQL(v1_10.toString());
        String v1_14 = new StringBuffer();
        v1_14.append("CREATE TABLE IF NOT EXISTS [WhatsApp] (");
        v1_14.append("[uid] TEXT NOT NULL, ");
        v1_14.append("[isDuo] INTEGER)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsApp sql=").append(v1_14.toString()).toString());
        p18.execSQL(v1_14.toString());
        String v1_17 = new StringBuffer();
        v1_17.append("CREATE TABLE IF NOT EXISTS [WhatsAppVoice] (");
        v1_17.append("[uid] TEXT NOT NULL, ");
        v1_17.append("[fileName] TEXT , ");
        v1_17.append("[keyId] TEXT , ");
        v1_17.append("[friendUid] TEXT , ");
        v1_17.append("[key_from_me] TEXT , ");
        v1_17.append("[timestamp] TEXT , ");
        v1_17.append("[path] TEXT , ");
        v1_17.append("[duration] INTEGER , ");
        v1_17.append("[length] LONG , ");
        v1_17.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppVoice sql=").append(v1_17.toString()).toString());
        p18.execSQL(v1_17.toString());
        String v1_20 = new StringBuffer();
        v1_20.append("CREATE TABLE IF NOT EXISTS [WhatsAppPicture] (");
        v1_20.append("[uid] TEXT NOT NULL, ");
        v1_20.append("[fileName] TEXT , ");
        v1_20.append("[keyId] TEXT , ");
        v1_20.append("[friendUid] TEXT , ");
        v1_20.append("[key_from_me] TEXT , ");
        v1_20.append("[timestamp] TEXT , ");
        v1_20.append("[picturePath] TEXT , ");
        v1_20.append("[width] INTEGER , ");
        v1_20.append("[height] INTEGER , ");
        v1_20.append("[length] LONG , ");
        v1_20.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppPicture sql=").append(v1_20.toString()).toString());
        p18.execSQL(v1_20.toString());
        String v1_3 = new StringBuffer();
        v1_3.append("CREATE TABLE IF NOT EXISTS [WhatsAppVideo] (");
        v1_3.append("[uid] TEXT NOT NULL, ");
        v1_3.append("[fileName] TEXT , ");
        v1_3.append("[keyId] TEXT , ");
        v1_3.append("[friendUid] TEXT , ");
        v1_3.append("[key_from_me] TEXT , ");
        v1_3.append("[timestamp] TEXT , ");
        v1_3.append("[picturePath] TEXT , ");
        v1_3.append("[videoPath] TEXT , ");
        v1_3.append("[duration] INTEGER , ");
        v1_3.append("[length] LONG , ");
        v1_3.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppVideo sql=").append(v1_3.toString()).toString());
        p18.execSQL(v1_3.toString());
        String v1_6 = new StringBuffer();
        v1_6.append("CREATE TABLE IF NOT EXISTS [WhatsAppFile] (");
        v1_6.append("[uid] TEXT NOT NULL, ");
        v1_6.append("[fileName] TEXT , ");
        v1_6.append("[keyId] TEXT , ");
        v1_6.append("[friendUid] TEXT , ");
        v1_6.append("[key_from_me] TEXT , ");
        v1_6.append("[timestamp] TEXT , ");
        v1_6.append("[path] TEXT , ");
        v1_6.append("[length] LONG , ");
        v1_6.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppFile sql=").append(v1_6.toString()).toString());
        p18.execSQL(v1_6.toString());
        String v1_9 = new StringBuffer();
        v1_9.append("CREATE TABLE IF NOT EXISTS [WhatsAppHead] (");
        v1_9.append("[uid] TEXT NOT NULL , ");
        v1_9.append("[headTime] LONG , ");
        v1_9.append("[headUpload] INTEGER)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion1: create WhatsAppHead sql=").append(v1_9.toString()).toString());
        p18.execSQL(v1_9.toString());
        return;
    }

    private void createAllTablesVersion2(android.database.sqlite.SQLiteDatabase p4)
    {
        String v0_1 = new StringBuffer();
        v0_1.append("CREATE TABLE IF NOT EXISTS [WhatsAppFriend] (");
        v0_1.append("[whats_app_user_id] TEXT NOT NULL, ");
        v0_1.append("[whats_app_friend_id] TEXT NOT NULL, ");
        v0_1.append("[status] INTEGER , ");
        v0_1.append("[friend_time] LONG , ");
        v0_1.append("[mobile] TEXT , ");
        v0_1.append("[nickname] TEXT , ");
        v0_1.append("[avatar] TEXT , ");
        v0_1.append("[address] TEXT , ");
        v0_1.append("[gender] INTEGER , ");
        v0_1.append("[birthday_date] TEXT , ");
        v0_1.append("[remark] TEXT , ");
        v0_1.append("[other] TEXT , ");
        v0_1.append("[rid] TEXT , ");
        v0_1.append("[follow_status] INTEGER)");
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion15: create WhatsAppFriend sql=").append(v0_1.toString()).toString());
        p4.execSQL(v0_1.toString());
        return;
    }

    public static com.yunke.whats4b.database.WhatsAppDatabaseHelper getInstance(android.content.Context p2)
    {
        com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.access$000();
        try {
            if (com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.access$100() == null) {
                if (p2 != 0) {
                    com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.access$102(new com.yunke.whats4b.database.WhatsAppDatabaseHelper(p2));
                } else {
                    com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", "DatabaseHelper.getInstance: invalid context.");
                    return 0;
                }
            }
        } catch (int v2_4) {
            throw v2_4;
        }
        return com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.access$100();
    }

    public String[] getTablAllColuneNames(String p8, android.database.sqlite.SQLiteDatabase p9, String p10)
    {
        int v1 = 0;
        try {
            Exception v8_2 = p9.rawQuery(new StringBuilder().append("SELECT * FROM ").append(p8).toString(), 0);
            try {
                Throwable v9_3 = v8_2.getColumnNames();
                String v2_1 = new StringBuffer();
                StringBuilder v3_0 = v9_3.length;
                int v4_0 = 0;
            } catch (Throwable v9_2) {
                com.yunke.util.YunkeLog.e(p10, "DatabaseHelper.getPositionColumeName: caught exception.", v9_2);
                if (v8_2 != null) {
                    try {
                        v8_2.close();
                    } catch (Exception v8_5) {
                        com.yunke.util.YunkeLog.e(p10, "DatabaseHelper.getPositionColumeName: close cursor caught exception.", v8_5);
                    }
                }
                return 0;
            }
            while (v4_0 < v3_0) {
                Throwable v5 = v9_3[v4_0];
                if (v4_0 > 0) {
                    v2_1.append(",");
                }
                v2_1.append(v5);
                v4_0++;
            }
            com.yunke.util.YunkeLog.v(p10, new StringBuilder().append("DatabaseHelper.getTablAllColuneNames: res -> ").append(v2_1.toString()).toString());
            if (v8_2 != null) {
                try {
                    v8_2.close();
                } catch (Exception v8_3) {
                    com.yunke.util.YunkeLog.e(p10, "DatabaseHelper.getPositionColumeName: close cursor caught exception.", v8_3);
                }
            }
            return v9_3;
        } catch (Throwable v9_2) {
            v8_2 = 0;
        } catch (Throwable v9_1) {
            if (v1 != 0) {
                try {
                    v1.close();
                } catch (Exception v8_4) {
                    com.yunke.util.YunkeLog.e(p10, "DatabaseHelper.getPositionColumeName: close cursor caught exception.", v8_4);
                }
            }
            throw v9_1;
        } catch (Throwable v9_1) {
            v1 = v8_2;
        }
    }

    public void onCreate(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", "DatabaseHelper.onCreate: ");
        this.createAllTablesVersion1(p3);
        this.createAllTablesVersion2(p3);
        return;
    }

    public void onOpen(android.database.sqlite.SQLiteDatabase p1)
    {
        super.onOpen(p1);
        return;
    }

    public void onUpgrade(android.database.sqlite.SQLiteDatabase p3, int p4, int p5)
    {
        com.yunke.util.YunkeLog.v("WhatsAppDatabaseHelper", new StringBuilder().append("DatabaseHelper.onUpgrade: oldVersion=").append(p4).append(" newVersion=").append(p5).toString());
        this.createAllTablesVersion2(p3);
        return;
    }

    public boolean sqlTableIsExist(String p7, android.database.sqlite.SQLiteDatabase p8)
    {
        String v2_0 = 0;
        if (p7 != null) {
            try {
                android.database.Cursor v3_0 = p8.rawQuery(new StringBuilder().append("select count(*) as c from Sqlite_master  where type =\'table\' and name =\'").append(p7.trim()).append("\' ").toString(), 0);
            } catch (Exception v7_6) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sqlTableIsExist caught > ").append(v7_6.toString()).toString(), v7_6);
                if (v3_0 == null) {
                    return v2_0;
                } else {
                    try {
                        v3_0.close();
                    } catch (Exception v7_8) {
                        String v8_8 = new StringBuilder();
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", v8_8.append("sqlTableIsExist close cursor caught > ").append(v7_8.toString()).toString(), v7_8);
                    }
                    return v2_0;
                }
            } catch (Exception v7_7) {
                if (v3_0 != null) {
                    try {
                        v3_0.close();
                    } catch (String v8_6) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("sqlTableIsExist close cursor caught > ").append(v8_6.toString()).toString(), v8_6);
                    }
                }
                throw v7_7;
            }
            if ((v3_0 != null) && ((v3_0.moveToNext()) && (v3_0.getInt(0) > 0))) {
                v2_0 = 1;
            }
            if (v3_0 == null) {
                return v2_0;
            } else {
                try {
                    v3_0.close();
                } catch (Exception v7_8) {
                    v8_8 = new StringBuilder();
                }
                return v2_0;
            }
        } else {
            return 0;
        }
    }
}
