package com.yunke.whats4b.database;
public class DBManager {
    private static final String TAG = "DBManager";
    private android.database.sqlite.SQLiteDatabase db;
    private com.yunke.whats4b.database.DatabaseHelper helper;
    private android.database.sqlite.SQLiteDatabase mWhatsAppDB;
    private com.yunke.whats4b.database.WhatsAppDatabaseHelper mWhatsAppHelper;
    private Object mWhatsAppWriteLock;
    private Object mWriteLock;

    private DBManager(android.content.Context p2)
    {
        this.helper = 0;
        this.mWhatsAppHelper = 0;
        this.db = 0;
        this.mWhatsAppDB = 0;
        this.mWriteLock = new Object();
        this.mWhatsAppWriteLock = new Object();
        android.database.sqlite.SQLiteDatabase v0_2 = com.yunke.whats4b.database.DatabaseHelper.getInstance(p2);
        this.helper = v0_2;
        this.db = v0_2.getWritableDatabase();
        android.database.sqlite.SQLiteDatabase v2_1 = com.yunke.whats4b.database.WhatsAppDatabaseHelper.getInstance(p2);
        this.mWhatsAppHelper = v2_1;
        this.mWhatsAppDB = v2_1.getWritableDatabase();
        return;
    }

    private void closeCursor(android.database.Cursor p2, String p3)
    {
        if (p2 != null) {
            try {
                p2.close();
            } catch (Exception v2_1) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append(p3).append(" close cursor caught > ").append(v2_1.toString()).toString(), v2_1);
            }
        }
        return;
    }

    private int geWhatsAppFileCount(String p6, String p7)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppFile where uid = \'").append(p6).append("\' and keyId = \'").append(p7).append("\'").toString(), 0);
            int v6_5 = v1_1.getCount();
            this.closeCursor(v1_1, "geWhatsAppFileCount");
            return v6_5;
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("DBManager.geWhatsAppFileCount: caught exception -> ").append(v6_6.toString()).toString(), v6_6);
            this.closeCursor(v1_1, "geWhatsAppFileCount");
            return 0;
        } catch (int v6_8) {
            this.closeCursor(v1_1, "geWhatsAppFileCount");
            throw v6_8;
        }
    }

    private int getHeadDateCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM HeadDate where username = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getHeadDateCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getHeadDateCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public static declared_synchronized com.yunke.whats4b.database.DBManager getInstance(android.content.Context p3)
    {
        try {
            com.yunke.whats4b.database.DBManager$DBManagerHolder.access$000();
        } catch (com.yunke.whats4b.database.DBManager v3_5) {
            throw v3_5;
        }
        if (com.yunke.whats4b.database.DBManager$DBManagerHolder.access$100() == null) {
            if (p3 != null) {
                com.yunke.whats4b.database.DBManager$DBManagerHolder.access$102(new com.yunke.whats4b.database.DBManager(p3));
                return com.yunke.whats4b.database.DBManager$DBManagerHolder.access$100();
            } else {
                com.yunke.util.YunkeLog.e("DBManager", "YunkeUtil.getInstance: invalid context but the db manager is not inited.");
                return 0;
            }
        } else {
            return com.yunke.whats4b.database.DBManager$DBManagerHolder.access$100();
        }
    }

    private int getNewPicCount(String p6, String p7)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppPicture where uid = \'").append(p6).append("\' and keyId = \'").append(p7).append("\'").toString(), 0);
            int v6_5 = v1_1.getCount();
            this.closeCursor(v1_1, "getNewPicCount");
            return v6_5;
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNewPicCount: caught exception -> ").append(v6_6.toString()).toString(), v6_6);
            this.closeCursor(v1_1, "getNewPicCount");
            return 0;
        } catch (int v6_8) {
            this.closeCursor(v1_1, "getNewPicCount");
            throw v6_8;
        }
    }

    private int getNullMessageCount(String p6, String p7, String p8, String p9)
    {
        try {
            android.database.Cursor v1_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM NullMessage where type = \'").append(p6).append("\' and talker = \'").append(p7).append("\' and isSend =\'").append(p8).append("\' and createTime = \'").append(p9).append("\'").toString(), 0);
            int v6_9 = v1_1.getCount();
        } catch (int v6_10) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNullMessageCount: caught exception -> ").append(v6_10.toString()).toString(), v6_10);
            this.closeCursor(v1_1, "getNullMessageCount");
            return 0;
        } catch (int v6_12) {
            this.closeCursor(v1_1, "getNullMessageCount");
            throw v6_12;
        }
        if (v1_1 != null) {
            v1_1.close();
        }
        this.closeCursor(v1_1, "getNullMessageCount");
        return v6_9;
    }

    private java.util.List getNullMessageList()
    {
        Throwable v1_1 = new java.util.ArrayList();
        com.yunke.whats4b.bean.NullMessage v2_2 = 0;
        try {
            int v3_1 = this.db.rawQuery("SELECT * FROM NullMessage", 0);
        } catch (int v3_0) {
            v3_1 = 0;
            com.yunke.whats4b.bean.NullMessage v2_0 = v3_0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNullMessageCount: caught exception -> ").append(v2_0.toString()).toString(), v2_0);
            this.closeCursor(v3_1, "getNullMessageCount");
            return v1_1;
        } catch (Throwable v1_2) {
            this.closeCursor(v2_2, "getNullMessageCount");
            throw v1_2;
        } catch (Throwable v1_2) {
            v2_2 = v3_1;
        }
        if (v3_1 == 0) {
            this.closeCursor(v3_1, "getNullMessageCount");
            return 0;
        }
        try {
            while (v3_1.moveToNext()) {
                com.yunke.whats4b.bean.NullMessage v2_21 = new com.yunke.whats4b.bean.NullMessage;
                v2_21(v3_1.getString(v3_1.getColumnIndex("owner")), v3_1.getString(v3_1.getColumnIndex("msgSvrId")), v3_1.getString(v3_1.getColumnIndex("type")), v3_1.getString(v3_1.getColumnIndex("isSend")), v3_1.getString(v3_1.getColumnIndex("createTime")), v3_1.getString(v3_1.getColumnIndex("talker")), v3_1.getString(v3_1.getColumnIndex("content")), v3_1.getString(v3_1.getColumnIndex("length")), v3_1.getString(v3_1.getColumnIndex("databasePath")));
                v1_1.add(v2_21);
            }
        } catch (com.yunke.whats4b.bean.NullMessage v2_0) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNullMessageCount: caught exception -> ").append(v2_0.toString()).toString(), v2_0);
            this.closeCursor(v3_1, "getNullMessageCount");
            return v1_1;
        }
        this.closeCursor(v3_1, "getNullMessageCount");
        return v1_1;
    }

    private int getSnsImgCount(String p5, String p6, String p7)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM SnsImg where owner = \'").append(p5).append("\' and snsId = \'").append(p6).append("\' and url =\'").append(p7).append("\'").toString(), 0);
            int v5_7 = v0_1.getCount();
        } catch (int v5_8) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getSnsImgCount: caught exception -> ").append(v5_8.toString()).toString(), v5_8);
            this.closeCursor(v0_1, "getSnsImgCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_7;
    }

    private int getWhatsAppVideoCount(String p6, String p7)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppVideo where uid = \'").append(p6).append("\' and keyId = \'").append(p7).append("\'").toString(), 0);
            int v6_5 = v1_1.getCount();
            this.closeCursor(v1_1, "getWhatsAppVideoCount");
            return v6_5;
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("DBManager.getWhatsAppVideoCount: caught exception -> ").append(v6_6.toString()).toString(), v6_6);
            this.closeCursor(v1_1, "getWhatsAppVideoCount");
            return 0;
        } catch (int v6_8) {
            this.closeCursor(v1_1, "getWhatsAppVideoCount");
            throw v6_8;
        }
    }

    private void updateHeadTimeTemp(String p7, String p8)
    {
        try {
            android.content.ContentValues v1_1 = new android.content.ContentValues();
            v1_1.put("time", p8);
            android.database.sqlite.SQLiteDatabase v8_1 = this.db;
            String[] v4_1 = new String[1];
            v4_1[0] = p7;
            v8_1.update("HeadDateTemp", v1_1, "username = ?", v4_1);
            return;
        } catch (Throwable v7_1) {
            throw v7_1;
        }
    }

    public void add(String p5)
    {
        try {
            this.db.execSQL(new StringBuilder().append("INSERT INTO Uin VALUES(null,\'").append(p5).append("\')").toString());
            return;
        } catch (Throwable v5_3) {
            throw v5_3;
        }
    }

    public void addHeadTime(String p5, String p6)
    {
        if (this.getHeadDateCount(p5) > 0) {
            this.updateHeadTime(p5, p6);
        } else {
            try {
                this.db.execSQL(new StringBuilder().append("INSERT INTO HeadDate VALUES(\'").append(p5).append("\',\'").append(p6).append("\')").toString());
            } catch (Throwable v5_6) {
                throw v5_6;
            }
        }
        return;
    }

    public void addPassword(String p5)
    {
        try {
            if (this.getPasswordCount(p5) <= 0) {
                this.db.execSQL(new StringBuilder().append("INSERT INTO Password VALUES(\'").append(p5).append("\')").toString());
            }
        } catch (String v5_4) {
            throw v5_4;
        }
        return;
    }

    public void addSnsImg(String p5, String p6, String p7, String p8)
    {
        if (this.getSnsImgCount(p5, p6, p7) <= 0) {
            try {
                this.db.execSQL(new StringBuilder().append("INSERT INTO SnsImg VALUES(\'").append(p5).append("\',\'").append(p6).append("\',\'").append(p8).append("\',\'").append(p7).append("\',\'0\')").toString());
            } catch (Throwable v5_10) {
                throw v5_10;
            }
        }
        return;
    }

    public void addTime(String p8, String p9)
    {
        if (this.getDateCount(p8) > 0) {
            try {
                String v0_7 = this.queryTime(p8);
                String v1_3 = Long.parseLong(p9);
                String v3_1 = Long.parseLong(v0_7);
                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("addTime nowTime is ").append(v1_3).append(", oldTime is").append(v3_1).toString());
            } catch (Throwable v8_1) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("addTime caught > ").append(v8_1.toString()).toString(), v8_1);
            }
            if (v1_3 > v3_1) {
                this.updateTime(p8, p9);
            }
        } else {
            try {
                this.db.execSQL(new StringBuilder().append("INSERT INTO LastDate VALUES(\'").append(p8).append("\',\'").append(p9).append("\')").toString());
            } catch (Throwable v8_7) {
                throw v8_7;
            }
        }
        return;
    }

    public void checkErrorTime()
    {
        try {
            Throwable v0_1 = new android.content.ContentValues();
            String v1_2 = String.valueOf(System.currentTimeMillis());
            v0_1.put("time", v1_2);
        } catch (Throwable v0_3) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("checkErrorTime caught > ").append(v0_3.toString()).toString(), v0_3);
            return;
        }
        android.database.sqlite.SQLiteDatabase v3_2 = this.mWhatsAppDB;
        String[] v6_1 = new String[1];
        v6_1[0] = v1_2;
        v3_2.update("WhatsAppMessageLastDate", v0_1, "time > ?", v6_1);
        return;
    }

    public void checkWhatsAppFriendTable()
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", "checkWhatsAppFriendTable");
            Exception v1_4 = new StringBuffer();
            v1_4.append("CREATE TABLE IF NOT EXISTS [WhatsAppFriend] (");
            v1_4.append("[whats_app_user_id] TEXT NOT NULL, ");
            v1_4.append("[whats_app_friend_id] TEXT NOT NULL, ");
            v1_4.append("[status] INTEGER , ");
            v1_4.append("[friend_time] LONG , ");
            v1_4.append("[mobile] TEXT , ");
            v1_4.append("[nickname] TEXT , ");
            v1_4.append("[avatar] TEXT , ");
            v1_4.append("[address] TEXT , ");
            v1_4.append("[gender] INTEGER , ");
            v1_4.append("[birthday_date] TEXT , ");
            v1_4.append("[remark] TEXT , ");
            v1_4.append("[other] TEXT , ");
            v1_4.append("[rid] TEXT , ");
            v1_4.append("[follow_status] INTEGER)");
            this.mWhatsAppDB.execSQL(v1_4.toString());
        } catch (Exception v1_3) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("checkWhatsAppFriendTable caught > ").append(v1_3.toString()).toString(), v1_3);
        }
        return;
    }

    public void copyDate()
    {
        java.util.Iterator v0_0 = this.queryAllDateTemp();
        if (v0_0.size() > 0) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                String v1_1 = ((com.yunke.whats4b.bean.DateInfo) v0_1.next());
                this.addTime(v1_1.username, v1_1.time);
            }
            this.deleteDateTemp();
            return;
        } else {
            return;
        }
    }

    public void copyHeadDate()
    {
        java.util.Iterator v0_0 = this.queryAllHeadDateTemp();
        if (v0_0.size() > 0) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                String v1_1 = ((com.yunke.whats4b.bean.DateInfo) v0_1.next());
                this.addHeadTime(v1_1.username, v1_1.time);
            }
            this.deleteHeadDateTemp();
            return;
        } else {
            return;
        }
    }

    public void deleteContacts(String p7, java.util.List p8)
    {
        if ((!android.text.TextUtils.isEmpty(p7)) && ((p8 != 0) && (p8.size() > 0))) {
            try {
                String v1_8 = new StringBuilder();
                v1_8.append("whats_app_user_id = ? AND whats_app_friend_id IN (");
                String v2_1 = p8.size();
                String v3_0 = 0;
                int v4_0 = 0;
            } catch (String v7_5) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("deleteContacts caught > ").append(v7_5.toString()).toString(), v7_5);
                return;
            } catch (String v7_6) {
                throw v7_6;
            }
            while (v4_0 < v2_1) {
                if (v4_0 > 0) {
                    v1_8.append(",");
                }
                v1_8.append("?");
                v4_0++;
            }
            v1_8.append(")");
            int v4_3 = new String[(v2_1 + 1)];
            v4_3[0] = p7;
            while (v3_0 < v2_1) {
                int v5_0 = (v3_0 + 1);
                v4_3[v5_0] = ((String) p8.get(v3_0));
                v3_0 = v5_0;
            }
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("deleteContacts socialAppUserId=").append(p7).append(" deleted size=").append(this.mWhatsAppDB.delete("WhatsAppFriend", v1_8.toString(), v4_3)).toString());
            return;
        } else {
            return;
        }
    }

    public void deleteDateTemp()
    {
        try {
            this.db.delete("DateTemp", 0, 0);
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public void deleteHeadDateTemp()
    {
        try {
            this.db.delete("HeadDateTemp", 0, 0);
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public int getCursorCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Uin where code = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getCursorCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getCursorCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public int getDateCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM LastDate where username = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getDateCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getDateCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public int getDateTempCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM DateTemp where username = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getDateTempCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getDateTempCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public declared_synchronized android.content.ContentValues[] getDeletedContacts(android.content.Context p18, String p19, java.util.List p20)
    {
        try {
            if ((p20 != null) && (p20.size() > 0)) {
                try {
                    int v4_2 = this.mWhatsAppDB;
                    android.content.ContentValues[] v7_0 = new String[1];
                    v7_0[0] = p19;
                    int v4_0 = v4_2.rawQuery("SELECT * FROM WhatsAppFriend WHERE whats_app_user_id = ?", v7_0);
                } catch (String v0_1) {
                    v4_0 = 0;
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getDeletedContacts caught > ").append(v0_1.toString()).toString());
                    this.closeCursor(v4_0, "getDeletedContacts");
                } catch (String v0_5) {
                    int v3_5 = 0;
                    this.closeCursor(v3_5, "getDeletedContacts");
                    throw v0_5;
                } catch (String v0_5) {
                    v3_5 = v4_0;
                }
                if (v4_0 != 0) {
                    try {
                        String v5_1 = v4_0.getCount();
                        com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getDeletedContacts total size is:").append(v5_1).toString());
                    } catch (String v0_1) {
                    }
                    if (v5_1 > null) {
                        android.content.ContentValues[] v7_2 = new android.content.ContentValues[v5_1];
                        int v9_0 = 0;
                        while (v4_0.moveToNext()) {
                            android.content.ContentValues v10_3 = new android.content.ContentValues();
                            Integer v11_2 = v4_0.getString(v4_0.getColumnIndex("whats_app_friend_id"));
                            String v12_2 = v4_0.getString(v4_0.getColumnIndex("avatar"));
                            int v13_2 = v4_0.getInt(v4_0.getColumnIndex("gender"));
                            String v14_3 = String.valueOf(v4_0.getLong(v4_0.getColumnIndex("friend_time")));
                            String v15_2 = v4_0.getString(v4_0.getColumnIndex("nickname"));
                            if ((!android.text.TextUtils.isEmpty(v11_2)) && (!android.text.TextUtils.isEmpty(p19))) {
                                if (!p19.equals(v11_2)) {
                                    if (p20.contains(v11_2)) {
                                        v10_3.put("whats_app_user_id", p19);
                                        v10_3.put("whats_app_friend_id", v11_2);
                                        v10_3.put("avatar", v12_2);
                                        v10_3.put("gender", Integer.valueOf(v13_2));
                                        v10_3.put("friend_time", v14_3);
                                        v10_3.put("status", Integer.valueOf(0));
                                        v10_3.put("nickname", v15_2);
                                        if (v9_0 <= (v5_1 - 1)) {
                                            v7_2[v9_0] = v10_3;
                                        }
                                        v9_0++;
                                    } else {
                                    }
                                } else {
                                }
                            }
                        }
                        this.closeCursor(v4_0, "getDeletedContacts");
                        return v7_2;
                    } else {
                        this.closeCursor(v4_0, "getDeletedContacts");
                        return 0;
                    }
                } else {
                    this.closeCursor(v4_0, "getDeletedContacts");
                    return 0;
                }
            }
        } catch (String v0_9) {
            throw v0_9;
        }
        return 0;
    }

    public int getDir32Count(String p6, int p7)
    {
        try {
            android.database.Cursor v1_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Dir32 where name = \'").append(p6).append("\' and isDuo =").append(p7).toString(), 0);
            int v6_4 = v1_1.getCount();
            this.closeCursor(v1_1, "getDir32Count");
            return v6_4;
        } catch (int v6_5) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getDir32Count: caught exception -> ").append(v6_5.toString()).toString(), v6_5);
            this.closeCursor(v1_1, "getDir32Count");
            return 0;
        } catch (int v6_7) {
            this.closeCursor(v1_1, "getDir32Count");
            throw v6_7;
        }
    }

    public java.util.ArrayList getDir32List(int p7)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        try {
            android.database.Cursor v2_0 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Dir32 where isDuo =").append(p7).toString(), 0);
        } catch (String v7_7) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getDir32List: caught exception -> ").append(v7_7.toString()).toString(), v7_7);
            this.closeCursor(v2_0, "getDir32List");
            return v1_1;
        } catch (String v7_8) {
            this.closeCursor(v2_0, "getDir32List");
            throw v7_8;
        }
        if (v2_0 == null) {
            this.closeCursor(v2_0, "getDir32List");
            return v1_1;
        }
        while (v2_0.moveToNext()) {
            String v7_6 = v2_0.getString(v2_0.getColumnIndex("name"));
            if (!android.text.TextUtils.isEmpty(v7_6)) {
                v1_1.add(v7_6);
            }
        }
        this.closeCursor(v2_0, "getDir32List");
        return v1_1;
    }

    public java.util.List getDir32List(String p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p5)) {
            android.database.Cursor v1_0 = 0;
            try {
                if (!p5.startsWith("/storage/emulated/0")) {
                    if (!p5.startsWith("/storage/emulated/999")) {
                        if (v1_0 == null) {
                            return v0_1;
                        }
                        while (v1_0.moveToNext()) {
                            String v5_7 = v1_0.getString(v1_0.getColumnIndex("name"));
                            if (!android.text.TextUtils.isEmpty(v5_7)) {
                                v0_1.add(v5_7);
                            }
                        }
                    } else {
                        v1_0 = this.db.rawQuery("SELECT * FROM Dir32 where isDuo = 1", 0);
                    }
                } else {
                    v1_0 = this.db.rawQuery("SELECT * FROM Dir32 where isDuo = 0", 0);
                }
            } catch (String v5_8) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getDir32List caught exception -> ").append(v5_8.toString()).toString(), v5_8);
                this.closeCursor(v1_0, "getDir32List");
            }
            return v0_1;
        } else {
            return v0_1;
        }
    }

    public int getHeadDateTempCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM HeadDateTemp where username = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getHeadDateTempCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getHeadDateTempCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public int getNewPicCountByUrl(String p5, String p6)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Picture where owner = \'").append(p5).append("\' and url = \'").append(p6).append("\'").toString(), 0);
            int v5_5 = v0_1.getCount();
        } catch (int v5_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNewPicCountByUrl: caught exception -> ").append(v5_6.toString()).toString(), v5_6);
            this.closeCursor(v0_1, "getNewPicCountByUrl");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_5;
    }

    public com.yunke.whats4b.bean.ImgInfo2_V1 getNewPicFromRecent(android.content.Context p19)
    {
        com.yunke.whats4b.database.DBManager v1_0 = this;
        String v0_0 = p19;
        try {
            int v4_6 = ((System.currentTimeMillis() / 1000) - 889032);
            int v4_3 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Picture where status = \'0\' and reserved1 != \'1\' and bigImgPath = thumbImgPath and createtime > ").append(v4_6).append(" or status = \'0\' and bigImgPath = thumbImgPath and reserved1 = \'1\' and createtime > ").append(v4_6).append(" order by createtime desc").toString(), 0);
            StringBuilder v5_10 = 0;
            try {
                while (v4_3.moveToNext()) {
                    String v16_1;
                    void v6_26 = v4_3.getString(v4_3.getColumnIndex("owner"));
                    String v7_9 = v4_3.getString(v4_3.getColumnIndex("msgSvrId"));
                    String v8_4 = v4_3.getString(v4_3.getColumnIndex("totalLen"));
                    long v9_3 = v4_3.getString(v4_3.getColumnIndex("bigImgPath"));
                    String v10_2 = v4_3.getString(v4_3.getColumnIndex("thumbImgPath"));
                    String v11_2 = v4_3.getString(v4_3.getColumnIndex("createtime"));
                    String v12_2 = v4_3.getString(v4_3.getColumnIndex("msglocalid"));
                    String v13_2 = v4_3.getString(v4_3.getColumnIndex("nettimes"));
                    String v14_2 = v4_3.getString(v4_3.getColumnIndex("reserved1"));
                    String v15_2 = v4_3.getString(v4_3.getColumnIndex("midImgPath"));
                    String v3_0 = v4_3.getString(v4_3.getColumnIndex("url"));
                    try {
                        if (!android.text.TextUtils.isEmpty(v7_9)) {
                            v16_1 = v5_10;
                            if (!"null".equals(v7_9)) {
                                StringBuilder v5_3 = new java.io.File(v3_0);
                                if (!android.text.TextUtils.isEmpty(v3_0)) {
                                    if (v5_3.exists()) {
                                        if (v5_3.isDirectory()) {
                                            v1_0 = this;
                                            v5_10 = v16_1;
                                        }
                                    } else {
                                        com.yunke.whats4b.database.DBManager v1_3;
                                        if (android.os.Build$VERSION.SDK_INT < 30) {
                                            v1_3 = com.yunke.whats4b.util.YunkeUtil.getRealUrl(v3_0, v0_0);
                                        } else {
                                            v1_3 = com.yunke.whats4b.util.YunkeUtil.getRealUrlAndroid11(v3_0, v0_0);
                                        }
                                        v3_0 = v1_3;
                                        v5_3 = new java.io.File(v3_0);
                                        if (!android.text.TextUtils.isEmpty(v3_0)) {
                                            if ((!android.text.TextUtils.isEmpty(v14_2)) && ("1".equals(v14_2))) {
                                                if (v5_3.exists()) {
                                                    if (v5_3.isDirectory()) {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                    com.yunke.whats4b.database.DBManager v1_11 = new com.yunke.whats4b.bean.ImgInfo2_V1();
                                    v1_11.setOwner(v6_26);
                                    v1_11.setStatus("0");
                                    if (android.text.TextUtils.isEmpty(v7_9)) {
                                        v1_11.setMsgSvrId("");
                                    } else {
                                        v1_11.setMsgSvrId(v7_9);
                                    }
                                    v1_11.setOffset("");
                                    if (android.text.TextUtils.isEmpty(v8_4)) {
                                        v1_11.setTotalLen("");
                                    } else {
                                        v1_11.setTotalLen(v8_4);
                                    }
                                    if (android.text.TextUtils.isEmpty(v9_3)) {
                                        v1_11.setBigImgPath("");
                                    } else {
                                        v1_11.setBigImgPath(v9_3);
                                    }
                                    if (android.text.TextUtils.isEmpty(v10_2)) {
                                        v1_11.setThumbImgPath("");
                                    } else {
                                        v1_11.setThumbImgPath(v10_2);
                                    }
                                    if (android.text.TextUtils.isEmpty(v11_2)) {
                                        v1_11.setCreateTime("");
                                    } else {
                                        v1_11.setCreateTime(v11_2);
                                    }
                                    if (android.text.TextUtils.isEmpty(v12_2)) {
                                        v1_11.setMsglocalid("");
                                    } else {
                                        v1_11.setMsglocalid(v12_2);
                                    }
                                    if (android.text.TextUtils.isEmpty(v13_2)) {
                                        v1_11.setNettimes("");
                                    } else {
                                        v1_11.setNettimes(v13_2);
                                    }
                                    if (android.text.TextUtils.isEmpty(v14_2)) {
                                        v1_11.setReserved1("");
                                    } else {
                                        v1_11.setReserved1(v14_2);
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setReserved2("");
                                    } else {
                                        v1_11.setReserved2("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setReserved3("");
                                    } else {
                                        v1_11.setReserved3("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setReserved4("");
                                    } else {
                                        v1_11.setReserved4("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setHashdthumb("");
                                    } else {
                                        v1_11.setHashdthumb("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setIscomplete("");
                                    } else {
                                        v1_11.setIscomplete("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setOrigImgMD5("");
                                    } else {
                                        v1_11.setOrigImgMD5("");
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setcompressType("");
                                    } else {
                                        v1_11.setcompressType("");
                                    }
                                    if (android.text.TextUtils.isEmpty(v15_2)) {
                                        v1_11.setMidImgPath("");
                                    } else {
                                        v1_11.setMidImgPath(v15_2);
                                    }
                                    if (android.text.TextUtils.isEmpty("")) {
                                        v1_11.setForwardType("");
                                    } else {
                                        v1_11.setForwardType("");
                                    }
                                    if (android.text.TextUtils.isEmpty(v3_0)) {
                                        v1_11.setUrl("");
                                    } else {
                                        v1_11.setUrl(v3_0);
                                    }
                                    if (v5_3.exists()) {
                                        void v6_20 = this;
                                        try {
                                            if (!v5_3.isDirectory()) {
                                                if (v5_3.length() < 52428800) {
                                                    this.closeCursor(v4_3, "getNewPicFromRecent");
                                                    return v1_11;
                                                } else {
                                                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("picture exceed max size 52428800, url:").append(v3_0).toString());
                                                }
                                            } else {
                                            }
                                            v0_0 = p19;
                                            v5_10 = v1_11;
                                            v1_0 = this;
                                        } catch (String v0_6) {
                                            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getNewPicFromRecent caught > ").append(v0_6.toString()).toString(), v0_6);
                                            v6_20 = v6_20.closeCursor(v4_3, "getNewPicFromRecent");
                                            return 0;
                                        }
                                    } else {
                                        this.closeCursor(v4_3, "getNewPicFromRecent");
                                        return v1_11;
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            v16_1 = v5_10;
                        }
                    } catch (String v0_6) {
                        v6_20 = this;
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getNewPicFromRecent caught > ").append(v0_6.toString()).toString(), v0_6);
                        v6_20 = v6_20.closeCursor(v4_3, "getNewPicFromRecent");
                        return 0;
                    } catch (String v0_7) {
                        v6_20 = this;
                        String v3_9 = v4_3;
                        v6_20.closeCursor(v3_9, "getNewPicFromRecent");
                        throw v0_7;
                    }
                }
            } catch (String v0_6) {
                v6_20 = v1_0;
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getNewPicFromRecent caught > ").append(v0_6.toString()).toString(), v0_6);
                v6_20 = v6_20.closeCursor(v4_3, "getNewPicFromRecent");
                return 0;
            } catch (String v0_7) {
                v6_20 = v1_0;
            }
            String v16_2 = v5_10;
            v1_0.closeCursor(v4_3, "getNewPicFromRecent");
            return v16_2;
        } catch (String v0_6) {
            v6_20 = this;
            v4_3 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getNewPicFromRecent caught > ").append(v0_6.toString()).toString(), v0_6);
            v6_20 = v6_20.closeCursor(v4_3, "getNewPicFromRecent");
            return 0;
        } catch (String v0_7) {
            v6_20 = this;
            v3_9 = 0;
        } catch (String v0_7) {
        }
    }

    public int getNewQQVoiceCount(String p6, String p7)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppVoice where uid = \'").append(p6).append("\' and fileName = \'").append(p7).append("\'").toString(), 0);
            int v6_5 = v1_1.getCount();
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getNewQQVoiceCount: caught exception -> ").append(v6_6.toString()).toString(), v6_6);
            this.closeCursor(v1_1, "getNewQQVoiceCount");
            return 0;
        } catch (int v6_8) {
            this.closeCursor(v1_1, "getNewQQVoiceCount");
            throw v6_8;
        }
        if (v1_1 != null) {
            v1_1.close();
        }
        this.closeCursor(v1_1, "getNewQQVoiceCount");
        return v6_5;
    }

    public java.util.List getNewVoiceList(android.content.Context p23, android.os.Handler p24)
    {
        void v1_0 = this;
        int v9_18 = "isBackupingDuoAndroidData";
        int v10_0 = "isBackupingMainAndroidData";
        int v11_5 = "getNewVoiceList";
        try {
            int v14_1 = this.db.rawQuery("SELECT * FROM Voice where status = \'0\'", 0);
            try {
                com.yunke.util.YunkeLog.v("DBManager", "weixin upload: DBManager.getNewVoiceList");
                java.util.ArrayList v15_1 = new java.util.ArrayList();
            } catch (Throwable v0_2) {
                v10_0 = v11_5;
                try {
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload DBManager.getNewVoiceList: caught exception -> ").append(v0_2.toString()).toString(), v0_2);
                    v1_0 = v1_0.closeCursor(v14_1, v10_0);
                    return 0;
                } catch (Throwable v0_1) {
                    int v13_0 = v14_1;
                    v1_0.closeCursor(v13_0, v10_0);
                    throw v0_1;
                }
            } catch (Throwable v0_1) {
                v10_0 = v11_5;
                v9_18 = v14_1;
                v13_0 = v9_18;
            }
            while (v14_1.moveToNext()) {
                int v2_45 = v14_1.getString(v14_1.getColumnIndex("owner"));
                boolean v3_14 = v14_1.getString(v14_1.getColumnIndex("filename"));
                boolean v4_7 = v14_1.getString(v14_1.getColumnIndex("username"));
                String v5_5 = v14_1.getString(v14_1.getColumnIndex("msgId"));
                long v6_9 = v14_1.getString(v14_1.getColumnIndex("totalLen"));
                android.os.Handler v7_3 = v14_1.getString(v14_1.getColumnIndex("createTime"));
                int v13_5 = v14_1.getString(v14_1.getColumnIndex("lastModifyTime"));
                String v16 = v10_0;
                int v10_5 = v14_1.getString(v14_1.getColumnIndex("voiceLength"));
                android.os.Handler v8_0 = v14_1.getString(v14_1.getColumnIndex("url"));
                long v17_3 = v9_18;
                v14_1.getString(v14_1.getColumnIndex("status"));
                String vtmp28 = v14_1.getString(v14_1.getColumnIndex("reserved1"));
                if (!android.text.TextUtils.isEmpty(v4_7)) {
                    long v18_0 = vtmp28;
                    int v19_0 = v11_5;
                    int v20 = v14_1;
                    try {
                        if ((android.os.Build$VERSION.SDK_INT >= 30) && ((!android.text.TextUtils.isEmpty(v8_0)) && (v8_0.contains("/Android/data/com.tencent.mm/")))) {
                            int v9_3 = v8_0.replace("/Android/data/com.tencent.mm/", "/yunke/");
                            int v11_2 = new java.io.File(v9_3);
                            if ((v11_2.exists()) && (!v11_2.isDirectory())) {
                                v8_0 = v9_3;
                            }
                        }
                        try {
                            if ((!android.text.TextUtils.isEmpty(v8_0)) && (new java.io.File(v8_0).exists())) {
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("weixin upload: DBManager.getNewVoiceList: filename=").append(v3_14).append(",url=").append(v8_0).toString());
                                void v1_15 = new com.yunke.whats4b.bean.Voice_V1();
                                v1_15.setOwner(v2_45);
                                v1_15.setStatus("0");
                                v1_15.setUsername(v4_7);
                                if (android.text.TextUtils.isEmpty(v3_14)) {
                                    v1_15.setFilename("");
                                } else {
                                    v1_15.setFilename(v3_14);
                                }
                                if (android.text.TextUtils.isEmpty(v5_5)) {
                                    v1_15.setMsgId("");
                                } else {
                                    v1_15.setMsgId(v5_5);
                                }
                                if (android.text.TextUtils.isEmpty(v6_9)) {
                                    v1_15.setTotalLen("");
                                } else {
                                    v1_15.setTotalLen(v6_9);
                                }
                                if (android.text.TextUtils.isEmpty(v7_3)) {
                                    v1_15.setCreateTime("");
                                } else {
                                    v1_15.setCreateTime(v7_3);
                                }
                                if (android.text.TextUtils.isEmpty(v13_5)) {
                                    v1_15.setLastModifyTime("");
                                } else {
                                    v1_15.setLastModifyTime(v13_5);
                                }
                                if (android.text.TextUtils.isEmpty(v10_5)) {
                                    v1_15.setVoiceLength("");
                                } else {
                                    v1_15.setVoiceLength(v10_5);
                                }
                                if (android.text.TextUtils.isEmpty(v8_0)) {
                                    v1_15.setUrl("");
                                } else {
                                    v1_15.setUrl(v8_0);
                                }
                                if (!android.text.TextUtils.isEmpty(v8_0)) {
                                    if ((android.os.Build$VERSION.SDK_INT < 30) || (!v8_0.contains("/Android/data/com.tencent.mm/"))) {
                                        int v2_14 = new java.io.File(v8_0);
                                        if (v2_14.exists()) {
                                            if (v2_14.isDirectory()) {
                                                v1_0 = this;
                                                v10_0 = v16;
                                                v9_18 = v17_3;
                                                v11_5 = v19_0;
                                                v14_1 = v20;
                                            }
                                        } else {
                                        }
                                    }
                                    v15_1.add(v1_15);
                                    if (v15_1.size() >= 20) {
                                        this.closeCursor(v20, v19_0);
                                        return v15_1;
                                    }
                                }
                            } else {
                                void v1_2;
                                if (android.os.Build$VERSION.SDK_INT < 30) {
                                    v1_2 = com.yunke.whats4b.util.YunkeUtil.getRealVoiceUrl(v3_14, p23);
                                    v8_0 = v1_2;
                                } else {
                                    v8_0 = com.yunke.whats4b.util.YunkeUtil.getRealVoiceUrlAndroid11(v3_14, p23);
                                    if ((!android.text.TextUtils.isEmpty(v8_0)) && (v8_0.contains("/Android/data/com.tencent.mm/"))) {
                                        v1_2 = v8_0.replace("/Android/data/com.tencent.mm/", "/yunke/");
                                        int v9_12 = new java.io.File(v1_2);
                                        if ((v9_12.exists()) && (!v9_12.isDirectory())) {
                                        }
                                    }
                                }
                                if (!android.text.TextUtils.isEmpty(v8_0)) {
                                    if (new java.io.File(v8_0).exists()) {
                                    } else {
                                    }
                                }
                                v1_0 = this;
                                v10_0 = v19_0;
                                v9_18 = v20;
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("weixin upload: DBManager.getNewVoiceList: invalid url=").append(v8_0).toString());
                                if (android.os.Build$VERSION.SDK_INT < 30) {
                                    v14_1 = v9_18;
                                    v11_5 = v10_0;
                                    v10_0 = v16;
                                    v9_18 = v17_3;
                                } else {
                                    if (!"1".equals(v18_0)) {
                                        int v19_1 = v17_3;
                                        int v2_27 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(p23, 0, "backUpInfo", "backupMainAndroidData", 0);
                                        boolean v4_2 = v16;
                                        String v5_1 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesBoolean(p23, 0, "backUpInfo", v4_2, 0);
                                        if (((System.currentTimeMillis() - v2_27) < 14400000) || (v5_1 != null)) {
                                        } else {
                                            if (p24 != null) {
                                                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceBoolean(p23, 0, "backUpInfo", v4_2, Boolean.valueOf(1));
                                                p24.sendEmptyMessage(137);
                                            }
                                        }
                                        v14_1 = v9_18;
                                        v11_5 = v10_0;
                                        v9_18 = v19_1;
                                        v10_0 = v4_2;
                                    } else {
                                        int v2_32 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(p23, 0, "backUpInfo", "backupDuoAndroidData", 0);
                                        long v6_6 = v17_3;
                                        boolean v4_4 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesBoolean(p23, 0, "backUpInfo", v6_6, 0);
                                        if (((System.currentTimeMillis() - v2_32) < 14400000) || (v4_4)) {
                                        } else {
                                            if (p24 != null) {
                                                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceBoolean(p23, 0, "backUpInfo", v6_6, Boolean.valueOf(1));
                                                p24.sendEmptyMessage(138);
                                            }
                                        }
                                        v14_1 = v9_18;
                                        v11_5 = v10_0;
                                        v10_0 = v16;
                                        v9_18 = v6_6;
                                    }
                                }
                            }
                            v14_1 = v9_18;
                        } catch (Throwable v0_2) {
                        } catch (Throwable v0_1) {
                        }
                    } catch (Throwable v0_2) {
                        v1_0 = this;
                        v10_0 = v19_0;
                        v14_1 = v20;
                    } catch (Throwable v0_1) {
                        v1_0 = this;
                        v10_0 = v19_0;
                        v13_0 = v20;
                    }
                } else {
                }
            }
            int v10_1 = v11_5;
            int v9_17 = v14_1;
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("weixin upload DBManager.getNewVoiceList: listVoice size=").append(v15_1.size()).toString());
            v1_0.closeCursor(v9_17, v10_1);
            return v15_1;
        } catch (Throwable v0_2) {
            v10_0 = "getNewVoiceList";
            v14_1 = 0;
        } catch (Throwable v0_1) {
            v10_0 = "getNewVoiceList";
            v13_0 = 0;
        }
    }

    public int getPasswordCount(String p5)
    {
        try {
            android.database.Cursor v0_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM Password where pwd = \'").append(p5).append("\'").toString(), 0);
            int v5_3 = v0_1.getCount();
        } catch (int v5_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getPasswordCount: caught exception -> ").append(v5_4.toString()).toString(), v5_4);
            this.closeCursor(v0_1, "getPasswordCount");
            return 0;
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        return v5_3;
    }

    public java.util.List getPasswordList()
    {
        try {
            int v1_1 = this.db.rawQuery("SELECT * FROM Password", 0);
            try {
                Exception v2_4 = new java.util.ArrayList();
            } catch (Exception v2_1) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getPasswordList caught > ").append(v2_1.toString()).toString(), v2_1);
                this.closeCursor(v1_1, "getPasswordList");
                return 0;
            }
            while (v1_1.moveToNext()) {
                v2_4.add(v1_1.getString(v1_1.getColumnIndex("pwd")));
            }
            if (v1_1 != 0) {
                v1_1.close();
            }
            return v2_4;
        } catch (Exception v2_1) {
            v1_1 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getPasswordList caught > ").append(v2_1.toString()).toString(), v2_1);
            this.closeCursor(v1_1, "getPasswordList");
            return 0;
        }
    }

    public com.yunke.whats4b.bean.WeChatReuploadTime getReuploadTime(String p8)
    {
        com.yunke.whats4b.bean.WeChatReuploadTime v1_0 = 0;
        try {
            String v2_0 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM ReuploadTime where wxid = \'").append(p8).append("\'").toString(), 0);
            try {
                if (v2_0.moveToNext()) {
                    String v3_5 = v2_0.getString(v2_0.getColumnIndex("startTime"));
                    String v4_3 = v2_0.getString(v2_0.getColumnIndex("endTime"));
                    int v5_2 = v2_0.getInt(v2_0.getColumnIndex("isForce"));
                    com.yunke.whats4b.bean.WeChatReuploadTime v6_0 = new com.yunke.whats4b.bean.WeChatReuploadTime();
                    try {
                        v6_0.setWxid(p8);
                    } catch (boolean v8_1) {
                        v1_0 = v2_0;
                        com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getReuploadTime caught > ").append(v8_1.toString()).toString(), v8_1);
                        this.closeCursor(v1_0, "getReuploadTime");
                        v1_0 = v6_0;
                        return v1_0;
                    }
                    if (android.text.TextUtils.isEmpty(v3_5)) {
                        v6_0.setStartTime("");
                    } else {
                        v6_0.setStartTime(v3_5);
                    }
                    if (android.text.TextUtils.isEmpty(v4_3)) {
                        v6_0.setEndTime("");
                    } else {
                        v6_0.setEndTime(v4_3);
                    }
                    v6_0.setIsForce(v5_2);
                    v1_0 = v6_0;
                }
            } catch (boolean v8_1) {
                v6_0 = 0;
            } catch (boolean v8_4) {
                v1_0 = v2_0;
                this.closeCursor(v1_0, "getReuploadTime");
                throw v8_4;
            }
            this.closeCursor(v2_0, "getReuploadTime");
            return v1_0;
        } catch (boolean v8_1) {
            v6_0 = 0;
        } catch (boolean v8_4) {
        }
    }

    public java.util.List getReuploadTimeList(String p9)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        try {
            android.database.Cursor v2_0 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM ReuploadTime where wxid = \'").append(p9).append("\'").toString(), 0);
        } catch (boolean v9_3) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getReuploadTimeList caught > ").append(v9_3.toString()).toString(), v9_3);
            this.closeCursor(v2_0, "getReuploadTimeList");
            return v1_1;
        } catch (boolean v9_4) {
            this.closeCursor(v2_0, "getReuploadTimeList");
            throw v9_4;
        }
        if (!v2_0.moveToNext()) {
            this.closeCursor(v2_0, "getReuploadTimeList");
            return v1_1;
        } else {
            String v3_3 = v2_0.getString(v2_0.getColumnIndex("startTime"));
            String v4_5 = v2_0.getString(v2_0.getColumnIndex("endTime"));
            String v5_3 = v2_0.getInt(v2_0.getColumnIndex("isForce"));
            com.yunke.whats4b.bean.WeChatReuploadTime v6_1 = new com.yunke.whats4b.bean.WeChatReuploadTime();
            v6_1.setWxid(p9);
            if (android.text.TextUtils.isEmpty(v3_3)) {
                v6_1.setStartTime("");
            } else {
                v6_1.setStartTime(v3_3);
            }
            if (android.text.TextUtils.isEmpty(v4_5)) {
                v6_1.setEndTime("");
            } else {
                v6_1.setEndTime(v4_5);
            }
            v6_1.setIsForce(v5_3);
            v1_1.add(v6_1);
            this.closeCursor(v2_0, "getReuploadTimeList");
            return v1_1;
        }
    }

    public com.yunke.whats4b.bean.SnsImg getSnsImg(java.util.Map p14)
    {
        int v3 = 0;
        try {
            int v4_0 = this.db.rawQuery("SELECT * FROM SnsImg where status = \'0\'", 0);
            try {
                while (v4_0.moveToNext()) {
                    String v5_3 = v4_0.getString(v4_0.getColumnIndex("owner"));
                    String v6_2 = v4_0.getString(v4_0.getColumnIndex("snsId"));
                    String v7_2 = v4_0.getString(v4_0.getColumnIndex("createTime"));
                    long v8_2 = v4_0.getString(v4_0.getColumnIndex("url"));
                    Object v9_1 = new java.io.File(v8_2);
                    if (!android.text.TextUtils.isEmpty(v8_2)) {
                        if ((android.os.Build$VERSION.SDK_INT < 30) || (!v8_2.contains("/Android/data/com.tencent.mm/"))) {
                            if (v9_1.exists()) {
                                if (v9_1.length() >= 52428800) {
                                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("sns picture exceed max size 52428800, url:").append(v8_2).toString());
                                }
                            } else {
                            }
                        } else {
                            Object v9_5 = v8_2.replace("/Android/data/com.tencent.mm/", "/yunke/");
                            boolean v10_5 = new java.io.File(v9_5);
                            if ((!v10_5.exists()) || (v10_5.isDirectory())) {
                                if ((p14 != null) && (p14.get(v8_2) != null)) {
                                }
                            } else {
                                v8_2 = v9_5;
                            }
                        }
                        com.yunke.whats4b.bean.SnsImg v14_3 = new com.yunke.whats4b.bean.SnsImg();
                        v14_3.setOwner(v5_3);
                        v14_3.setStatus("0");
                        v14_3.setSnsId(v6_2);
                        v14_3.setCreateTime(v7_2);
                        v14_3.setUrl(v8_2);
                        this.closeCursor(v4_0, "getSnsImg");
                        return v14_3;
                    } else {
                    }
                }
            } catch (com.yunke.whats4b.bean.SnsImg v14_4) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getSnsImg: caught exception -> ").append(v14_4.toString()).toString(), v14_4);
                this.closeCursor(v4_0, "getSnsImg");
                return 0;
            }
            this.closeCursor(v4_0, "getSnsImg");
            return 0;
        } catch (com.yunke.whats4b.bean.SnsImg v14_4) {
            v4_0 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getSnsImg: caught exception -> ").append(v14_4.toString()).toString(), v14_4);
            this.closeCursor(v4_0, "getSnsImg");
            return 0;
        } catch (com.yunke.whats4b.bean.SnsImg v14_1) {
            this.closeCursor(v3, "getSnsImg");
            throw v14_1;
        } catch (com.yunke.whats4b.bean.SnsImg v14_1) {
            v3 = v4_0;
        }
    }

    public String getUpdateFileUnuploadByFileNameSql(String p3, String p4, String p5)
    {
        return new StringBuilder().append("UPDATE File SET  status=\'0\',msgInfoId=\'").append(p5).append("\' WHERE owner=\'").append(p3).append("\' AND fileFullPath like \'").append("%/").append(p4).append("\'").toString();
    }

    public int getWechatReuploadTimeCount(String p6, String p7, String p8)
    {
        try {
            android.database.Cursor v1_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM ReuploadTime where wxid = \'").append(p6).append("\' and startTime = \'").append(p7).append("\' and endTime =\'").append(p8).append("\'").toString(), 0);
            int v6_7 = v1_1.getCount();
            this.closeCursor(v1_1, "getWechatReuploadTimeCount");
        } catch (int v6_8) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getWechatReuploadTimeCount caught exception -> ").append(v6_8.toString()).toString(), v6_8);
            this.closeCursor(v1_1, "getWechatReuploadTimeCount");
            v6_7 = 0;
        } catch (int v6_9) {
            this.closeCursor(v1_1, "getWechatReuploadTimeCount");
            throw v6_9;
        }
        return v6_7;
    }

    public android.database.sqlite.SQLiteDatabase getWhatsAppDB()
    {
        return this.mWhatsAppDB;
    }

    public com.yunke.whats4b.bean.WhatsAppFile getWhatsAppFile()
    {
        void v1 = this;
        int v3 = 0;
        try {
            int v4_0 = this.mWhatsAppDB.rawQuery("SELECT * FROM WhatsAppFile where status = \'0\'", 0);
            com.yunke.whats4b.bean.WhatsAppFile v5_1 = 0;
            try {
                while (v4_0.moveToNext()) {
                    boolean v6_15 = v4_0.getString(v4_0.getColumnIndex("uid"));
                    String v7_4 = v4_0.getString(v4_0.getColumnIndex("fileName"));
                    String v8_2 = v4_0.getString(v4_0.getColumnIndex("keyId"));
                    String v9_2 = v4_0.getString(v4_0.getColumnIndex("friendUid"));
                    String v10_2 = v4_0.getString(v4_0.getColumnIndex("key_from_me"));
                    String v11_2 = v4_0.getString(v4_0.getColumnIndex("timestamp"));
                    boolean v12_2 = v4_0.getString(v4_0.getColumnIndex("path"));
                    if (!android.text.TextUtils.isEmpty(v6_15)) {
                        if (!android.text.TextUtils.isEmpty(v12_2)) {
                            if ((!android.text.TextUtils.isEmpty(v12_2)) && (v12_2.contains("Android/media/com.whatsapp.w4b/"))) {
                                boolean v13_5 = v12_2.replace("Android/media/com.whatsapp.w4b/", "");
                                boolean v15_1 = new java.io.File(v13_5);
                                if ((v15_1.exists()) && (!v15_1.isDirectory())) {
                                    v12_2 = v13_5;
                                }
                            }
                            if (!android.text.TextUtils.isEmpty(v12_2)) {
                                boolean v13_11 = new StringBuilder().append("Android/media/com.whatsapp.w4b/WhatsApp Business/").append(v12_2).toString();
                                boolean v15_5 = new java.io.File(v13_11);
                                if ((v15_5.exists()) && (!v15_5.isDirectory())) {
                                    v12_2 = v13_11;
                                }
                            }
                            if (new java.io.File(v12_2).exists()) {
                                v5_1 = new com.yunke.whats4b.bean.WhatsAppFile();
                                v5_1.setUid(v6_15);
                                v5_1.setStatus("0");
                                if (android.text.TextUtils.isEmpty(v7_4)) {
                                    v5_1.setFileName("");
                                } else {
                                    v5_1.setFileName(v7_4);
                                }
                                if (android.text.TextUtils.isEmpty(v8_2)) {
                                    v5_1.setKeyId("");
                                } else {
                                    v5_1.setKeyId(v8_2);
                                }
                                if (android.text.TextUtils.isEmpty(v9_2)) {
                                    v5_1.setFriendUid("");
                                } else {
                                    v5_1.setFriendUid(v9_2);
                                }
                                if (android.text.TextUtils.isEmpty(v10_2)) {
                                    v5_1.setKey_from_me("");
                                } else {
                                    v5_1.setKey_from_me(v10_2);
                                }
                                if (android.text.TextUtils.isEmpty(v11_2)) {
                                    v5_1.setTimestamp("");
                                } else {
                                    v5_1.setTimestamp(v11_2);
                                }
                                if (android.text.TextUtils.isEmpty(v12_2)) {
                                    v5_1.setPath("");
                                } else {
                                    v5_1.setPath(v12_2);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                }
            } catch (Throwable v0_1) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFile caught > ").append(v0_1.toString()).toString(), v0_1);
                v1 = this.closeCursor(v4_0, "getWhatsAppFile");
                return 0;
            }
            this.closeCursor(v4_0, "getWhatsAppFile");
            return v5_1;
        } catch (Throwable v0_1) {
            v4_0 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFile caught > ").append(v0_1.toString()).toString(), v0_1);
            v1 = this.closeCursor(v4_0, "getWhatsAppFile");
            return 0;
        } catch (Throwable v0_2) {
            v1.closeCursor(v3, "getWhatsAppFile");
            throw v0_2;
        } catch (Throwable v0_2) {
            v3 = v4_0;
        }
    }

    public java.util.Set getWhatsAppFriendIdNicknames(String p8)
    {
        try {
            Exception v2_3 = this.mWhatsAppDB;
            String v4_5 = new String[1];
            v4_5[0] = p8;
            int v8_2 = v2_3.rawQuery("SELECT * FROM WhatsAppFriend WHERE whats_app_user_id = ?", v4_5);
        } catch (Exception v2_0) {
            v8_2 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFriendIdNicknames caught > ").append(v2_0.toString()).toString(), v2_0);
            this.closeCursor(v8_2, "getWhatsAppFriendIdNicknames");
            return 0;
        } catch (int v8_1) {
            Throwable v1_1 = v8_1;
            v8_2 = 0;
            this.closeCursor(v8_2, "getWhatsAppFriendIdNicknames");
            throw v1_1;
        } catch (Throwable v1_1) {
        }
        if (v8_2 != 0) {
            try {
                Exception v2_2 = new java.util.HashSet();
            } catch (Exception v2_0) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFriendIdNicknames caught > ").append(v2_0.toString()).toString(), v2_0);
                this.closeCursor(v8_2, "getWhatsAppFriendIdNicknames");
                return 0;
            }
            while (v8_2.moveToNext()) {
                String v3_3 = v8_2.getString(v8_2.getColumnIndex("whats_app_friend_id"));
                if (!android.text.TextUtils.isEmpty(v3_3)) {
                    String v4_3 = v8_2.getString(v8_2.getColumnIndex("nickname"));
                    if (!android.text.TextUtils.isEmpty(v4_3)) {
                        v2_2.add(new StringBuilder().append(v3_3).append(v4_3).toString());
                    } else {
                        v2_2.add(v3_3);
                    }
                } else {
                }
            }
            this.closeCursor(v8_2, "getWhatsAppFriendIdNicknames");
            return v2_2;
        } else {
            this.closeCursor(v8_2, "getWhatsAppFriendIdNicknames");
            return 0;
        }
    }

    public java.util.Set getWhatsAppFriendIds(String p8)
    {
        try {
            Exception v2_3 = this.mWhatsAppDB;
            boolean v4_7 = new String[1];
            v4_7[0] = p8;
            int v8_2 = v2_3.rawQuery("SELECT * FROM WhatsAppFriend WHERE whats_app_user_id = ?", v4_7);
        } catch (Exception v2_0) {
            v8_2 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFriendIds caught > ").append(v2_0.toString()).toString(), v2_0);
            this.closeCursor(v8_2, "getWhatsAppFriendIds");
            return 0;
        } catch (int v8_1) {
            Throwable v1_1 = v8_1;
            v8_2 = 0;
            this.closeCursor(v8_2, "getWhatsAppFriendIds");
            throw v1_1;
        } catch (Throwable v1_1) {
        }
        if (v8_2 != 0) {
            try {
                Exception v2_2 = new java.util.HashSet();
            } catch (Exception v2_0) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppFriendIds caught > ").append(v2_0.toString()).toString(), v2_0);
                this.closeCursor(v8_2, "getWhatsAppFriendIds");
                return 0;
            }
            while (v8_2.moveToNext()) {
                String v3_3 = v8_2.getString(v8_2.getColumnIndex("whats_app_friend_id"));
                if (!android.text.TextUtils.isEmpty(v3_3)) {
                    v2_2.add(v3_3);
                } else {
                }
            }
            this.closeCursor(v8_2, "getWhatsAppFriendIds");
            return v2_2;
        } else {
            this.closeCursor(v8_2, "getWhatsAppFriendIds");
            return 0;
        }
    }

    public com.yunke.whats4b.bean.WhatsAppHead getWhatsAppHead(String p8)
    {
        int v1 = 0;
        try {
            int v2_0 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppHead where uid = \'").append(p8).append("\'").toString(), 0);
        } catch (Throwable v8_2) {
            v2_0 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getWhatsAppHead: caught exception -> ").append(v8_2.toString()).toString(), v8_2);
            this.closeCursor(v2_0, "getWhatsAppHead");
            return 0;
        } catch (Throwable v8_1) {
            this.closeCursor(v1, "getWhatsAppHead");
            throw v8_1;
        } catch (Throwable v8_1) {
            v1 = v2_0;
        }
        if (v2_0 != 0) {
            try {
                if (!v2_0.moveToNext()) {
                    this.closeCursor(v2_0, "getWhatsAppHead");
                    return 0;
                } else {
                    int v5_3;
                    long v3_5 = v2_0.getLong(v2_0.getColumnIndex("headTime"));
                    if (v2_0.getInt(v2_0.getColumnIndex("headUpload")) != 0) {
                        v5_3 = 1;
                    } else {
                        v5_3 = 0;
                    }
                    com.yunke.whats4b.bean.WhatsAppHead v6_1 = new com.yunke.whats4b.bean.WhatsAppHead(p8, v3_5, v5_3);
                    this.closeCursor(v2_0, "getWhatsAppHead");
                    return v6_1;
                }
            } catch (Throwable v8_2) {
            }
        } else {
            this.closeCursor(v2_0, "getWhatsAppHead");
            return 0;
        }
    }

    public int getWhatsAppHeadCount(String p6)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppHead where uid = \'").append(p6).append("\'").toString(), 0);
            int v6_3 = v1_1.getCount();
            this.closeCursor(v1_1, "getWhatsAppHeadCount");
            return v6_3;
        } catch (int v6_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getWhatsAppHeadCount: caught exception -> ").append(v6_4.toString()).toString(), v6_4);
            this.closeCursor(v1_1, "getWhatsAppHeadCount");
            return 0;
        } catch (int v6_6) {
            this.closeCursor(v1_1, "getWhatsAppHeadCount");
            throw v6_6;
        }
    }

    public java.util.List getWhatsAppHeadList()
    {
        try {
            Exception v2_1 = this.mWhatsAppDB.rawQuery("SELECT * FROM WhatsAppHead where headUpload = 0", 0);
        } catch (Exception v2_0) {
            Throwable v3_0 = 0;
            int v1_2 = v2_0;
            v2_1 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.getWhatsAppHeadList: caught exception -> ").append(v1_2.toString()).toString(), v1_2);
            this.closeCursor(v2_1, "getWhatsAppHeadList");
            return v3_0;
        } catch (Exception v2_3) {
            v2_1 = 0;
            int v1_1 = v2_3;
            this.closeCursor(v2_1, "getWhatsAppHeadList");
            throw v1_1;
        } catch (int v1_1) {
        }
        if (v2_1 != null) {
            try {
                v3_0 = new java.util.ArrayList();
                try {
                    while (v2_1.moveToNext()) {
                        int v1_6 = v2_1.getString(v2_1.getColumnIndex("uid"));
                        int v4_3 = v2_1.getLong(v2_1.getColumnIndex("headTime"));
                        v2_1.getInt(v2_1.getColumnIndex("headUpload"));
                        v3_0.add(new com.yunke.whats4b.bean.WhatsAppHead(v1_6, v4_3, 0));
                        if (v3_0.size() >= 500) {
                            this.closeCursor(v2_1, "getWhatsAppHeadList");
                            return v3_0;
                        }
                    }
                } catch (int v1_2) {
                }
            } catch (Throwable v3_2) {
                v3_0 = 0;
                v1_2 = v3_2;
            }
        } else {
            this.closeCursor(v2_1, "getWhatsAppHeadList");
            return 0;
        }
    }

    public int getWhatsAppMessageTimeCount(String p7)
    {
        int v2 = 0;
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppMessageLastDate where uid = \'").append(p7).append("\'").toString(), 0);
        } catch (int v7_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getDouYinMessageTimeCount caught exception -> ").append(v7_4.toString()).toString(), v7_4);
            this.closeCursor(v1_1, "getDouYinMessageTimeCount");
            return v2;
        } catch (int v7_5) {
            this.closeCursor(v1_1, "getDouYinMessageTimeCount");
            throw v7_5;
        }
        if (v1_1 == null) {
            this.closeCursor(v1_1, "getDouYinMessageTimeCount");
            return v2;
        } else {
            v2 = v1_1.getCount();
            this.closeCursor(v1_1, "getDouYinMessageTimeCount");
            return v2;
        }
    }

    public declared_synchronized com.yunke.whats4b.bean.WhatsAppPicture getWhatsAppPicture(android.content.Context p22, android.database.sqlite.SQLiteDatabase p23)
    {
        String v2_0 = 0;
        try {
            if ((p23 == null) || (!p23.isOpen())) {
                try {
                    if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                        android.database.sqlite.SQLiteDatabase v3_8 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("databases/msgstore.db").toString();
                        String v4_6 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH).append("databases/msgstore.db").toString();
                        android.database.sqlite.SQLiteDatabase v3_9 = android.database.sqlite.SQLiteDatabase.openDatabase(v3_8, 0, 1);
                        try {
                            boolean v6_45 = this.mWhatsAppDB.rawQuery("SELECT * FROM WhatsAppPicture where status = \'0\'", 0);
                            try {
                                String v7_3 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppFileTag(p22);
                            } catch (Exception v0_7) {
                                String v2_41 = v0_7;
                                try {
                                    com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppPicture caught > ").append(v2_41.toString()).toString(), v2_41);
                                } catch (Exception v0_12) {
                                    String v4_7 = v0_12;
                                    v2_0 = v6_45;
                                    this.closeCursor(v2_0, "getWhatsAppPicture");
                                    if (v3_9 != null) {
                                        v3_9.close();
                                    }
                                    throw v4_7;
                                }
                                this.closeCursor(v6_45, "getWhatsAppPicture");
                                if (v3_9 != null) {
                                    v3_9.close();
                                }
                                return 0;
                            } catch (Exception v0_10) {
                                android.database.Cursor v5_39 = v6_45;
                                v4_7 = v0_10;
                                v2_0 = v5_39;
                            }
                            while (v6_45.moveToNext()) {
                                String v8_2 = v6_45.getString(v6_45.getColumnIndex("uid"));
                                String v9_2 = v6_45.getString(v6_45.getColumnIndex("fileName"));
                                String v10_2 = v6_45.getString(v6_45.getColumnIndex("keyId"));
                                String v11_2 = v6_45.getString(v6_45.getColumnIndex("friendUid"));
                                android.database.Cursor v12_2 = v6_45.getString(v6_45.getColumnIndex("key_from_me"));
                                StringBuilder v13_2 = v6_45.getString(v6_45.getColumnIndex("timestamp"));
                                String v14_2 = v6_45.getString(v6_45.getColumnIndex("picturePath"));
                                int v15_2 = v6_45.getInt(v6_45.getColumnIndex("width"));
                                android.database.Cursor v5_2 = v6_45.getInt(v6_45.getColumnIndex("height"));
                                String v22_1 = v12_2;
                                String v23_1 = v13_2;
                                android.database.Cursor v16 = v6_45;
                                try {
                                    long v17 = v6_45.getLong(v6_45.getColumnIndex("length"));
                                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppPicture fileName:").append(v9_2).append(",picturePath:").append(v14_2).toString());
                                } catch (Exception v0_11) {
                                    v2_41 = v0_11;
                                    v6_45 = v16;
                                } catch (Exception v0_10) {
                                    v5_39 = v16;
                                }
                                if (!android.text.TextUtils.isEmpty(v8_2)) {
                                    String v2_5 = "";
                                    try {
                                        if ((!android.text.TextUtils.isEmpty(v14_2)) || (android.text.TextUtils.isEmpty(v9_2))) {
                                            if ((!new java.io.File(v14_2).exists()) && (!v14_2.startsWith(v7_3))) {
                                                v2_5 = new StringBuilder().append("select * from message_media where enc_file_hash = \'").append(v14_2).append("\'").toString();
                                            }
                                        } else {
                                            v2_5 = new StringBuilder().append("select * from message_media where media_name = \'").append(v9_2).append("\'").toString();
                                        }
                                        if (android.text.TextUtils.isEmpty(v9_2)) {
                                            v9_2 = new StringBuilder().append(v8_2).append("_").append(v10_2).append(".jpg").toString();
                                        }
                                        int v20;
                                        if (android.text.TextUtils.isEmpty(v2_5)) {
                                            v20 = v5_2;
                                        } else {
                                            try {
                                                String v19;
                                                android.database.Cursor v12_6 = v3_9.rawQuery(v2_5, 0);
                                                try {
                                                    if ((v12_6 == null) || (!v12_6.moveToNext())) {
                                                        v20 = v5_2;
                                                        v19 = v14_2;
                                                        v14_2 = v19;
                                                    } else {
                                                        boolean v6_29 = v12_6.getString(v12_6.getColumnIndex("file_path"));
                                                        if (android.text.TextUtils.isEmpty(v6_29)) {
                                                        } else {
                                                            v19 = v14_2;
                                                            try {
                                                                v20 = v5_2;
                                                                try {
                                                                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppPicture1 filePath:").append(v6_29).toString());
                                                                    android.database.Cursor v5_12 = new StringBuilder().append(v7_3).append(v6_29).toString();
                                                                    boolean v6_31 = new java.io.File(v5_12);
                                                                } catch (Exception v0_2) {
                                                                    android.database.Cursor v5_3 = v0_2;
                                                                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getWhatsAppPicture caught > ").append(v5_3.toString()).toString(), v5_3);
                                                                    if (v12_6 != null) {
                                                                        v12_6.close();
                                                                    }
                                                                    v14_2 = v19;
                                                                }
                                                                if ((!v6_31.exists()) || (v6_31.isDirectory())) {
                                                                } else {
                                                                    v14_2 = v5_12;
                                                                }
                                                            } catch (Exception v0_2) {
                                                                v20 = v5_2;
                                                            }
                                                        }
                                                    }
                                                    if (v12_6 == null) {
                                                        try {
                                                            if ((v3_9 == null) || (!v3_9.isOpen())) {
                                                                v3_9 = android.database.sqlite.SQLiteDatabase.openDatabase(v4_6, 0, 1);
                                                                v12_6 = v3_9.rawQuery(v2_5, 0);
                                                                if ((v12_6 != null) && (v12_6.moveToNext())) {
                                                                    String v2_20 = v12_6.getString(v12_6.getColumnIndex("file_path"));
                                                                    if (!android.text.TextUtils.isEmpty(v2_20)) {
                                                                        com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppPicture1 filePath1:").append(v2_20).toString());
                                                                        String v2_22 = new StringBuilder().append(v7_3).append(v2_20).toString();
                                                                        android.database.Cursor v5_24 = new java.io.File(v2_22);
                                                                        if ((v5_24.exists()) && (!v5_24.isDirectory())) {
                                                                            v14_2 = v2_22;
                                                                        }
                                                                    }
                                                                }
                                                                if (v12_6 == null) {
                                                                    if ((!android.text.TextUtils.isEmpty(v14_2)) && (v14_2.contains("Android/media/com.whatsapp.w4b/"))) {
                                                                        String v2_29 = v14_2.replace("Android/media/com.whatsapp.w4b/", "");
                                                                        android.database.Cursor v5_30 = new java.io.File(v2_29);
                                                                        if ((v5_30.exists()) && (!v5_30.isDirectory())) {
                                                                            v14_2 = v2_29;
                                                                        }
                                                                    }
                                                                    if (!android.text.TextUtils.isEmpty(v14_2)) {
                                                                        String v2_35 = new StringBuilder().append("Android/media/com.whatsapp.w4b/WhatsApp Business/").append(v14_2).toString();
                                                                        android.database.Cursor v5_34 = new java.io.File(v2_35);
                                                                        if ((v5_34.exists()) && (!v5_34.isDirectory())) {
                                                                            v14_2 = v2_35;
                                                                        }
                                                                    }
                                                                    String v2_37 = new java.io.File(v14_2);
                                                                    if (v2_37.exists()) {
                                                                        if (!v2_37.isDirectory()) {
                                                                            String v2_40 = new com.yunke.whats4b.bean.WhatsAppPicture();
                                                                            v2_40.setUid(v8_2);
                                                                            v2_40.setStatus("0");
                                                                            if (android.text.TextUtils.isEmpty(v9_2)) {
                                                                                v2_40.setFileName("");
                                                                            } else {
                                                                                v2_40.setFileName(v9_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v10_2)) {
                                                                                v2_40.setKeyId("");
                                                                            } else {
                                                                                v2_40.setKeyId(v10_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v11_2)) {
                                                                                v2_40.setFriendUid("");
                                                                            } else {
                                                                                v2_40.setFriendUid(v11_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v22_1)) {
                                                                                v2_40.setKey_from_me("");
                                                                            } else {
                                                                                v2_40.setKey_from_me(v22_1);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v23_1)) {
                                                                                v2_40.setTimestamp("");
                                                                            } else {
                                                                                v2_40.setTimestamp(v23_1);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v14_2)) {
                                                                                v2_40.setPicturePath("");
                                                                            } else {
                                                                                v2_40.setPicturePath(v14_2);
                                                                            }
                                                                            v2_40.setWidth(v15_2);
                                                                            v2_40.setHeight(v20);
                                                                            v2_40.setLength(v17);
                                                                            this.closeCursor(v16, "getWhatsAppPicture");
                                                                            if (v3_9 != null) {
                                                                                v3_9.close();
                                                                            }
                                                                            return v2_40;
                                                                        } else {
                                                                        }
                                                                    }
                                                                    v6_45 = v16;
                                                                    android.database.Cursor v5 = 1;
                                                                }
                                                            } else {
                                                                v3_9.close();
                                                            }
                                                            v12_6.close();
                                                        } catch (Exception v0_4) {
                                                            String v2_23 = v0_4;
                                                            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getWhatsAppPicture caught > ").append(v2_23.toString()).toString(), v2_23);
                                                            if (v12_6 == null) {
                                                            }
                                                        } catch (Exception v0_5) {
                                                            String v2_24 = v0_5;
                                                            if (v12_6 != null) {
                                                                v12_6.close();
                                                            }
                                                            throw v2_24;
                                                        }
                                                    } else {
                                                        v12_6.close();
                                                    }
                                                } catch (Exception v0_2) {
                                                    v20 = v5_2;
                                                    v19 = v14_2;
                                                }
                                            } catch (Exception v0_1) {
                                                v20 = v5_2;
                                                v19 = v14_2;
                                                v5_3 = v0_1;
                                                v12_6 = 0;
                                            } catch (Exception v0_0) {
                                                String v2_16 = v0_0;
                                                v12_6 = 0;
                                                if (v12_6 != null) {
                                                    v12_6.close();
                                                }
                                                throw v2_16;
                                            }
                                        }
                                    } catch (Exception v0_9) {
                                        v2_41 = v0_9;
                                        v6_45 = v16;
                                    } catch (Exception v0_8) {
                                        v4_7 = v0_8;
                                        v2_0 = v16;
                                    }
                                } else {
                                    v6_45 = v16;
                                }
                            }
                            this.closeCursor(v6_45, "getWhatsAppPicture");
                            if (v3_9 != null) {
                                v3_9.close();
                            }
                            return 0;
                        } catch (Exception v0_15) {
                        } catch (Exception v0_14) {
                            v4_7 = v0_14;
                            v2_0 = 0;
                        }
                    } else {
                        if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                            v3_8 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("msgstore.db").toString();
                            v4_6 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH).append("msgstore.db").toString();
                        } else {
                        }
                    }
                } catch (Exception v0_15) {
                    v3_9 = p23;
                } catch (Exception v0_14) {
                    v3_9 = p23;
                }
                v2_41 = v0_15;
                v6_45 = 0;
            } else {
                p23.close();
            }
        } catch (Exception v0_7) {
            v3_9 = p23;
            v6_45 = 0;
        } catch (Exception v0_6) {
            v3_9 = p23;
            v4_7 = v0_6;
        } catch (Exception v0_13) {
            throw v0_13;
        }
        return 0;
    }

    public com.yunke.whats4b.bean.WhatsAppVideo getWhatsAppVideo(android.content.Context p19)
    {
        void v1 = this;
        boolean v0_0 = "Android/media/com.whatsapp.w4b/";
        try {
            int v5_0 = this.mWhatsAppDB.rawQuery("SELECT * FROM WhatsAppVideo where status = \'0\'", 0);
            com.yunke.whats4b.bean.WhatsAppVideo v6_1 = 0;
            try {
                while (v5_0.moveToNext()) {
                    Throwable v16;
                    String v7_3 = v5_0.getString(v5_0.getColumnIndex("uid"));
                    String v8_2 = v5_0.getString(v5_0.getColumnIndex("fileName"));
                    String v9_2 = v5_0.getString(v5_0.getColumnIndex("keyId"));
                    String v10_2 = v5_0.getString(v5_0.getColumnIndex("friendUid"));
                    String v11_2 = v5_0.getString(v5_0.getColumnIndex("key_from_me"));
                    String v12_2 = v5_0.getString(v5_0.getColumnIndex("timestamp"));
                    String v13_2 = v5_0.getString(v5_0.getColumnIndex("picturePath"));
                    boolean v14_0 = v5_0.getString(v5_0.getColumnIndex("videoPath"));
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVideo videoPath1:").append(v14_0).toString());
                    if (!android.text.TextUtils.isEmpty(v7_3)) {
                        if (!android.text.TextUtils.isEmpty(v14_0)) {
                            if ((android.text.TextUtils.isEmpty(v14_0)) || (!v14_0.contains(v0_0))) {
                                v16 = v0_0;
                            } else {
                                String v4_21 = v14_0.replace(v0_0, "");
                                v16 = v0_0;
                                boolean v0_28 = new java.io.File(v4_21);
                                if ((v0_28.exists()) && (!v0_28.isDirectory())) {
                                    v14_0 = v4_21;
                                }
                            }
                            if (!android.text.TextUtils.isEmpty(v14_0)) {
                                boolean v0_4 = new StringBuilder().append("Android/media/com.whatsapp.w4b/WhatsApp Business/").append(v14_0).toString();
                                String v4_2 = new java.io.File(v0_4);
                                if ((v4_2.exists()) && (!v4_2.isDirectory())) {
                                    v14_0 = v0_4;
                                }
                            }
                            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVideo videoPath2:").append(v14_0).toString());
                            if (new java.io.File(v14_0).exists()) {
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVideo videoPath3:").append(v14_0).toString());
                                v6_1 = new com.yunke.whats4b.bean.WhatsAppVideo();
                                v6_1.setUid(v7_3);
                                v6_1.setStatus("0");
                                if (android.text.TextUtils.isEmpty(v8_2)) {
                                    v6_1.setFileName("");
                                } else {
                                    v6_1.setFileName(v8_2);
                                }
                                if (android.text.TextUtils.isEmpty(v9_2)) {
                                    v6_1.setKeyId("");
                                } else {
                                    v6_1.setKeyId(v9_2);
                                }
                                if (android.text.TextUtils.isEmpty(v10_2)) {
                                    v6_1.setFriendUid("");
                                } else {
                                    v6_1.setFriendUid(v10_2);
                                }
                                if (android.text.TextUtils.isEmpty(v11_2)) {
                                    v6_1.setKey_from_me("");
                                } else {
                                    v6_1.setKey_from_me(v11_2);
                                }
                                if (android.text.TextUtils.isEmpty(v12_2)) {
                                    v6_1.setTimestamp("");
                                } else {
                                    v6_1.setTimestamp(v12_2);
                                }
                                if (android.text.TextUtils.isEmpty(v14_0)) {
                                    v6_1.setVideoPath("");
                                } else {
                                    v6_1.setVideoPath(v14_0);
                                }
                                if (android.text.TextUtils.isEmpty(v13_2)) {
                                    v6_1.setPicturePath("");
                                } else {
                                    v6_1.setPicturePath(v13_2);
                                }
                            }
                        } else {
                            v16 = v0_0;
                        }
                    }
                    v0_0 = v16;
                }
            } catch (boolean v0_7) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppVideo caught > ").append(v0_7.toString()).toString(), v0_7);
                v1 = this.closeCursor(v5_0, "getWhatsAppVideo");
                return 0;
            }
            this.closeCursor(v5_0, "getWhatsAppVideo");
            return v6_1;
        } catch (boolean v0_7) {
            v5_0 = 0;
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppVideo caught > ").append(v0_7.toString()).toString(), v0_7);
            v1 = this.closeCursor(v5_0, "getWhatsAppVideo");
            return 0;
        } catch (boolean v0_1) {
            String v4_3 = 0;
            v1.closeCursor(v4_3, "getWhatsAppVideo");
            throw v0_1;
        } catch (boolean v0_1) {
            v4_3 = v5_0;
        }
    }

    public declared_synchronized java.util.List getWhatsAppVoiceList(android.content.Context p19, android.database.sqlite.SQLiteDatabase p20)
    {
        String v2_0 = 0;
        try {
            if ((p20 == null) || (!p20.isOpen())) {
                try {
                    if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                        android.database.sqlite.SQLiteDatabase v3_8 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("databases/msgstore.db").toString();
                        String v4_6 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH).append("databases/msgstore.db").toString();
                        android.database.sqlite.SQLiteDatabase v3_9 = android.database.sqlite.SQLiteDatabase.openDatabase(v3_8, 0, 1);
                        try {
                            android.database.Cursor v6_9 = this.mWhatsAppDB.rawQuery("SELECT * FROM WhatsAppVoice where status = \'0\'", 0);
                            try {
                                boolean v7_21 = new java.util.ArrayList();
                                String v8 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppFileTag(p19);
                            } catch (Exception v0_8) {
                                String v2_48 = v0_8;
                                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("getWhatsAppVoiceList caught > ").append(v2_48.toString()).toString(), v2_48);
                                this.closeCursor(v6_9, "getWhatsAppVoiceList");
                                if (v3_9 != null) {
                                    v3_9.close();
                                }
                                return 0;
                            }
                            while (v6_9.moveToNext()) {
                                String v9_1 = v6_9.getString(v6_9.getColumnIndex("uid"));
                                String v10_2 = v6_9.getString(v6_9.getColumnIndex("fileName"));
                                String v11_2 = v6_9.getString(v6_9.getColumnIndex("keyId"));
                                String v12_2 = v6_9.getString(v6_9.getColumnIndex("friendUid"));
                                String v13_2 = v6_9.getString(v6_9.getColumnIndex("key_from_me"));
                                StringBuilder v14_2 = v6_9.getString(v6_9.getColumnIndex("timestamp"));
                                String v15_2 = v6_9.getString(v6_9.getColumnIndex("path"));
                                android.database.Cursor v20_1 = v6_9;
                                try {
                                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVoiceList fileName:").append(v10_2).append(",path:").append(v15_2).toString());
                                } catch (Exception v0_8) {
                                    v6_9 = v20_1;
                                } catch (Exception v0_9) {
                                    v6_9 = v20_1;
                                    String v4_8 = v0_9;
                                    v2_0 = v6_9;
                                    this.closeCursor(v2_0, "getWhatsAppVoiceList");
                                    if (v3_9 != null) {
                                        v3_9.close();
                                    }
                                    throw v4_8;
                                }
                                if (!android.text.TextUtils.isEmpty(v9_1)) {
                                    String v2_9 = "";
                                    try {
                                        if ((!android.text.TextUtils.isEmpty(v15_2)) || (android.text.TextUtils.isEmpty(v10_2))) {
                                            if ((!new java.io.File(v15_2).exists()) && (!v15_2.startsWith(v8))) {
                                                v2_9 = new StringBuilder().append("select * from message_media where enc_file_hash = \'").append(v15_2).append("\'").toString();
                                            }
                                        } else {
                                            v2_9 = new StringBuilder().append("select * from message_media where media_name = \'").append(v10_2).append("\'").toString();
                                        }
                                        if (android.text.TextUtils.isEmpty(v10_2)) {
                                            v10_2 = new StringBuilder().append(v9_1).append("_").append(v11_2).append(".opus").toString();
                                        }
                                        String v16;
                                        String v17;
                                        if (android.text.TextUtils.isEmpty(v2_9)) {
                                            v16 = v7_21;
                                            v17 = v14_2;
                                        } else {
                                            try {
                                                String v19_1;
                                                android.database.Cursor v6_4 = v3_9.rawQuery(v2_9, 0);
                                                try {
                                                    if ((v6_4 == null) || (!v6_4.moveToNext())) {
                                                        v16 = v7_21;
                                                        v17 = v14_2;
                                                        v19_1 = v15_2;
                                                        v15_2 = v19_1;
                                                    } else {
                                                        String v5_24 = v6_4.getString(v6_4.getColumnIndex("file_path"));
                                                        v19_1 = v15_2;
                                                        try {
                                                            v16 = v7_21;
                                                            try {
                                                                v17 = v14_2;
                                                                try {
                                                                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVoiceList1 filePath:").append(v5_24).toString());
                                                                } catch (Exception v0_2) {
                                                                    String v5_20 = v6_4;
                                                                    android.database.Cursor v6_5 = v0_2;
                                                                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getWhatsAppVoiceList caught > ").append(v6_5.toString()).toString(), v6_5);
                                                                    if (v5_20 != null) {
                                                                        v5_20.close();
                                                                    }
                                                                    v15_2 = v19_1;
                                                                    v6_4 = v5_20;
                                                                }
                                                                if (android.text.TextUtils.isEmpty(v5_24)) {
                                                                } else {
                                                                    String v5_26 = new StringBuilder().append(v8).append(v5_24).toString();
                                                                    boolean v7_10 = new java.io.File(v5_26);
                                                                    if ((!v7_10.exists()) || (v7_10.isDirectory())) {
                                                                    } else {
                                                                        v15_2 = v5_26;
                                                                    }
                                                                }
                                                            } catch (Exception v0_2) {
                                                                v17 = v14_2;
                                                            }
                                                        } catch (Exception v0_2) {
                                                            v16 = v7_21;
                                                        }
                                                    }
                                                    if (v6_4 == null) {
                                                        try {
                                                            if ((v3_9 == null) || (!v3_9.isOpen())) {
                                                                v3_9 = android.database.sqlite.SQLiteDatabase.openDatabase(v4_6, 0, 1);
                                                                v6_4 = v3_9.rawQuery(v2_9, 0);
                                                                if ((v6_4 != null) && (v6_4.moveToNext())) {
                                                                    String v2_24 = v6_4.getString(v6_4.getColumnIndex("file_path"));
                                                                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVoiceList1 filePath1:").append(v2_24).toString());
                                                                    if (!android.text.TextUtils.isEmpty(v2_24)) {
                                                                        String v2_26 = new StringBuilder().append(v8).append(v2_24).toString();
                                                                        String v5_39 = new java.io.File(v2_26);
                                                                        if ((v5_39.exists()) && (!v5_39.isDirectory())) {
                                                                            v15_2 = v2_26;
                                                                        }
                                                                    }
                                                                }
                                                                if (v6_4 == null) {
                                                                    if ((!android.text.TextUtils.isEmpty(v15_2)) && (v15_2.contains("Android/media/com.whatsapp.w4b/"))) {
                                                                        String v2_33 = v15_2.replace("Android/media/com.whatsapp.w4b/", "");
                                                                        String v5_45 = new java.io.File(v2_33);
                                                                        if ((v5_45.exists()) && (!v5_45.isDirectory())) {
                                                                            v15_2 = v2_33;
                                                                        }
                                                                    }
                                                                    if (!android.text.TextUtils.isEmpty(v15_2)) {
                                                                        String v2_39 = new StringBuilder().append("Android/media/com.whatsapp.w4b/WhatsApp Business/").append(v15_2).toString();
                                                                        String v5_49 = new java.io.File(v2_39);
                                                                        if ((v5_49.exists()) && (!v5_49.isDirectory())) {
                                                                            v15_2 = v2_39;
                                                                        }
                                                                    }
                                                                    String v5_71;
                                                                    String v2_41 = new java.io.File(v15_2);
                                                                    if (!v2_41.exists()) {
                                                                        v6_9 = v20_1;
                                                                        v5_71 = v16;
                                                                    } else {
                                                                        if (!v2_41.isDirectory()) {
                                                                            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("getWhatsAppVoiceList path1:").append(v15_2).toString());
                                                                            String v2_45 = new com.yunke.whats4b.bean.WhatsAppVoice();
                                                                            v2_45.setUid(v9_1);
                                                                            v2_45.setStatus("0");
                                                                            if (android.text.TextUtils.isEmpty(v10_2)) {
                                                                                v2_45.setFileName("");
                                                                            } else {
                                                                                v2_45.setFileName(v10_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v11_2)) {
                                                                                v2_45.setKeyId("");
                                                                            } else {
                                                                                v2_45.setKeyId(v11_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v12_2)) {
                                                                                v2_45.setFriendUid("");
                                                                            } else {
                                                                                v2_45.setFriendUid(v12_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v13_2)) {
                                                                                v2_45.setKey_from_me("");
                                                                            } else {
                                                                                v2_45.setKey_from_me(v13_2);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v17)) {
                                                                                v2_45.setTimestamp("");
                                                                            } else {
                                                                                v2_45.setTimestamp(v17);
                                                                            }
                                                                            if (android.text.TextUtils.isEmpty(v15_2)) {
                                                                                v2_45.setPath("");
                                                                            } else {
                                                                                v2_45.setPath(v15_2);
                                                                            }
                                                                            v5_71 = v16;
                                                                            v5_71.add(v2_45);
                                                                            if (v5_71.size() < 20) {
                                                                                v6_9 = v20_1;
                                                                            } else {
                                                                                this.closeCursor(v20_1, "getWhatsAppVoiceList");
                                                                                if (v3_9 != null) {
                                                                                    v3_9.close();
                                                                                }
                                                                                return v5_71;
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                    v7_21 = v5_71;
                                                                    String v5 = 1;
                                                                }
                                                            } else {
                                                                v3_9.close();
                                                            }
                                                            v6_4.close();
                                                        } catch (Exception v0_5) {
                                                            String v2_27 = v0_5;
                                                            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("getWhatsAppVoiceList caught > ").append(v2_27.toString()).toString(), v2_27);
                                                            if (v6_4 == null) {
                                                            }
                                                        } catch (Exception v0_6) {
                                                            String v2_28 = v0_6;
                                                            if (v6_4 != null) {
                                                                v6_4.close();
                                                            }
                                                            throw v2_28;
                                                        }
                                                    } else {
                                                        v6_4.close();
                                                    }
                                                } catch (Exception v0_2) {
                                                    v16 = v7_21;
                                                    v17 = v14_2;
                                                    v19_1 = v15_2;
                                                } catch (Exception v0_3) {
                                                    String v2_20 = v0_3;
                                                    v5_20 = v6_4;
                                                    if (v5_20 != null) {
                                                        v5_20.close();
                                                    }
                                                    throw v2_20;
                                                }
                                            } catch (Exception v0_1) {
                                                v16 = v7_21;
                                                v17 = v14_2;
                                                v19_1 = v15_2;
                                                v6_5 = v0_1;
                                                v5_20 = 0;
                                            } catch (Exception v0_0) {
                                                v2_20 = v0_0;
                                                v5_20 = 0;
                                            }
                                        }
                                    } catch (Exception v0_7) {
                                        v2_0 = v20_1;
                                        v4_8 = v0_7;
                                    }
                                } else {
                                    v6_9 = v20_1;
                                }
                            }
                            String v5_81 = v7_21;
                            this.closeCursor(v6_9, "getWhatsAppVoiceList");
                            if (v3_9 != null) {
                                v3_9.close();
                            }
                            return v5_81;
                        } catch (Exception v0_12) {
                        } catch (Exception v0_11) {
                            v4_8 = v0_11;
                            v2_0 = 0;
                        }
                    } else {
                        if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                            v3_8 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("msgstore.db").toString();
                            v4_6 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH).append("msgstore.db").toString();
                        } else {
                        }
                    }
                } catch (Exception v0_12) {
                    v3_9 = p20;
                } catch (Exception v0_11) {
                    v3_9 = p20;
                }
                v2_48 = v0_12;
                v6_9 = 0;
            } else {
                p20.close();
            }
        } catch (Exception v0_8) {
            v3_9 = p20;
            v6_9 = 0;
        } catch (Exception v0_7) {
            v3_9 = p20;
        } catch (Exception v0_9) {
        } catch (Exception v0_10) {
            throw v0_10;
        }
    }

    public boolean insertYunkeLogPathOld(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            try {
            } catch (Throwable v6_6) {
                com.yunke.util.YunkeLog.e("DBManager", "insertYunkeLogPathOld caught > ", v6_6);
                return 0;
            }
            this.db.execSQL(new StringBuilder().append("INSERT INTO YunkeLogPathOld VALUES(\'").append(p6).append("\')").toString());
            return 1;
        } else {
            return 0;
        }
    }

    public boolean isListContainsKey(String p3, java.util.List p4)
    {
        if ((p4 != null) && (p4.size() > 0)) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                if (((String) v4_1.next()).equals(p3)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public java.util.List queryAllDateTemp()
    {
        try {
            Exception v1_1 = new java.util.ArrayList();
            int v2_1 = this.db.rawQuery("SELECT * FROM DateTemp", 0);
            try {
                while (v2_1.moveToNext()) {
                    com.yunke.whats4b.bean.DateInfo v3_2 = new com.yunke.whats4b.bean.DateInfo();
                    v3_2.username = v2_1.getString(v2_1.getColumnIndex("username"));
                    v3_2.time = v2_1.getString(v2_1.getColumnIndex("time"));
                    v1_1.add(v3_2);
                }
            } catch (Exception v1_2) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryAllDateTemp: caught exception -> ").append(v1_2.toString()).toString(), v1_2);
                this.closeCursor(v2_1, "queryAllDateTemp");
                return 0;
            }
            if (v2_1 != 0) {
                v2_1.close();
            }
            return v1_1;
        } catch (Exception v1_2) {
            v2_1 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryAllDateTemp: caught exception -> ").append(v1_2.toString()).toString(), v1_2);
            this.closeCursor(v2_1, "queryAllDateTemp");
            return 0;
        }
    }

    public java.util.List queryAllHeadDateTemp()
    {
        try {
            Exception v1_1 = new java.util.ArrayList();
            int v2_1 = this.db.rawQuery("SELECT * FROM HeadDateTemp", 0);
            try {
                while (v2_1.moveToNext()) {
                    com.yunke.whats4b.bean.DateInfo v3_2 = new com.yunke.whats4b.bean.DateInfo();
                    v3_2.username = v2_1.getString(v2_1.getColumnIndex("username"));
                    v3_2.time = v2_1.getString(v2_1.getColumnIndex("time"));
                    v1_1.add(v3_2);
                }
            } catch (Exception v1_2) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryAllHeadDateTemp: caught exception -> ").append(v1_2.toString()).toString(), v1_2);
                this.closeCursor(v2_1, "queryAllHeadDateTemp");
                return 0;
            }
            if (v2_1 != 0) {
                v2_1.close();
            }
            return v1_1;
        } catch (Exception v1_2) {
            v2_1 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryAllHeadDateTemp: caught exception -> ").append(v1_2.toString()).toString(), v1_2);
            this.closeCursor(v2_1, "queryAllHeadDateTemp");
            return 0;
        }
    }

    public String queryHeadTimeTemp(String p6)
    {
        try {
            String v6_4;
            android.database.Cursor v1_1 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM HeadDateTemp where username = \'").append(p6).append("\'").toString(), 0);
        } catch (String v6_7) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryHeadTimeTemp: caught exception -> ").append(v6_7.toString()).toString(), v6_7);
            this.closeCursor(v1_1, "queryHeadTimeTemp");
            return "";
        }
        if (!v1_1.moveToNext()) {
            v6_4 = "";
        } else {
            v6_4 = v1_1.getString(v1_1.getColumnIndex("time"));
        }
        if (v1_1 != null) {
            v1_1.close();
        }
        return v6_4;
    }

    public android.database.Cursor queryTheCursor()
    {
        return this.db.rawQuery("SELECT * FROM Uin", 0);
    }

    public String queryTime(String p5)
    {
        try {
            int v5_3 = this.db.rawQuery(new StringBuilder().append("SELECT * FROM LastDate where username = \'").append(p5).append("\'").toString(), 0);
            try {
                String v1_2 = "";
            } catch (String v1_1) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryTime: caught exception -> ").append(v1_1.toString()).toString(), v1_1);
                this.closeCursor(v5_3, "queryTime");
                return 0;
            }
            if (v5_3.moveToNext()) {
                v1_2 = v5_3.getString(v5_3.getColumnIndex("time"));
            }
            if (v5_3 != 0) {
                v5_3.close();
            }
            return v1_2;
        } catch (String v1_1) {
            v5_3 = 0;
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("weixin upload: DBManager.queryTime: caught exception -> ").append(v1_1.toString()).toString(), v1_1);
            this.closeCursor(v5_3, "queryTime");
            return 0;
        }
    }

    public long queryWhatsAppMessageTime(String p6)
    {
        try {
            android.database.Cursor v1_1 = this.mWhatsAppDB.rawQuery(new StringBuilder().append("SELECT * FROM WhatsAppMessageLastDate where uid = \'").append(p6).append("\'").toString(), 0);
            long v2_0 = 0;
        } catch (int v6_6) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("queryWhatsAppMessageTime caught exception -> ").append(v6_6.toString()).toString(), v6_6);
            this.closeCursor(v1_1, "queryWhatsAppMessageTime");
            return -1;
        } catch (int v6_7) {
            this.closeCursor(v1_1, "queryWhatsAppMessageTime");
            throw v6_7;
        }
        if (v1_1.moveToNext()) {
            v2_0 = v1_1.getLong(v1_1.getColumnIndex("time"));
        }
        this.closeCursor(v1_1, "queryWhatsAppMessageTime");
        return v2_0;
    }

    public void updateHeadTime(String p7, String p8)
    {
        android.content.ContentValues v0_1 = new android.content.ContentValues();
        v0_1.put("time", p8);
        try {
            android.database.sqlite.SQLiteDatabase v1_1 = this.db;
            String[] v4_1 = new String[1];
            v4_1[0] = p7;
            v1_1.update("HeadDate", v0_1, "username = ?", v4_1);
            return;
        } catch (Throwable v7_1) {
            throw v7_1;
        }
    }

    public void updateTime(String p7, String p8)
    {
        android.content.ContentValues v0_1 = new android.content.ContentValues();
        v0_1.put("time", p8);
        try {
            android.database.sqlite.SQLiteDatabase v1_1 = this.db;
            String[] v4_1 = new String[1];
            v4_1[0] = p7;
            v1_1.update("LastDate", v0_1, "username = ?", v4_1);
            return;
        } catch (Throwable v7_1) {
            throw v7_1;
        }
    }

    public void updateTimeTemp(String p7, String p8)
    {
        android.content.ContentValues v0_1 = new android.content.ContentValues();
        v0_1.put("time", p8);
        try {
            android.database.sqlite.SQLiteDatabase v1_1 = this.db;
            String[] v4_1 = new String[1];
            v4_1[0] = p7;
            v1_1.update("DateTemp", v0_1, "username = ?", v4_1);
            return;
        } catch (Throwable v7_1) {
            throw v7_1;
        }
    }

    public void updateWhatsAppFileBatch(java.util.ArrayList p12)
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch start");
        } catch (android.database.sqlite.SQLiteDatabase v12_9) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppFileBatch caught > ").append(v12_9.toString()).toString(), v12_9);
            return;
        }
        if (p12 != null) {
            if (p12.size() > 0) {
                try {
                    String v1_27;
                    java.util.Collections.sort(p12, new com.yunke.whats4b.database.DBManager$4(this));
                    this.mWhatsAppDB.beginTransaction();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppFileBatch list size is ").append(p12.size()).toString());
                } catch (android.database.sqlite.SQLiteDatabase v12_5) {
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppFileBatch caught > ").append(v12_5.toString()).toString(), v12_5);
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch finish");
                    android.database.sqlite.SQLiteDatabase v12_4 = this.mWhatsAppDB;
                    v12_4.endTransaction();
                    return;
                } catch (android.database.sqlite.SQLiteDatabase v12_6) {
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch finish");
                    this.mWhatsAppDB.endTransaction();
                    throw v12_6;
                }
                if (p12.size() != 1) {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppFile WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppFile) p12.get(0)).getUid()).append("\' and timestamp <= \'").append(((com.yunke.whats4b.bean.WhatsAppFile) p12.get((p12.size() - 1))).getTimestamp()).append("\' and timestamp >= \'").append(((com.yunke.whats4b.bean.WhatsAppFile) p12.get(0)).getTimestamp()).append("\'").toString();
                } else {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppFile WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppFile) p12.get(0)).getUid()).append("\' and keyId = \'").append(((com.yunke.whats4b.bean.WhatsAppFile) p12.get(0)).getKeyId()).append("\'").toString();
                }
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch delete start");
                this.mWhatsAppDB.execSQL(v1_27);
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch delete end");
                android.database.sqlite.SQLiteDatabase v12_1 = com.yunke.whats4b.util.YunkeUtil.splitWhatsAppFileList(p12, 500);
                if ((v12_1 != null) && (v12_1.size() > 0)) {
                    String v1_5 = v12_1.size();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppFileBatch insert group size is ").append(v1_5).toString());
                    int v2_3 = 0;
                    while (v2_3 < v1_5) {
                        String v4_6 = ((java.util.List) v12_1.get(v2_3));
                        if (v4_6 != null) {
                            if (v4_6.size() > 0) {
                                String v5_3 = new StringBuilder("");
                                String v4_7 = v4_6.iterator();
                                int v6_1 = 0;
                                while (v4_7.hasNext()) {
                                    String v7_5 = ((com.yunke.whats4b.bean.WhatsAppFile) v4_7.next());
                                    if (v6_1 != 0) {
                                        v5_3.append(new StringBuilder().append(",(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\', \'").append(v7_5.getPath()).append("\', ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    } else {
                                        v5_3.append(new StringBuilder().append("INSERT INTO WhatsAppFile VALUES(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\', \'").append(v7_5.getPath()).append("\', ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    }
                                    v6_1++;
                                }
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppFileBatch insert group start index :").append(v2_3).toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppFileBatch sql:").append(v5_3.toString()).toString());
                                this.mWhatsAppDB.execSQL(v5_3.toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppFileBatch insert group end index :").append(v2_3).toString());
                            } else {
                            }
                        }
                        v2_3++;
                    }
                }
                this.mWhatsAppDB.setTransactionSuccessful();
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppFileBatch finish");
                v12_4 = this.mWhatsAppDB;
            } else {
            }
        }
        return;
    }

    public void updateWhatsAppHead(String p7, long p8)
    {
        try {
            android.content.ContentValues v0_0 = this.getWhatsAppHead(p7);
        } catch (Throwable v7_8) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppHead caught > ").append(v7_8.toString()).toString(), v7_8);
            return;
        }
        if (v0_0 != null) {
            if (p8 <= v0_0.getHeadTime()) {
                return;
            } else {
                android.content.ContentValues v0_4 = new android.content.ContentValues();
                v0_4.put("headTime", String.valueOf(p8));
                v0_4.put("headUpload", Integer.valueOf(0));
                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppHead update uid:").append(p7).append(", headTime:").append(p8).toString());
                android.database.sqlite.SQLiteDatabase v8_3 = this.mWhatsAppDB;
                String[] v4_6 = new String[1];
                v4_6[0] = p7;
                v8_3.update("WhatsAppHead", v0_4, "uid = ?", v4_6);
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppHead insert uid:").append(p7).append(", headTime:").append(p8).toString());
            this.mWhatsAppDB.execSQL(new StringBuilder().append("INSERT INTO WhatsAppHead VALUES(\'").append(p7).append("\',").append(p8).append(", 0)").toString());
            return;
        }
    }

    public void updateWhatsAppHead(java.util.List p5)
    {
        if ((p5 != null) && (p5.size() > 0)) {
            java.util.Iterator v5_2 = p5.iterator();
            while (v5_2.hasNext()) {
                com.yunke.whats4b.bean.WhatsAppFriend v0_1 = ((com.yunke.whats4b.bean.WhatsAppFriend) v5_2.next());
                if (!android.text.TextUtils.isEmpty(v0_1.getUid())) {
                    this.updateWhatsAppHead(v0_1.getUid(), v0_1.getHeadTime());
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("DBManager", "updateWhatsAppHead listFriends is null");
            return;
        }
    }

    public void updateWhatsAppHeadUploadState(String p8)
    {
        android.content.ContentValues v0_1 = new android.content.ContentValues();
        v0_1.put("headUpload", Integer.valueOf(1));
        try {
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppHeadUploadState update uid:").append(p8).toString());
            android.database.sqlite.SQLiteDatabase v3_0 = this.mWhatsAppDB;
            String[] v2_0 = new String[1];
            v2_0[0] = p8;
            v3_0.update("WhatsAppHead", v0_1, "uid = ? and headUpload = 0", v2_0);
            return;
        } catch (Throwable v8_1) {
            throw v8_1;
        }
    }

    public void updateWhatsAppMessageTime(String p10, long p11)
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppMessageTime uid:").append(p10).append(", updateTime:").append(p11).toString());
        } catch (Throwable v10_4) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateQQMessageTime caught > ").append(v10_4.toString()).toString(), v10_4);
            return;
        }
        if (this.getWhatsAppMessageTimeCount(p10) > 0) {
            android.content.ContentValues v0_4 = this.queryWhatsAppMessageTime(p10);
            com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateDouYinMessageTime nowTime is ").append(p11).append(", oldTime is").append(v0_4).toString());
            if (((v0_4 / 1000) <= (System.currentTimeMillis() / 1000)) || ((v0_4 / 1000) <= (p11 / 1000))) {
                if ((p11 <= v0_4) || (v0_4 < 0)) {
                    return;
                } else {
                    android.content.ContentValues v0_7 = new android.content.ContentValues();
                    v0_7.put("time", String.valueOf(p11));
                    android.database.sqlite.SQLiteDatabase v12_5 = this.mWhatsAppDB;
                    String[] v3_7 = new String[1];
                    v3_7[0] = p10;
                    v12_5.update("WhatsAppMessageLastDate", v0_7, "uid = ?", v3_7);
                    return;
                }
            } else {
                android.content.ContentValues v0_9 = new android.content.ContentValues();
                v0_9.put("time", String.valueOf(p11));
                android.database.sqlite.SQLiteDatabase v12_6 = this.mWhatsAppDB;
                String[] v3_8 = new String[1];
                v3_8[0] = p10;
                v12_6.update("WhatsAppMessageLastDate", v0_9, "uid = ?", v3_8);
                return;
            }
        } else {
            this.mWhatsAppDB.execSQL(new StringBuilder().append("INSERT INTO WhatsAppMessageLastDate VALUES(\'").append(p10).append("\',").append(p11).append(")").toString());
            return;
        }
    }

    public void updateWhatsAppPictureBatch(java.util.ArrayList p12)
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch start");
        } catch (android.database.sqlite.SQLiteDatabase v12_9) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch caught > ").append(v12_9.toString()).toString(), v12_9);
            return;
        }
        if (p12 != null) {
            if (p12.size() > 0) {
                try {
                    String v1_27;
                    java.util.Collections.sort(p12, new com.yunke.whats4b.database.DBManager$2(this));
                    this.mWhatsAppDB.beginTransaction();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch list size is ").append(p12.size()).toString());
                } catch (android.database.sqlite.SQLiteDatabase v12_5) {
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch caught > ").append(v12_5.toString()).toString(), v12_5);
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch finish");
                    android.database.sqlite.SQLiteDatabase v12_4 = this.mWhatsAppDB;
                    v12_4.endTransaction();
                    return;
                } catch (android.database.sqlite.SQLiteDatabase v12_6) {
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch finish");
                    this.mWhatsAppDB.endTransaction();
                    throw v12_6;
                }
                if (p12.size() != 1) {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppPicture WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppPicture) p12.get(0)).getUid()).append("\' and timestamp <= \'").append(((com.yunke.whats4b.bean.WhatsAppPicture) p12.get((p12.size() - 1))).getTimestamp()).append("\' and timestamp >= \'").append(((com.yunke.whats4b.bean.WhatsAppPicture) p12.get(0)).getTimestamp()).append("\'").toString();
                } else {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppPicture WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppPicture) p12.get(0)).getUid()).append("\' and keyId = \'").append(((com.yunke.whats4b.bean.WhatsAppPicture) p12.get(0)).getKeyId()).append("\'").toString();
                }
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch delete start");
                this.mWhatsAppDB.execSQL(v1_27);
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch delete end");
                android.database.sqlite.SQLiteDatabase v12_1 = com.yunke.whats4b.util.YunkeUtil.splitWhatsAppPictureList(p12, 500);
                if ((v12_1 != null) && (v12_1.size() > 0)) {
                    String v1_5 = v12_1.size();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch insert group size is ").append(v1_5).toString());
                    int v2_3 = 0;
                    while (v2_3 < v1_5) {
                        String v4_6 = ((java.util.List) v12_1.get(v2_3));
                        if (v4_6 != null) {
                            if (v4_6.size() > 0) {
                                String v5_3 = new StringBuilder("");
                                String v4_7 = v4_6.iterator();
                                int v6_1 = 0;
                                while (v4_7.hasNext()) {
                                    String v7_5 = ((com.yunke.whats4b.bean.WhatsAppPicture) v4_7.next());
                                    if (v6_1 != 0) {
                                        v5_3.append(new StringBuilder().append(",(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\',\'").append(v7_5.getPicturePath()).append("\', ").append(v7_5.getWidth()).append(", ").append(v7_5.getHeight()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    } else {
                                        v5_3.append(new StringBuilder().append("INSERT INTO WhatsAppPicture VALUES(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\',\'").append(v7_5.getPicturePath()).append("\', ").append(v7_5.getWidth()).append(", ").append(v7_5.getHeight()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    }
                                    v6_1++;
                                }
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch insert group start index :").append(v2_3).toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch sql:").append(v5_3.toString()).toString());
                                this.mWhatsAppDB.execSQL(v5_3.toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppPictureBatch insert group end index :").append(v2_3).toString());
                            } else {
                            }
                        }
                        v2_3++;
                    }
                }
                this.mWhatsAppDB.setTransactionSuccessful();
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppPictureBatch finish");
                v12_4 = this.mWhatsAppDB;
            } else {
            }
        }
        return;
    }

    public void updateWhatsAppVideoBatch(java.util.ArrayList p12)
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch start");
        } catch (android.database.sqlite.SQLiteDatabase v12_9) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch caught > ").append(v12_9.toString()).toString(), v12_9);
            return;
        }
        if (p12 != null) {
            if (p12.size() > 0) {
                try {
                    String v1_27;
                    java.util.Collections.sort(p12, new com.yunke.whats4b.database.DBManager$3(this));
                    this.mWhatsAppDB.beginTransaction();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch list size is ").append(p12.size()).toString());
                } catch (android.database.sqlite.SQLiteDatabase v12_5) {
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch caught > ").append(v12_5.toString()).toString(), v12_5);
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch finish");
                    android.database.sqlite.SQLiteDatabase v12_4 = this.mWhatsAppDB;
                    v12_4.endTransaction();
                    return;
                } catch (android.database.sqlite.SQLiteDatabase v12_6) {
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch finish");
                    this.mWhatsAppDB.endTransaction();
                    throw v12_6;
                }
                if (p12.size() != 1) {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppVideo WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppVideo) p12.get(0)).getUid()).append("\' and timestamp <= \'").append(((com.yunke.whats4b.bean.WhatsAppVideo) p12.get((p12.size() - 1))).getTimestamp()).append("\' and timestamp >= \'").append(((com.yunke.whats4b.bean.WhatsAppVideo) p12.get(0)).getTimestamp()).append("\'").toString();
                } else {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppVideo WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppVideo) p12.get(0)).getUid()).append("\' and keyId = \'").append(((com.yunke.whats4b.bean.WhatsAppVideo) p12.get(0)).getKeyId()).append("\'").toString();
                }
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch delete start");
                this.mWhatsAppDB.execSQL(v1_27);
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch delete end");
                android.database.sqlite.SQLiteDatabase v12_1 = com.yunke.whats4b.util.YunkeUtil.splitWhatsAppVideoList(p12, 500);
                if ((v12_1 != null) && (v12_1.size() > 0)) {
                    String v1_5 = v12_1.size();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch insert group size is ").append(v1_5).toString());
                    int v2_3 = 0;
                    while (v2_3 < v1_5) {
                        String v4_6 = ((java.util.List) v12_1.get(v2_3));
                        if (v4_6 != null) {
                            if (v4_6.size() > 0) {
                                String v5_3 = new StringBuilder("");
                                String v4_7 = v4_6.iterator();
                                int v6_1 = 0;
                                while (v4_7.hasNext()) {
                                    String v7_5 = ((com.yunke.whats4b.bean.WhatsAppVideo) v4_7.next());
                                    if (v6_1 != 0) {
                                        v5_3.append(new StringBuilder().append(",(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\', \'\', \'").append(v7_5.getVideoPath()).append("\', ").append(v7_5.getDuration()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    } else {
                                        v5_3.append(new StringBuilder().append("INSERT INTO WhatsAppVideo VALUES(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\', \'\', \'").append(v7_5.getVideoPath()).append("\', ").append(v7_5.getDuration()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    }
                                    v6_1++;
                                }
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch insert group start index :").append(v2_3).toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch sql:").append(v5_3.toString()).toString());
                                this.mWhatsAppDB.execSQL(v5_3.toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVideoBatch insert group end index :").append(v2_3).toString());
                            } else {
                            }
                        }
                        v2_3++;
                    }
                }
                this.mWhatsAppDB.setTransactionSuccessful();
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVideoBatch finish");
                v12_4 = this.mWhatsAppDB;
            } else {
            }
        }
        return;
    }

    public void updateWhatsAppVoiceBatch(java.util.ArrayList p12)
    {
        try {
            com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch start");
        } catch (android.database.sqlite.SQLiteDatabase v12_9) {
            com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch caught > ").append(v12_9.toString()).toString(), v12_9);
            return;
        }
        if (p12 != null) {
            if (p12.size() > 0) {
                try {
                    String v1_27;
                    java.util.Collections.sort(p12, new com.yunke.whats4b.database.DBManager$1(this));
                    this.mWhatsAppDB.beginTransaction();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch list size is ").append(p12.size()).toString());
                } catch (android.database.sqlite.SQLiteDatabase v12_5) {
                    com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch caught > ").append(v12_5.toString()).toString(), v12_5);
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch finish");
                    android.database.sqlite.SQLiteDatabase v12_4 = this.mWhatsAppDB;
                    v12_4.endTransaction();
                    return;
                } catch (android.database.sqlite.SQLiteDatabase v12_6) {
                    com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch finish");
                    this.mWhatsAppDB.endTransaction();
                    throw v12_6;
                }
                if (p12.size() != 1) {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppVoice WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppVoice) p12.get(0)).getUid()).append("\' and timestamp <= \'").append(((com.yunke.whats4b.bean.WhatsAppVoice) p12.get((p12.size() - 1))).getTimestamp()).append("\' and timestamp >= \'").append(((com.yunke.whats4b.bean.WhatsAppVoice) p12.get(0)).getTimestamp()).append("\'").toString();
                } else {
                    v1_27 = new StringBuilder().append("DELETE FROM WhatsAppVoice WHERE status = \'0\' and uid = \'").append(((com.yunke.whats4b.bean.WhatsAppVoice) p12.get(0)).getUid()).append("\' and keyId = \'").append(((com.yunke.whats4b.bean.WhatsAppVoice) p12.get(0)).getKeyId()).append("\'").toString();
                }
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch delete start");
                this.mWhatsAppDB.execSQL(v1_27);
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch delete end");
                android.database.sqlite.SQLiteDatabase v12_1 = com.yunke.whats4b.util.YunkeUtil.splitWhatsAppVoiceList(p12, 500);
                if ((v12_1 != null) && (v12_1.size() > 0)) {
                    String v1_5 = v12_1.size();
                    com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch insert group size is ").append(v1_5).toString());
                    int v2_3 = 0;
                    while (v2_3 < v1_5) {
                        String v4_6 = ((java.util.List) v12_1.get(v2_3));
                        if (v4_6 != null) {
                            if (v4_6.size() > 0) {
                                String v5_3 = new StringBuilder("");
                                String v4_7 = v4_6.iterator();
                                int v6_1 = 0;
                                while (v4_7.hasNext()) {
                                    String v7_5 = ((com.yunke.whats4b.bean.WhatsAppVoice) v4_7.next());
                                    if (v6_1 != 0) {
                                        v5_3.append(new StringBuilder().append(",(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\',\'").append(v7_5.getPath()).append("\', ").append(v7_5.getDuration()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    } else {
                                        v5_3.append(new StringBuilder().append("INSERT INTO WhatsAppVoice VALUES(\'").append(v7_5.getUid()).append("\',\'").append(v7_5.getFileName()).append("\',\'").append(v7_5.getKeyId()).append("\',\'").append(v7_5.getFriendUid()).append("\',\'").append(v7_5.getKey_from_me()).append("\',\'").append(v7_5.getTimestamp()).append("\',\'").append(v7_5.getPath()).append("\', ").append(v7_5.getDuration()).append(", ").append(v7_5.getLength()).append(", \'0\')").toString());
                                    }
                                    v6_1++;
                                }
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch insert group start index :").append(v2_3).toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch sql:").append(v5_3.toString()).toString());
                                this.mWhatsAppDB.execSQL(v5_3.toString());
                                com.yunke.util.YunkeLog.v("DBManager", new StringBuilder().append("updateWhatsAppVoiceBatch insert group end index :").append(v2_3).toString());
                            } else {
                            }
                        }
                        v2_3++;
                    }
                }
                this.mWhatsAppDB.setTransactionSuccessful();
                com.yunke.util.YunkeLog.v("DBManager", "updateWhatsAppVoiceBatch finish");
                v12_4 = this.mWhatsAppDB;
            } else {
            }
        }
        return;
    }

    public void uploadFileSuccess(com.yunke.whats4b.bean.WhatsAppFile p9)
    {
        if (p9 != null) {
            if (this.geWhatsAppFileCount(p9.getUid(), p9.getKeyId()) > 0) {
                android.content.ContentValues v0_3 = new android.content.ContentValues();
                v0_3.put("status", "1");
                try {
                    android.database.sqlite.SQLiteDatabase v2_1 = this.mWhatsAppDB;
                    String[] v5_1 = new String[2];
                    v5_1[0] = p9.getUid();
                    v5_1[1] = p9.getKeyId();
                    v2_1.update("WhatsAppFile", v0_3, "uid = ? and keyId = ?", v5_1);
                } catch (Throwable v9_2) {
                    throw v9_2;
                }
            }
            return;
        } else {
            return;
        }
    }

    public void uploadQQVoiceSuccess(java.util.ArrayList p11)
    {
        if ((p11 != null) && (p11.size() > 0)) {
            try {
                Throwable v11_4 = p11.iterator();
            } catch (Throwable v11_2) {
                com.yunke.util.YunkeLog.e("DBManager", new StringBuilder().append("uploadQQVoiceSuccess caught > ").append(v11_2.toString()).toString(), v11_2);
                return;
            }
            while (v11_4.hasNext()) {
                String v0_3 = ((com.yunke.whats4b.bean.VoiceResponse) v11_4.next());
                android.content.ContentValues v1_5 = v0_3.getOwner();
                if ((!android.text.TextUtils.isEmpty(v1_5)) && (v1_5.contains("_"))) {
                    v1_5 = v1_5.substring(0, v1_5.indexOf("_"));
                }
                if (!android.text.TextUtils.isEmpty(v1_5)) {
                    if (this.getNewQQVoiceCount(v1_5, v0_3.getFilename()) >= 0) {
                        android.content.ContentValues v1_8 = new android.content.ContentValues();
                        v1_8.put("status", "1");
                        if ((android.text.TextUtils.isEmpty(v0_3.getFilename())) || (!v0_3.getFilename().startsWith(new StringBuilder().append(v0_3.getOwner()).append("_").toString()))) {
                            android.database.sqlite.SQLiteDatabase v4_5 = this.mWhatsAppDB;
                            String[] v6_1 = new String[2];
                            v6_1[0] = v0_3.getOwner();
                            v6_1[1] = v0_3.getFilename();
                            v4_5.update("WhatsAppVoice", v1_8, "uid = ? and fileName = ?", v6_1);
                        } else {
                            android.database.sqlite.SQLiteDatabase v4_6 = this.mWhatsAppDB;
                            String[] v6_2 = new String[2];
                            v6_2[0] = v0_3.getOwner();
                            v6_2[1] = v0_3.getFilename().replace(new StringBuilder().append(v0_3.getOwner()).append("_").toString(), "").replace(".opus", "");
                            v4_6.update("WhatsAppVoice", v1_8, "uid = ? and keyId = ?", v6_2);
                        }
                    }
                } else {
                }
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("DBManager", "weixin upload DBManager.uploadQQVoiceSuccess: invalid list result.");
            return;
        }
    }

    public void uploadWhatsAppPictureSuccess(com.yunke.whats4b.bean.WhatsAppPicture p9)
    {
        if (p9 != null) {
            if (this.getNewPicCount(p9.getUid(), p9.getKeyId()) > 0) {
                try {
                    android.content.ContentValues v1_0 = new android.content.ContentValues();
                    v1_0.put("status", "1");
                    android.database.sqlite.SQLiteDatabase v2_1 = this.mWhatsAppDB;
                    String[] v5_1 = new String[2];
                    v5_1[0] = p9.getUid();
                    v5_1[1] = p9.getKeyId();
                    v2_1.update("WhatsAppPicture", v1_0, "uid = ? and keyId = ?", v5_1);
                } catch (Throwable v9_2) {
                    throw v9_2;
                }
            }
            return;
        } else {
            return;
        }
    }

    public void uploadWhatsAppVideoSuccess(com.yunke.whats4b.bean.WhatsAppVideo p9)
    {
        if (p9 != null) {
            if (this.getWhatsAppVideoCount(p9.getUid(), p9.getKeyId()) > 0) {
                android.content.ContentValues v0_3 = new android.content.ContentValues();
                v0_3.put("status", "1");
                try {
                    android.database.sqlite.SQLiteDatabase v2_1 = this.mWhatsAppDB;
                    String[] v5_1 = new String[2];
                    v5_1[0] = p9.getUid();
                    v5_1[1] = p9.getKeyId();
                    v2_1.update("WhatsAppVideo", v0_3, "uid = ? and keyId = ?", v5_1);
                } catch (Throwable v9_2) {
                    throw v9_2;
                }
            }
            return;
        } else {
            return;
        }
    }
}
