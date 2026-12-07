package com.yunke.repository.db.dao;
public final class AiSnsInteractionDao_Impl implements com.yunke.repository.db.dao.AiSnsInteractionDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAiSnsInteractionModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAiSnsInteractionDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAiSnsInteractionReply;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfAiSnsInteractionModel;

    public AiSnsInteractionDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAiSnsInteractionModel = new com.yunke.repository.db.dao.AiSnsInteractionDao_Impl$1(this, p2);
        this.__updateAdapterOfAiSnsInteractionModel = new com.yunke.repository.db.dao.AiSnsInteractionDao_Impl$2(this, p2);
        this.__preparedStmtOfAiSnsInteractionDelete = new com.yunke.repository.db.dao.AiSnsInteractionDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAiSnsInteractionReply = new com.yunke.repository.db.dao.AiSnsInteractionDao_Impl$4(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AiSnsInteractionDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int aiSnsInteractionDelete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAiSnsInteractionDelete.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAiSnsInteractionDelete.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            this.__db.endTransaction();
            this.__preparedStmtOfAiSnsInteractionDelete.release(v0_2);
            throw v1_0;
        }
    }

    public long aiSnsInteractionInsert(com.yunke.repository.db.table.AiSnsInteractionModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAiSnsInteractionModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.repository.db.table.AiSnsInteractionModel selectAiSnsInteractionModel(String p13, String p14)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from ai_sns_interaction_model where userId=? and md5=?", 2);
        if (p13 != null) {
            v0_1.bindString(1, p13);
        } else {
            v0_1.bindNull(1);
        }
        if (p14) {
            v0_1.bindString(2, p14);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AiSnsInteractionModel v1_1 = 0;
        android.database.Cursor v13_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v14_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "id");
            com.yunke.repository.db.DataConverters v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "userId");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "md5");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "wxNickName");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "content");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "reply");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "like");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "replyTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "status");
        } catch (boolean v14_8) {
            v13_3.close();
            v0_1.release();
            throw v14_8;
        }
        if (v13_3.moveToFirst()) {
            boolean v14_14;
            com.yunke.repository.db.table.AiSnsInteractionModel v11_2 = new com.yunke.repository.db.table.AiSnsInteractionModel();
            v11_2.setId(v13_3.getInt(v14_11));
            if (!v13_3.isNull(v2_3)) {
                v14_14 = v13_3.getString(v2_3);
            } else {
                v14_14 = 0;
            }
            boolean v14_16;
            v11_2.setUserId(v14_14);
            if (!v13_3.isNull(v3_1)) {
                v14_16 = v13_3.getString(v3_1);
            } else {
                v14_16 = 0;
            }
            boolean v14_18;
            v11_2.setMd5(v14_16);
            if (!v13_3.isNull(v4_1)) {
                v14_18 = v13_3.getString(v4_1);
            } else {
                v14_18 = 0;
            }
            boolean v14_20;
            v11_2.setWxNickName(v14_18);
            if (!v13_3.isNull(v5_1)) {
                v14_20 = v13_3.getString(v5_1);
            } else {
                v14_20 = 0;
            }
            boolean v14_22;
            v11_2.setContent(v14_20);
            if (!v13_3.isNull(v6_1)) {
                v14_22 = Long.valueOf(v13_3.getLong(v6_1));
            } else {
                v14_22 = 0;
            }
            boolean v14_1;
            v11_2.setCreateTime(this.__dataConverters.fromTimestamp(v14_22));
            if (!v13_3.isNull(v7_1)) {
                v14_1 = v13_3.getString(v7_1);
            } else {
                v14_1 = 0;
            }
            boolean v14_3;
            v11_2.setReply(v14_1);
            if (!v13_3.isNull(v8_1)) {
                v14_3 = v13_3.getString(v8_1);
            } else {
                v14_3 = 0;
            }
            boolean v14_5;
            v11_2.setLike(v14_3);
            if (!v13_3.isNull(v9_1)) {
                v14_5 = Long.valueOf(v13_3.getLong(v9_1));
            } else {
                v14_5 = 0;
            }
            v11_2.setReplyTime(this.__dataConverters.fromTimestamp(v14_5));
            if (!v13_3.isNull(v10_1)) {
                v1_1 = v13_3.getString(v10_1);
            } else {
            }
            v11_2.setStatus(v1_1);
            v1_1 = v11_2;
        }
        v13_3.close();
        v0_1.release();
        return v1_1;
    }

    public int updateAiSnsInteractionModel(com.yunke.repository.db.table.AiSnsInteractionModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__updateAdapterOfAiSnsInteractionModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int updateAiSnsInteractionReply(String p5, String p6, java.util.Date p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAiSnsInteractionReply.acquire();
        int v7_2 = this.__dataConverters.dateToTimestamp(p7);
        if (v7_2 != 0) {
            v0_2.bindLong(1, v7_2.longValue());
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAiSnsInteractionReply.release(v0_2);
            return v5_3;
        } catch (Throwable v5_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAiSnsInteractionReply.release(v0_2);
            throw v5_4;
        }
    }
}
