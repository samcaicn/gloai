package com.yunke.repository.db.dao;
public final class AiAnalysisHistoryChatsDao_Impl implements com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAiAnalysisHistoryChatsModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOldestRecords;

    public AiAnalysisHistoryChatsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfAiAnalysisHistoryChatsModel = new com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteOldestRecords = new com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void aiAnalysisChatsDaoInsert(com.yunke.repository.db.table.AiAnalysisHistoryChatsModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAiAnalysisHistoryChatsModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int deleteByIds(java.util.List p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.room.RoomDatabase v0_5 = androidx.room.util.StringUtil.newStringBuilder();
        v0_5.append("DELETE FROM ai_analysis_history_chats_table WHERE id IN (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_5, p6.size());
        v0_5.append(")");
        androidx.room.RoomDatabase v0_2 = this.__db.compileStatement(v0_5.toString());
        Throwable v6_1 = p6.iterator();
        int v2 = 1;
        while (v6_1.hasNext()) {
            v0_2.bindLong(v2, ((long) ((Integer) v6_1.next()).intValue()));
            v2++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v6_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v6_3;
        } catch (Throwable v6_4) {
            this.__db.endTransaction();
            throw v6_4;
        }
    }

    public int deleteOldestRecords(String p3, String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOldestRecords.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        if (p3 != null) {
            v0_2.bindString(3, p3);
        } else {
            v0_2.bindNull(3);
        }
        if (p4 != null) {
            v0_2.bindString(4, p4);
        } else {
            v0_2.bindNull(4);
        }
        v0_2.bindLong(5, ((long) p5));
        this.__db.beginTransaction();
        try {
            Throwable v3_4 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldestRecords.release(v0_2);
            return v3_4;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldestRecords.release(v0_2);
            throw v3_5;
        }
    }

    public java.util.List get(String p18, String p19)
    {
        androidx.room.RoomSQLiteQuery v3_10 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM ai_analysis_history_chats_table where userId=? AND type=?", 2);
        if (p18 != null) {
            v3_10.bindString(1, p18);
        } else {
            v3_10.bindNull(1);
        }
        if (p19 != 0) {
            v3_10.bindString(2, p19);
        } else {
            v3_10.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_10, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "role");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uploadStatus");
            java.util.ArrayList v4_3 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_2) {
            androidx.room.RoomSQLiteQuery v16_0 = v3_10;
            v2_2.close();
            v16_0.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_4 = new com.yunke.repository.db.table.AiAnalysisHistoryChatsModel();
            v16_0 = v3_10;
            try {
                androidx.room.RoomSQLiteQuery v3_14;
                v1_4.setId(v2_2.getInt(v0_5));
            } catch (Throwable v0_2) {
            }
            if (!v2_2.isNull(v5_4)) {
                v3_14 = v2_2.getString(v5_4);
            } else {
                v3_14 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_16;
            v1_4.setUserId(v3_14);
            if (!v2_2.isNull(v6_0)) {
                v3_16 = v2_2.getString(v6_0);
            } else {
                v3_16 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_18;
            v1_4.setType(v3_16);
            if (!v2_2.isNull(v7_1)) {
                v3_18 = v2_2.getString(v7_1);
            } else {
                v3_18 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_0;
            v1_4.setThirdUserId(v3_18);
            if (!v2_2.isNull(v8_1)) {
                v3_0 = v2_2.getString(v8_1);
            } else {
                v3_0 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_2;
            v1_4.setThirdUserNickName(v3_0);
            if (!v2_2.isNull(v9_1)) {
                v3_2 = v2_2.getString(v9_1);
            } else {
                v3_2 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_4;
            v1_4.setThirdFriendId(v3_2);
            if (!v2_2.isNull(v10_1)) {
                v3_4 = v2_2.getString(v10_1);
            } else {
                v3_4 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_6;
            v1_4.setThirdFriendNickName(v3_4);
            if (!v2_2.isNull(v11_1)) {
                v3_6 = v2_2.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_8;
            v1_4.setMsgType(v3_6);
            if (!v2_2.isNull(v12_1)) {
                v3_8 = v2_2.getString(v12_1);
            } else {
                v3_8 = 0;
            }
            int v5_2;
            v1_4.setContent(v3_8);
            int v19_1 = v5_4;
            androidx.room.RoomSQLiteQuery v3_9 = v6_0;
            v1_4.setTime(v2_2.getLong(v13_1));
            if (!v2_2.isNull(v14_1)) {
                v5_2 = v2_2.getString(v14_1);
            } else {
                v5_2 = 0;
            }
            v1_4.setRole(v5_2);
            v1_4.setUploadStatus(v2_2.getInt(v15_1));
            v4_3.add(v1_4);
            v5_4 = v19_1;
            v6_0 = v3_9;
            v3_10 = v16_0;
        }
        androidx.room.RoomSQLiteQuery v16_1 = v3_10;
        v2_2.close();
        v16_1.release();
        return v4_3;
    }

    public java.util.List getAiAnalysisChatsBody(String p1, String p2)
    {
        return com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls.getAiAnalysisChatsBody(this, p1, p2);
    }

    public java.util.List getAiAnalysisChatsBodyWithLimit(String p1, String p2, int p3)
    {
        return com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao$DefaultImpls.getAiAnalysisChatsBodyWithLimit(this, p1, p2, p3);
    }

    public java.util.List getChatsByUserIdAndFriendId(String p18, String p19)
    {
        androidx.room.RoomSQLiteQuery v3_10 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM ai_analysis_history_chats_table where userId=? AND thirdFriendId=? ORDER BY time ASC", 2);
        if (p18 != null) {
            v3_10.bindString(1, p18);
        } else {
            v3_10.bindNull(1);
        }
        if (p19 != 0) {
            v3_10.bindString(2, p19);
        } else {
            v3_10.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_10, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "role");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uploadStatus");
            java.util.ArrayList v4_3 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_2) {
            androidx.room.RoomSQLiteQuery v16_0 = v3_10;
            v2_2.close();
            v16_0.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_4 = new com.yunke.repository.db.table.AiAnalysisHistoryChatsModel();
            v16_0 = v3_10;
            try {
                androidx.room.RoomSQLiteQuery v3_14;
                v1_4.setId(v2_2.getInt(v0_5));
            } catch (Throwable v0_2) {
            }
            if (!v2_2.isNull(v5_4)) {
                v3_14 = v2_2.getString(v5_4);
            } else {
                v3_14 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_16;
            v1_4.setUserId(v3_14);
            if (!v2_2.isNull(v6_0)) {
                v3_16 = v2_2.getString(v6_0);
            } else {
                v3_16 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_18;
            v1_4.setType(v3_16);
            if (!v2_2.isNull(v7_1)) {
                v3_18 = v2_2.getString(v7_1);
            } else {
                v3_18 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_0;
            v1_4.setThirdUserId(v3_18);
            if (!v2_2.isNull(v8_1)) {
                v3_0 = v2_2.getString(v8_1);
            } else {
                v3_0 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_2;
            v1_4.setThirdUserNickName(v3_0);
            if (!v2_2.isNull(v9_1)) {
                v3_2 = v2_2.getString(v9_1);
            } else {
                v3_2 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_4;
            v1_4.setThirdFriendId(v3_2);
            if (!v2_2.isNull(v10_1)) {
                v3_4 = v2_2.getString(v10_1);
            } else {
                v3_4 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_6;
            v1_4.setThirdFriendNickName(v3_4);
            if (!v2_2.isNull(v11_1)) {
                v3_6 = v2_2.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_8;
            v1_4.setMsgType(v3_6);
            if (!v2_2.isNull(v12_1)) {
                v3_8 = v2_2.getString(v12_1);
            } else {
                v3_8 = 0;
            }
            int v5_2;
            v1_4.setContent(v3_8);
            int v19_1 = v5_4;
            androidx.room.RoomSQLiteQuery v3_9 = v6_0;
            v1_4.setTime(v2_2.getLong(v13_1));
            if (!v2_2.isNull(v14_1)) {
                v5_2 = v2_2.getString(v14_1);
            } else {
                v5_2 = 0;
            }
            v1_4.setRole(v5_2);
            v1_4.setUploadStatus(v2_2.getInt(v15_1));
            v4_3.add(v1_4);
            v5_4 = v19_1;
            v6_0 = v3_9;
            v3_10 = v16_0;
        }
        androidx.room.RoomSQLiteQuery v16_1 = v3_10;
        v2_2.close();
        v16_1.release();
        return v4_3;
    }

    public java.util.List getChatsByUserIdAndType(String p18, String p19)
    {
        androidx.room.RoomSQLiteQuery v3_10 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM ai_analysis_history_chats_table where userId=? AND type=? ORDER BY time ASC", 2);
        if (p18 != null) {
            v3_10.bindString(1, p18);
        } else {
            v3_10.bindNull(1);
        }
        if (p19 != 0) {
            v3_10.bindString(2, p19);
        } else {
            v3_10.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_10, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "role");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uploadStatus");
            java.util.ArrayList v4_3 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_2) {
            androidx.room.RoomSQLiteQuery v16_0 = v3_10;
            v2_2.close();
            v16_0.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_4 = new com.yunke.repository.db.table.AiAnalysisHistoryChatsModel();
            v16_0 = v3_10;
            try {
                androidx.room.RoomSQLiteQuery v3_14;
                v1_4.setId(v2_2.getInt(v0_5));
            } catch (Throwable v0_2) {
            }
            if (!v2_2.isNull(v5_4)) {
                v3_14 = v2_2.getString(v5_4);
            } else {
                v3_14 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_16;
            v1_4.setUserId(v3_14);
            if (!v2_2.isNull(v6_0)) {
                v3_16 = v2_2.getString(v6_0);
            } else {
                v3_16 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_18;
            v1_4.setType(v3_16);
            if (!v2_2.isNull(v7_1)) {
                v3_18 = v2_2.getString(v7_1);
            } else {
                v3_18 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_0;
            v1_4.setThirdUserId(v3_18);
            if (!v2_2.isNull(v8_1)) {
                v3_0 = v2_2.getString(v8_1);
            } else {
                v3_0 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_2;
            v1_4.setThirdUserNickName(v3_0);
            if (!v2_2.isNull(v9_1)) {
                v3_2 = v2_2.getString(v9_1);
            } else {
                v3_2 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_4;
            v1_4.setThirdFriendId(v3_2);
            if (!v2_2.isNull(v10_1)) {
                v3_4 = v2_2.getString(v10_1);
            } else {
                v3_4 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_6;
            v1_4.setThirdFriendNickName(v3_4);
            if (!v2_2.isNull(v11_1)) {
                v3_6 = v2_2.getString(v11_1);
            } else {
                v3_6 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_8;
            v1_4.setMsgType(v3_6);
            if (!v2_2.isNull(v12_1)) {
                v3_8 = v2_2.getString(v12_1);
            } else {
                v3_8 = 0;
            }
            int v5_2;
            v1_4.setContent(v3_8);
            int v19_1 = v5_4;
            androidx.room.RoomSQLiteQuery v3_9 = v6_0;
            v1_4.setTime(v2_2.getLong(v13_1));
            if (!v2_2.isNull(v14_1)) {
                v5_2 = v2_2.getString(v14_1);
            } else {
                v5_2 = 0;
            }
            v1_4.setRole(v5_2);
            v1_4.setUploadStatus(v2_2.getInt(v15_1));
            v4_3.add(v1_4);
            v5_4 = v19_1;
            v6_0 = v3_9;
            v3_10 = v16_0;
        }
        androidx.room.RoomSQLiteQuery v16_1 = v3_10;
        v2_2.close();
        v16_1.release();
        return v4_3;
    }

    public java.util.List getChatsByUserIdAndTypeWithLimit(String p18, String p19, int p20)
    {
        androidx.room.RoomSQLiteQuery v3_13 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM ai_analysis_history_chats_table where userId=? AND type=? ORDER BY time ASC LIMIT ?", 3);
        if (p18 != null) {
            v3_13.bindString(1, p18);
        } else {
            v3_13.bindNull(1);
        }
        if (p19 != 0) {
            v3_13.bindString(2, p19);
        } else {
            v3_13.bindNull(2);
        }
        v3_13.bindLong(3, ((long) p20));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_13, 0, 0);
        try {
            Throwable v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdUserNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "thirdFriendNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "time");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "role");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uploadStatus");
            java.util.ArrayList v4_3 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_2) {
            androidx.room.RoomSQLiteQuery v16_0 = v3_13;
            v2_2.close();
            v16_0.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_4 = new com.yunke.repository.db.table.AiAnalysisHistoryChatsModel();
            v16_0 = v3_13;
            try {
                androidx.room.RoomSQLiteQuery v3_17;
                v1_4.setId(v2_2.getInt(v0_7));
            } catch (Throwable v0_2) {
            }
            if (!v2_2.isNull(v5_1)) {
                v3_17 = v2_2.getString(v5_1);
            } else {
                v3_17 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_19;
            v1_4.setUserId(v3_17);
            if (!v2_2.isNull(v6_0)) {
                v3_19 = v2_2.getString(v6_0);
            } else {
                v3_19 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_21;
            v1_4.setType(v3_19);
            if (!v2_2.isNull(v7_1)) {
                v3_21 = v2_2.getString(v7_1);
            } else {
                v3_21 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_1;
            v1_4.setThirdUserId(v3_21);
            if (!v2_2.isNull(v8_1)) {
                v3_1 = v2_2.getString(v8_1);
            } else {
                v3_1 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_3;
            v1_4.setThirdUserNickName(v3_1);
            if (!v2_2.isNull(v9_1)) {
                v3_3 = v2_2.getString(v9_1);
            } else {
                v3_3 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_5;
            v1_4.setThirdFriendId(v3_3);
            if (!v2_2.isNull(v10_1)) {
                v3_5 = v2_2.getString(v10_1);
            } else {
                v3_5 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_7;
            v1_4.setThirdFriendNickName(v3_5);
            if (!v2_2.isNull(v11_1)) {
                v3_7 = v2_2.getString(v11_1);
            } else {
                v3_7 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_9;
            v1_4.setMsgType(v3_7);
            if (!v2_2.isNull(v12_1)) {
                v3_9 = v2_2.getString(v12_1);
            } else {
                v3_9 = 0;
            }
            androidx.room.RoomSQLiteQuery v3_11;
            v1_4.setContent(v3_9);
            int v19_1 = v5_1;
            int v20_1 = v6_0;
            v1_4.setTime(v2_2.getLong(v13_1));
            if (!v2_2.isNull(v14_1)) {
                v3_11 = v2_2.getString(v14_1);
            } else {
                v3_11 = 0;
            }
            v1_4.setRole(v3_11);
            v1_4.setUploadStatus(v2_2.getInt(v15_1));
            v4_3.add(v1_4);
            v5_1 = v19_1;
            v6_0 = v20_1;
            v3_13 = v16_0;
        }
        androidx.room.RoomSQLiteQuery v16_1 = v3_13;
        v2_2.close();
        v16_1.release();
        return v4_3;
    }

    public int getChatsCount(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM ai_analysis_history_chats_table where userId=? AND type=?", 2);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        if (p5 != null) {
            v0_1.bindString(2, p5);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        int v1_1 = 0;
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_3.moveToFirst()) {
                v1_1 = v4_3.getInt(0);
            }
        } catch (Throwable v5_3) {
            v4_3.close();
            v0_1.release();
            throw v5_3;
        }
        v4_3.close();
        v0_1.release();
        return v1_1;
    }
}
