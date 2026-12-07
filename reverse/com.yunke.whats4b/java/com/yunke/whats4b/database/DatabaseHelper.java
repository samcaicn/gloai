package com.yunke.whats4b.database;
public class DatabaseHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final String DATABASE_NAME = "LogDB.db";
    private static final int DATABASE_VERSION = 16;
    public static final String TABLE_DATE = "LastDate";
    public static final String TABLE_DATE_TEMP = "DateTemp";
    public static final String TABLE_DIR32 = "Dir32";
    public static final String TABLE_EMOJI = "EmojiInfo";
    public static final String TABLE_FILE = "File";
    public static final String TABLE_HEAD_DATE = "HeadDate";
    public static final String TABLE_HEAD_DATE_TEMP = "HeadDateTemp";
    public static final String TABLE_NAME = "Uin";
    public static final String TABLE_NULL_MESSAGE = "NullMessage";
    public static final String TABLE_PASSWORD = "Password";
    public static final String TABLE_PICTURE = "Picture";
    public static final String TABLE_POSITION = "Position";
    public static final String TABLE_POSITION_TMP = "Position_TMP";
    public static final String TABLE_POSITION_TMP_CACHE = "Position_TMP_CACHE";
    public static final String TABLE_REUPLOAD_TIME = "ReuploadTime";
    public static final String TABLE_SNS_IMG = "SnsImg";
    public static final String TABLE_VIDEO = "Video";
    public static final String TABLE_VOICE = "Voice";
    public static final String TABLE_WHATS_APP_FRIEND = "WhatsAppFriend";
    public static final String TABLE_YUNKE_LOG_PATH_OLD = "YunkeLogPathOld";
    private static final String TAG = "DatabaseHelper";

    private DatabaseHelper(android.content.Context p4)
    {
        super(p4, "LogDB.db", 0, 16);
        return;
    }

    private DatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4)
    {
        super(p1, p2, p3, p4);
        return;
    }

    private DatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4, android.database.DatabaseErrorHandler p5)
    {
        super(p1, p2, p3, p4, p5);
        return;
    }

    private void addPositionsVersion7(java.util.ArrayList p7, android.database.sqlite.SQLiteDatabase p8)
    {
        if ((p7 != null) && (p7.size() != 0)) {
            java.util.Iterator v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                Exception v0_1 = ((com.yunke.whats4b.bean.Position) v7_1.next());
                try {
                    String v2_1 = new Object[6];
                    v2_1[0] = Double.valueOf(v0_1.latitude);
                    v2_1[1] = Double.valueOf(v0_1.longitude);
                    v2_1[2] = v0_1.timestr;
                    v2_1[3] = v0_1.mAddr;
                    v2_1[4] = v0_1.mLocationDescribe;
                    v2_1[5] = v0_1.mPoi;
                    p8.execSQL("INSERT INTO Position VALUES(null, ?, ?, ?,?,?,?)", v2_1);
                } catch (Exception v0_4) {
                    com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.addPositionsVersion7: close cursor caught exception. ", v0_4);
                }
            }
        }
        return;
    }

    private void alertPositionTable(int p4, int p5, android.database.sqlite.SQLiteDatabase p6)
    {
        String v4_1;
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.alertPositionTable: oldPositionTableVersion=").append(p4).append(" newPositionTableVersion=").append(p5).toString());
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.alertPositionTable: rename position table sql=").append("ALTER TABLE Position RENAME TO Position_TMP").toString());
        p6.execSQL("ALTER TABLE Position RENAME TO Position_TMP");
        this.createPositionTalbe(p5, p6);
        switch (p4) {
            case 5:
            case 6:
                v4_1 = this.readPositionVersion5(p6, " SELECT * FROM Position_TMP");
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                v4_1 = this.readPositionVersion7(p6, " SELECT * FROM Position_TMP");
                break;
            default:
                v4_1 = 0;
        }
        this.addPositionsVersion7(v4_1, p6);
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.alertPositionTable: drop position table sql=").append("DROP TABLE Position_TMP").toString());
        p6.execSQL("DROP TABLE Position_TMP");
        return;
    }

    private void createAllTablesVersion14(android.database.sqlite.SQLiteDatabase p22)
    {
        String v1_13 = new StringBuffer();
        v1_13.append("CREATE TABLE IF NOT EXISTS [Uin] (");
        v1_13.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v1_13.append("[code] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Uin sql=").append(v1_13.toString()).toString());
        p22.execSQL(v1_13.toString());
        String v1_19 = new StringBuffer();
        v1_19.append("CREATE TABLE IF NOT EXISTS [LastDate] (");
        v1_19.append("[username] TEXT NOT NULL PRIMARY KEY, ");
        v1_19.append("[time] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create LastDate sql=").append(v1_19.toString()).toString());
        p22.execSQL(v1_19.toString());
        String v1_37 = new StringBuffer();
        v1_37.append("CREATE TABLE IF NOT EXISTS [DateTemp] (");
        v1_37.append("[username] TEXT NOT NULL PRIMARY KEY, ");
        v1_37.append("[time] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create DateTemp sql=").append(v1_37.toString()).toString());
        p22.execSQL(v1_37.toString());
        String v1_50 = new StringBuffer();
        v1_50.append("CREATE TABLE IF NOT EXISTS [Voice] (");
        v1_50.append("[owner] TEXT NOT NULL, ");
        v1_50.append("[filename] TEXT NOT NULL, ");
        v1_50.append("[username] TEXT , ");
        v1_50.append("[msgId] TEXT , ");
        v1_50.append("[netOffset] TEXT , ");
        v1_50.append("[fileNowSize] TEXT , ");
        v1_50.append("[totalLen] TEXT , ");
        v1_50.append("[createTime] TEXT , ");
        v1_50.append("[lastModifyTime] TEXT , ");
        v1_50.append("[clientId] TEXT , ");
        v1_50.append("[voiceLength] TEXT , ");
        v1_50.append("[msgLocalId] TEXT , ");
        v1_50.append("[huMan] TEXT , ");
        v1_50.append("[reserved1] TEXT , ");
        v1_50.append("[reserved2] TEXT , ");
        v1_50.append("[msgSource] TEXT , ");
        v1_50.append("[msgFlag] TEXT , ");
        v1_50.append("[msgSeq] TEXT , ");
        v1_50.append("[masterBufId] TEXT , ");
        v1_50.append("[checksum] TEXT , ");
        v1_50.append("[url] TEXT , ");
        v1_50.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Voice sql=").append(v1_50.toString()).toString());
        p22.execSQL(v1_50.toString());
        String v1_3 = new StringBuffer();
        v1_3.append("CREATE TABLE  IF NOT EXISTS [Password] (");
        v1_3.append("[pwd] TEXT NOT NULL PRIMARY KEY )");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Password sql=").append(v1_3.toString()).toString());
        p22.execSQL(v1_3.toString());
        String v1_6 = new StringBuffer();
        v1_6.append("CREATE TABLE IF NOT EXISTS [HeadDate] (");
        v1_6.append("[username] TEXT NOT NULL PRIMARY KEY, ");
        v1_6.append("[time] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create HeadDate sql=").append(v1_6.toString()).toString());
        p22.execSQL(v1_6.toString());
        String v1_9 = new StringBuffer();
        v1_9.append("CREATE TABLE IF NOT EXISTS [HeadDateTemp] (");
        v1_9.append("[username] TEXT NOT NULL PRIMARY KEY, ");
        v1_9.append("[time] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create HeadDateTemp sql=").append(v1_9.toString()).toString());
        p22.execSQL(v1_9.toString());
        String v1_12 = new StringBuffer();
        v1_12.append("CREATE TABLE IF NOT EXISTS [Picture] (");
        v1_12.append("[owner] TEXT NOT NULL, ");
        v1_12.append("[msgSvrId] TEXT , ");
        v1_12.append("[offset] TEXT , ");
        v1_12.append("[totalLen] TEXT , ");
        v1_12.append("[bigImgPath] TEXT , ");
        v1_12.append("[thumbImgPath] TEXT , ");
        v1_12.append("[createtime] TEXT , ");
        v1_12.append("[msglocalid] TEXT , ");
        v1_12.append("[nettimes] TEXT , ");
        v1_12.append("[reserved1] TEXT , ");
        v1_12.append("[reserved2] TEXT , ");
        v1_12.append("[reserved3] TEXT , ");
        v1_12.append("[reserved4] TEXT , ");
        v1_12.append("[hashdthumb] TEXT , ");
        v1_12.append("[iscomplete] TEXT , ");
        v1_12.append("[origImgMD5] TEXT , ");
        v1_12.append("[compressType] TEXT , ");
        v1_12.append("[midImgPath] TEXT , ");
        v1_12.append("[forwardType] TEXT , ");
        v1_12.append("[url] TEXT , ");
        v1_12.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Picture sql=").append(v1_12.toString()).toString());
        p22.execSQL(v1_12.toString());
        String v1_18 = new StringBuffer();
        v1_18.append("CREATE TABLE IF NOT EXISTS [Video] (");
        v1_18.append("[owner] TEXT NOT NULL, ");
        v1_18.append("[filename] TEXT , ");
        v1_18.append("[clientid] TEXT , ");
        v1_18.append("[msgsvrid] TEXT , ");
        v1_18.append("[netoffset] TEXT , ");
        v1_18.append("[filenowsize] TEXT , ");
        v1_18.append("[totallen] TEXT , ");
        v1_18.append("[thumbnetoffset] TEXT , ");
        v1_18.append("[thumblen] TEXT , ");
        v1_18.append("[createtime] TEXT , ");
        v1_18.append("[lastmodifytime] TEXT , ");
        v1_18.append("[downloadtime] TEXT , ");
        v1_18.append("[videolength] TEXT , ");
        v1_18.append("[msglocalid] TEXT , ");
        v1_18.append("[nettimes] TEXT , ");
        v1_18.append("[cameratype] TEXT , ");
        v1_18.append("[user] TEXT , ");
        v1_18.append("[human] TEXT , ");
        v1_18.append("[reserved1] TEXT , ");
        v1_18.append("[reserved2] TEXT , ");
        v1_18.append("[reserved3] TEXT , ");
        v1_18.append("[reserved4] TEXT , ");
        v1_18.append("[videofuncflag] TEXT , ");
        v1_18.append("[masssendid] TEXT , ");
        v1_18.append("[masssendlist] TEXT , ");
        v1_18.append("[videomd5] TEXT , ");
        v1_18.append("[streamvideo] TEXT , ");
        v1_18.append("[statextstr] TEXT , ");
        v1_18.append("[downloadscene] TEXT , ");
        v1_18.append("[mmsightextinfo] TEXT , ");
        v1_18.append("[preloadsize] TEXT , ");
        v1_18.append("[videoformat] TEXT , ");
        v1_18.append("[url] TEXT , ");
        v1_18.append("[picurl] TEXT , ");
        v1_18.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Video sql=").append(v1_18.toString()).toString());
        p22.execSQL(v1_18.toString());
        String v1_22 = new StringBuffer();
        v1_22.append("CREATE TABLE IF NOT EXISTS [File] (");
        v1_22.append("[owner] TEXT NOT NULL, ");
        v1_22.append("[appId] TEXT , ");
        v1_22.append("[sdkVer] TEXT , ");
        v1_22.append("[mediaSvrId] TEXT , ");
        v1_22.append("[mediaId] TEXT , ");
        v1_22.append("[clientAppDataId] TEXT , ");
        v1_22.append("[type] TEXT , ");
        v1_22.append("[totalLen] TEXT , ");
        v1_22.append("[offset] TEXT , ");
        v1_22.append("[isUpload] TEXT , ");
        v1_22.append("[createTime] TEXT , ");
        v1_22.append("[lastModifyTime] TEXT , ");
        v1_22.append("[fileFullPath] TEXT , ");
        v1_22.append("[fullXml] TEXT , ");
        v1_22.append("[msgInfoId] TEXT , ");
        v1_22.append("[netTimes] TEXT , ");
        v1_22.append("[isUseCdn] TEXT , ");
        v1_22.append("[signature] TEXT , ");
        v1_22.append("[fakeAeskey] TEXT , ");
        v1_22.append("[fakeSignature] TEXT , ");
        v1_22.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create File sql=").append(v1_22.toString()).toString());
        p22.execSQL(v1_22.toString());
        String v1_25 = new StringBuffer();
        v1_25.append("CREATE TABLE IF NOT EXISTS [SnsImg] (");
        v1_25.append("[owner] TEXT NOT NULL, ");
        v1_25.append("[snsId] TEXT , ");
        v1_25.append("[createTime] TEXT , ");
        v1_25.append("[url] TEXT , ");
        v1_25.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create SnsImg sql=").append(v1_25.toString()).toString());
        p22.execSQL(v1_25.toString());
        String v1_28 = new StringBuffer();
        v1_28.append("CREATE TABLE IF NOT EXISTS [Dir32] (");
        v1_28.append("[name] TEXT NOT NULL, ");
        v1_28.append("[isDuo] INTEGER)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Dir32 sql=").append(v1_28.toString()).toString());
        p22.execSQL(v1_28.toString());
        String v1_31 = new StringBuffer();
        v1_31.append("CREATE TABLE IF NOT EXISTS [Position] (");
        v1_31.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v1_31.append("[latitude] DOUBLE,");
        v1_31.append("[longitude] DOUBLE,");
        v1_31.append("[createTime] TEXT NOT NULL,");
        v1_31.append("[addr] TEXT,");
        v1_31.append("[locationdescribe] TEXT,");
        v1_31.append("[poi] TEXT,");
        v1_31.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Position sql=").append(v1_31.toString()).toString());
        p22.execSQL(v1_31.toString());
        String v1_35 = new StringBuffer();
        v1_35.append("CREATE TABLE IF NOT EXISTS [Position_TMP_CACHE] (");
        v1_35.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v1_35.append("[latitude] DOUBLE,");
        v1_35.append("[longitude] DOUBLE,");
        v1_35.append("[coordinate_type] INTEGER,");
        v1_35.append("[createTime] LONG,");
        v1_35.append("[addr] TEXT,");
        v1_35.append("[locationdescribe] TEXT,");
        v1_35.append("[poi] TEXT,");
        v1_35.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create Position_TMP_CACHE sql=").append(v1_35.toString()).toString());
        p22.execSQL(v1_35.toString());
        String v1_40 = new StringBuffer();
        v1_40.append("CREATE TABLE IF NOT EXISTS [ReuploadTime] (");
        v1_40.append("[wxid] TEXT NOT NULL, ");
        v1_40.append("[isForce] INTEGER, ");
        v1_40.append("[startTime] TEXT, ");
        v1_40.append("[endTime] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create ReuploadTime sql=").append(v1_40.toString()).toString());
        p22.execSQL(v1_40.toString());
        String v1_43 = new StringBuffer();
        v1_43.append("CREATE TABLE IF NOT EXISTS [EmojiInfo] (");
        v1_43.append("[owner] TEXT NOT NULL, ");
        v1_43.append("[md5] TEXT , ");
        v1_43.append("[type] TEXT , ");
        v1_43.append("[size] TEXT , ");
        v1_43.append("[name] TEXT , ");
        v1_43.append("[content] TEXT , ");
        v1_43.append("[groupId] TEXT , ");
        v1_43.append("[thumbUrl] TEXT , ");
        v1_43.append("[cdnUrl] TEXT , ");
        v1_43.append("[width] TEXT , ");
        v1_43.append("[height] TEXT , ");
        v1_43.append("[externUrl] TEXT , ");
        v1_43.append("[reserved1] TEXT , ");
        v1_43.append("[reserved2] TEXT , ");
        v1_43.append("[reserved3] TEXT , ");
        v1_43.append("[isDuo] TEXT , ");
        v1_43.append("[url] TEXT , ");
        v1_43.append("[status] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create EmojiInfo sql=").append(v1_43.toString()).toString());
        p22.execSQL(v1_43.toString());
        String v1_46 = new StringBuffer();
        v1_46.append("CREATE TABLE IF NOT EXISTS [NullMessage] (");
        v1_46.append("[owner] TEXT NOT NULL, ");
        v1_46.append("[msgSvrId] TEXT , ");
        v1_46.append("[type] TEXT , ");
        v1_46.append("[isSend] TEXT , ");
        v1_46.append("[createTime] TEXT , ");
        v1_46.append("[talker] TEXT , ");
        v1_46.append("[content] TEXT , ");
        v1_46.append("[length] TEXT , ");
        v1_46.append("[databasePath] TEXT)");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion14: create NullMessage sql=").append(v1_46.toString()).toString());
        p22.execSQL(v1_46.toString());
        return;
    }

    private void createAllTablesVersion15(android.database.sqlite.SQLiteDatabase p4)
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
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createAllTablesVersion15: create WhatsAppFriend sql=").append(v0_1.toString()).toString());
        p4.execSQL(v0_1.toString());
        return;
    }

    private void createPositionTalbe(int p4, android.database.sqlite.SQLiteDatabase p5)
    {
        switch (p4) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                String v4_2 = new StringBuffer();
                v4_2.append("CREATE TABLE IF NOT EXISTS [Position] (");
                v4_2.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
                v4_2.append("[latitude] DOUBLE,");
                v4_2.append("[longitude] DOUBLE,");
                v4_2.append("[createTime] TEXT NOT NULL,");
                v4_2.append("[addr] TEXT,");
                v4_2.append("[locationdescribe] TEXT,");
                v4_2.append("[poi] TEXT,");
                v4_2.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
                com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createPositionTalbe: create new position table sql=").append(v4_2.toString()).toString());
                p5.execSQL(v4_2.toString());
                break;
            default:
                com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.createPositionTalbe: invalid version ").append(p4).toString());
        }
        return;
    }

    private void dropAllTablesBasedOnVersion14(android.database.sqlite.SQLiteDatabase p5)
    {
        String v0_1 = new StringBuffer();
        v0_1.append("DROP TABLE IF EXISTS Uin");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Uin sql=").append(v0_1.toString()).toString());
        p5.execSQL(v0_1.toString());
        String v0_20 = new StringBuffer();
        v0_20.append("DROP TABLE IF EXISTS LastDate");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop LastDate sql=").append(v0_20.toString()).toString());
        p5.execSQL(v0_20.toString());
        String v0_41 = new StringBuffer();
        v0_41.append("DROP TABLE IF EXISTS DateTemp");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop DateTemp sql=").append(v0_41.toString()).toString());
        p5.execSQL(v0_41.toString());
        String v0_44 = new StringBuffer();
        v0_44.append("DROP TABLE IF EXISTS Voice");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Voice sql=").append(v0_44.toString()).toString());
        p5.execSQL(v0_44.toString());
        String v0_47 = new StringBuffer();
        v0_47.append("DROP TABLE IF EXISTS Password");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Password sql=").append(v0_47.toString()).toString());
        p5.execSQL(v0_47.toString());
        String v0_50 = new StringBuffer();
        v0_50.append("DROP TABLE IF EXISTS HeadDate");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop HeadDate sql=").append(v0_50.toString()).toString());
        p5.execSQL(v0_50.toString());
        String v0_4 = new StringBuffer();
        v0_4.append("DROP TABLE IF EXISTS HeadDateTemp");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop HeadDateTemp sql=").append(v0_4.toString()).toString());
        p5.execSQL(v0_4.toString());
        String v0_7 = new StringBuffer();
        v0_7.append("DROP TABLE IF EXISTS Picture");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Picture sql=").append(v0_7.toString()).toString());
        p5.execSQL(v0_7.toString());
        String v0_10 = new StringBuffer();
        v0_10.append("DROP TABLE IF EXISTS Video");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Video sql=").append(v0_10.toString()).toString());
        p5.execSQL(v0_10.toString());
        String v0_13 = new StringBuffer();
        v0_13.append("DROP TABLE IF EXISTS File");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop File sql=").append(v0_13.toString()).toString());
        p5.execSQL(v0_13.toString());
        String v0_17 = new StringBuffer();
        v0_17.append("DROP TABLE IF EXISTS SnsImg");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop SnsImg sql=").append(v0_17.toString()).toString());
        p5.execSQL(v0_17.toString());
        String v0_22 = new StringBuffer();
        v0_22.append("DROP TABLE IF EXISTS Dir32");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Dir32 sql=").append(v0_22.toString()).toString());
        p5.execSQL(v0_22.toString());
        String v0_25 = new StringBuffer();
        v0_25.append("DROP TABLE IF EXISTS Position");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Position sql=").append(v0_25.toString()).toString());
        p5.execSQL(v0_25.toString());
        String v0_28 = new StringBuffer();
        v0_28.append("DROP TABLE IF EXISTS Position_TMP_CACHE");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop Position_TMP_CACHE sql=").append(v0_28.toString()).toString());
        p5.execSQL(v0_28.toString());
        String v0_31 = new StringBuffer();
        v0_31.append("DROP TABLE IF EXISTS ReuploadTime");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop ReuploadTime sql=").append(v0_31.toString()).toString());
        p5.execSQL(v0_31.toString());
        String v0_34 = new StringBuffer();
        v0_34.append("DROP TABLE IF EXISTS EmojiInfo");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop EmojiInfo sql=").append(v0_34.toString()).toString());
        p5.execSQL(v0_34.toString());
        String v0_37 = new StringBuffer();
        v0_37.append("DROP TABLE IF EXISTS NullMessage");
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.dropAllTablesBasedOnVersion14: drop NullMessage sql=").append(v0_37.toString()).toString());
        p5.execSQL(v0_37.toString());
        return;
    }

    public static com.yunke.whats4b.database.DatabaseHelper getInstance(android.content.Context p2)
    {
        com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.access$000();
        try {
            if (com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.access$100() == null) {
                if (p2 != 0) {
                    com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.access$102(new com.yunke.whats4b.database.DatabaseHelper(p2));
                } else {
                    com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.getInstance: invalid context.");
                    return 0;
                }
            }
        } catch (int v2_4) {
            throw v2_4;
        }
        return com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.access$100();
    }

    private int getPositionTableDBVersion(android.database.sqlite.SQLiteDatabase p5)
    {
        int v5_3 = this.getTablAllColuneNames("Position", p5, "DatabaseHelper");
        if (v5_3 != 0) {
            int v5_4 = v5_3.length;
            com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.getPositionTableDBVersion: num=").append(v5_4).toString());
            if (v5_4 != 4) {
                if (v5_4 != 7) {
                    return -1;
                } else {
                    return 7;
                }
            } else {
                return 5;
            }
        } else {
            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.getPositionTableDBVersion: invalid columns.");
            return -1;
        }
    }

    private void handleUpgradeVersion10To11(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.handleUpgradeVersion10To11: ");
        String v0_3 = new StringBuffer();
        v0_3.append("CREATE TABLE IF NOT EXISTS [ReuploadTime] (");
        v0_3.append("[wxid] TEXT NOT NULL, ");
        v0_3.append("[isForce] INTEGER, ");
        v0_3.append("[startTime] TEXT, ");
        v0_3.append("[endTime] TEXT)");
        p3.execSQL(v0_3.toString());
        return;
    }

    private void handleUpgradeVersion12To13(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.handleUpgradeVersion12To13: ");
        String v0_2 = new StringBuffer();
        v0_2.append("CREATE TABLE IF NOT EXISTS [EmojiInfo] (");
        v0_2.append("[owner] TEXT NOT NULL, ");
        v0_2.append("[md5] TEXT , ");
        v0_2.append("[type] TEXT , ");
        v0_2.append("[size] TEXT , ");
        v0_2.append("[name] TEXT , ");
        v0_2.append("[content] TEXT , ");
        v0_2.append("[groupId] TEXT , ");
        v0_2.append("[thumbUrl] TEXT , ");
        v0_2.append("[cdnUrl] TEXT , ");
        v0_2.append("[width] TEXT , ");
        v0_2.append("[height] TEXT , ");
        v0_2.append("[externUrl] TEXT , ");
        v0_2.append("[reserved1] TEXT , ");
        v0_2.append("[reserved2] TEXT , ");
        v0_2.append("[reserved3] TEXT , ");
        v0_2.append("[isDuo] TEXT , ");
        v0_2.append("[url] TEXT , ");
        v0_2.append("[status] TEXT)");
        p3.execSQL(v0_2.toString());
        return;
    }

    private void handleUpgradeVersion13To14(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.handleUpgradeVersion13To14: ");
        String v0_3 = new StringBuffer();
        v0_3.append("CREATE TABLE IF NOT EXISTS [NullMessage] (");
        v0_3.append("[owner] TEXT NOT NULL, ");
        v0_3.append("[msgSvrId] TEXT , ");
        v0_3.append("[type] TEXT , ");
        v0_3.append("[isSend] TEXT , ");
        v0_3.append("[createTime] TEXT , ");
        v0_3.append("[talker] TEXT , ");
        v0_3.append("[content] TEXT , ");
        v0_3.append("[length] TEXT , ");
        v0_3.append("[databasePath] TEXT)");
        p3.execSQL(v0_3.toString());
        return;
    }

    private void handleUpgradeVersion6To7(android.database.sqlite.SQLiteDatabase p4)
    {
        if (!this.sqlTableIsExist("Position", p4)) {
            String v0_5 = new StringBuffer();
            v0_5.append("CREATE TABLE IF NOT EXISTS [Position] (");
            v0_5.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
            v0_5.append("[latitude] DOUBLE,");
            v0_5.append("[longitude] DOUBLE,");
            v0_5.append("[createTime] TEXT NOT NULL,");
            v0_5.append("[addr] TEXT,");
            v0_5.append("[locationdescribe] TEXT,");
            v0_5.append("[poi] TEXT,");
            v0_5.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
            com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.handleUpgradeVersion6To7: postion table not exit. create new position table sql=").append(v0_5.toString()).toString());
            p4.execSQL(v0_5.toString());
        } else {
            this.alertPositionTable(6, 7, p4);
        }
        return;
    }

    private void handleUpgradeVersion7To8(android.database.sqlite.SQLiteDatabase p4)
    {
        if (!this.sqlTableIsExist("Position", p4)) {
            String v0_4 = new StringBuffer();
            v0_4.append("CREATE TABLE IF NOT EXISTS [Position] (");
            v0_4.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
            v0_4.append("[latitude] DOUBLE,");
            v0_4.append("[longitude] DOUBLE,");
            v0_4.append("[createTime] TEXT NOT NULL,");
            v0_4.append("[addr] TEXT,");
            v0_4.append("[locationdescribe] TEXT,");
            v0_4.append("[poi] TEXT,");
            v0_4.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
            com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.handleUpgradeVersion7To8: position table not exist,create new position table sql=").append(v0_4.toString()).toString());
            p4.execSQL(v0_4.toString());
        }
        return;
    }

    private void handleUpgradeVersion8To9(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.handleUpgradeVersion8To9: ");
        String v0_6 = new StringBuffer();
        v0_6.append("CREATE TABLE IF NOT EXISTS [Position_TMP_CACHE] (");
        v0_6.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v0_6.append("[latitude] DOUBLE,");
        v0_6.append("[longitude] DOUBLE,");
        v0_6.append("[coordinate_type] INTEGER,");
        v0_6.append("[createTime] LONG,");
        v0_6.append("[addr] TEXT,");
        v0_6.append("[locationdescribe] TEXT,");
        v0_6.append("[poi] TEXT,");
        v0_6.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
        p3.execSQL(v0_6.toString());
        String v0_3 = new StringBuffer();
        v0_3.append("CREATE TABLE IF NOT EXISTS [Dir32] (");
        v0_3.append("[name] TEXT NOT NULL, ");
        v0_3.append("[isDuo] INTEGER)");
        p3.execSQL(v0_3.toString());
        return;
    }

    private void handleUpgradeVersion9To10(android.database.sqlite.SQLiteDatabase p5)
    {
        if (!this.sqlTableIsExist("Position", p5)) {
            this.createPositionTalbe(10, p5);
            String v0_5 = new StringBuffer();
            v0_5.append("CREATE TABLE IF NOT EXISTS [Position_TMP_CACHE] (");
            v0_5.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
            v0_5.append("[latitude] DOUBLE,");
            v0_5.append("[longitude] DOUBLE,");
            v0_5.append("[coordinate_type] INTEGER,");
            v0_5.append("[createTime] LONG,");
            v0_5.append("[addr] TEXT,");
            v0_5.append("[locationdescribe] TEXT,");
            v0_5.append("[poi] TEXT,");
            v0_5.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
            p5.execSQL(v0_5.toString());
        } else {
            String v0_3 = this.getPositionTableDBVersion(p5);
            com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.handleUpgradeVersion9To10: position db version ").append(v0_3).toString());
            if (v0_3 == 5) {
                this.alertPositionTable(5, 10, p5);
            }
        }
        return;
    }

    private java.util.ArrayList readPositionVersion7(android.database.sqlite.SQLiteDatabase p17, String p18)
    {
        Throwable v3_2 = new java.util.ArrayList();
        try {
            Exception v4_3 = p17.rawQuery(p18, 0);
        } catch (String v0_2) {
            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: caught exception. ", v0_2);
            if (v4_3 == null) {
                return v3_2;
            } else {
                v4_3.close();
                return v3_2;
            }
        } catch (String v0_3) {
            Throwable v3_0 = v0_3;
            if (v4_3 != null) {
                try {
                    v4_3.close();
                } catch (String v0_4) {
                    com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: close cursor caught exception. ", v0_4);
                }
            }
            throw v3_0;
        } catch (String v0_5) {
            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: close cursor caught exception. ", v0_5);
            return v3_2;
        }
        while (v4_3.moveToNext()) {
            String v0_7 = v4_3.getColumnIndex("createTime");
            if (v0_7 < null) {
                v0_7 = v4_3.getColumnIndex("timestr");
            }
            if (v0_7 >= null) {
                String v10 = v4_3.getString(v0_7);
                String v0_10 = v4_3.getColumnIndex("latitude");
                if (v0_10 >= null) {
                    double v6 = v4_3.getDouble(v0_10);
                    String v0_12 = v4_3.getColumnIndex("longitude");
                    if (v0_12 >= null) {
                        String v0_15;
                        double v8 = v4_3.getDouble(v0_12);
                        String v0_14 = v4_3.getColumnIndex("addr");
                        String v5_1 = "";
                        if (v0_14 >= null) {
                            v0_15 = v4_3.getString(v0_14);
                        } else {
                            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid addr col index.");
                            v0_15 = "";
                        }
                        String v11_1;
                        if (!android.text.TextUtils.isEmpty(v0_15)) {
                            v11_1 = v0_15;
                        } else {
                            v11_1 = "no value";
                        }
                        String v0_20;
                        String v0_19 = v4_3.getColumnIndex("locationdescribe");
                        if (v0_19 >= null) {
                            v0_20 = v4_3.getString(v0_19);
                        } else {
                            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid describe col index.");
                            v0_20 = "";
                        }
                        if (android.text.TextUtils.isEmpty(v0_20)) {
                            v0_20 = "no value";
                        }
                        String v13_2 = v4_3.getColumnIndex("poi");
                        if (v13_2 >= null) {
                            v5_1 = v4_3.getString(v13_2);
                        } else {
                            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid poi col index.");
                        }
                        String v13_5;
                        if (!android.text.TextUtils.isEmpty(v5_1)) {
                            v13_5 = v5_1;
                        } else {
                            v13_5 = "no value";
                        }
                        com.yunke.whats4b.bean.Position v15 = new com.yunke.whats4b.bean.Position;
                        v15(v6, v8, v10, v11_1, v0_20, v13_5, 1);
                        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.readPositionVersion7: read position -> ").append(v15.toString()).toString());
                        v3_2.add(v15);
                    } else {
                        com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid longitude col index.");
                    }
                } else {
                    com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid latitude col index.");
                }
            } else {
                com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion7: invalid time str col index.");
            }
        }
        if (v4_3 == null) {
            return v3_2;
        } else {
            v4_3.close();
            return v3_2;
        }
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
        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.onCreate: ");
        this.createAllTablesVersion14(p3);
        this.createAllTablesVersion15(p3);
        return;
    }

    public void onOpen(android.database.sqlite.SQLiteDatabase p1)
    {
        super.onOpen(p1);
        return;
    }

    public void onUpgrade(android.database.sqlite.SQLiteDatabase p4, int p5, int p6)
    {
        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.onUpgrade: oldVersion=").append(p5).append(" newVersion=").append(p6).toString());
        String v0_5 = new StringBuffer();
        v0_5.append("CREATE TABLE IF NOT EXISTS [SnsImg] (");
        v0_5.append("[owner] TEXT NOT NULL, ");
        v0_5.append("[snsId] TEXT , ");
        v0_5.append("[createTime] TEXT , ");
        v0_5.append("[url] TEXT , ");
        v0_5.append("[status] TEXT)");
        p4.execSQL(v0_5.toString());
        if (p5 >= 5) {
            if (p5 == 5) {
                com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.onUpgrade: change old version 5 to 6.");
                p5 = 6;
            }
            while (p5 < p6) {
                switch (p5) {
                    case 6:
                        this.handleUpgradeVersion6To7(p4);
                        break;
                    case 7:
                        this.handleUpgradeVersion7To8(p4);
                        break;
                    case 8:
                        this.handleUpgradeVersion8To9(p4);
                        break;
                    case 9:
                        this.handleUpgradeVersion9To10(p4);
                        break;
                    case 10:
                        this.handleUpgradeVersion10To11(p4);
                        break;
                    case 11:
                    default:
                        break;
                    case 12:
                        this.handleUpgradeVersion12To13(p4);
                        break;
                    case 13:
                        this.handleUpgradeVersion13To14(p4);
                        break;
                }
                p5++;
            }
            this.createAllTablesVersion15(p4);
            return;
        } else {
            com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.onUpgrade: too old version oldVersion=").append(p5).toString());
            this.dropAllTablesBasedOnVersion14(p4);
            this.createAllTablesVersion14(p4);
            return;
        }
    }

    public java.util.ArrayList readPositionVersion5(android.database.sqlite.SQLiteDatabase p16, String p17)
    {
        Throwable v3_1 = new java.util.ArrayList();
        try {
            Exception v4_3 = p16.rawQuery(p17, 0);
        } catch (com.yunke.whats4b.bean.Position v0_13) {
            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion5: caught exception. ", v0_13);
            if (v4_3 == null) {
                return v3_1;
            } else {
                v4_3.close();
                return v3_1;
            }
        } catch (com.yunke.whats4b.bean.Position v0_14) {
            Throwable v3_2 = v0_14;
            if (v4_3 != null) {
                try {
                    v4_3.close();
                } catch (com.yunke.whats4b.bean.Position v0_15) {
                    com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion5: close cursor caught exception. ", v0_15);
                }
            }
            throw v3_2;
        } catch (com.yunke.whats4b.bean.Position v0_16) {
            com.yunke.util.YunkeLog.e("DatabaseHelper", "DatabaseHelper.readPositionVersion5: close cursor caught exception. ", v0_16);
            return v3_1;
        }
        while (v4_3.moveToNext()) {
            com.yunke.whats4b.bean.Position v0_2 = v4_3.getColumnIndex("createTime");
            if (v0_2 < null) {
                v0_2 = v4_3.getColumnIndex("timestr");
            }
            if (v0_2 >= null) {
                String v10 = v4_3.getString(v0_2);
                com.yunke.whats4b.bean.Position v0_5 = v4_3.getColumnIndex("latitude");
                if (v0_5 >= null) {
                    String v6_0 = v4_3.getDouble(v0_5);
                    com.yunke.whats4b.bean.Position v0_7 = v4_3.getColumnIndex("longitude");
                    if (v0_7 >= null) {
                        com.yunke.whats4b.bean.Position v0_8 = new com.yunke.whats4b.bean.Position;
                        v0_8(v6_0, v4_3.getDouble(v0_7), v10, "no value", "no value", "no value", 1);
                        com.yunke.util.YunkeLog.v("DatabaseHelper", new StringBuilder().append("DatabaseHelper.readPositionVersion5: read position -> ").append(v0_8.toString()).toString());
                        v3_1.add(v0_8);
                    } else {
                        com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.readPositionVersion5: invalid col index for longitude");
                    }
                } else {
                    com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.readPositionVersion5: invalid latitude col index for latitude");
                }
            } else {
                com.yunke.util.YunkeLog.v("DatabaseHelper", "DatabaseHelper.readPositionVersion5: invalid time str col index for createTime");
            }
        }
        if (v4_3 == null) {
            return v3_1;
        } else {
            v4_3.close();
            return v3_1;
        }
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
