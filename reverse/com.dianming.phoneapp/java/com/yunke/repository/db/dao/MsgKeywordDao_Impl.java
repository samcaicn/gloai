package com.yunke.repository.db.dao;
public final class MsgKeywordDao_Impl implements com.yunke.repository.db.dao.MsgKeywordDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfMsgKeywordModel;

    public MsgKeywordDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfMsgKeywordModel = new com.yunke.repository.db.dao.MsgKeywordDao_Impl$1(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.MsgKeywordDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void insertMsgKeyword(com.yunke.repository.db.table.MsgKeywordModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMsgKeywordModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.MsgKeywordModel queryCombinationMsg(String p31, String p32)
    {
        androidx.room.RoomSQLiteQuery v3_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM msg_keyword_model WHERE combinationMsg=? AND packageName=?", 2);
        if (p31 != null) {
            v3_1.bindString(1, p31);
        } else {
            v3_1.bindNull(1);
        }
        if (p32 != null) {
            v3_1.bindString(2, p32);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.MsgKeywordModel v4_0 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            boolean v0_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            com.yunke.repository.db.DataConverters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "combinationMsg");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "screenshotTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "roomid");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "toNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userWxNickName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customerWxNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "message");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "keyword");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "scriptLibraryId");
        } catch (boolean v0_10) {
            v2_2.close();
            v3_1.release();
            throw v0_10;
        }
        if (v2_2.moveToFirst()) {
            String v19;
            int v18 = v2_2.getInt(v0_14);
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = 0;
            }
            boolean v0_18;
            if (!v2_2.isNull(v6_1)) {
                v0_18 = Long.valueOf(v2_2.getLong(v6_1));
            } else {
                v0_18 = 0;
            }
            String v21;
            java.util.Date v20 = this.__dataConverters.fromTimestamp(v0_18);
            if (!v2_2.isNull(v7_1)) {
                v21 = v2_2.getString(v7_1);
            } else {
                v21 = 0;
            }
            String v22;
            if (!v2_2.isNull(v8_1)) {
                v22 = v2_2.getString(v8_1);
            } else {
                v22 = 0;
            }
            String v23;
            if (!v2_2.isNull(v9_1)) {
                v23 = v2_2.getString(v9_1);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v2_2.isNull(v10_1)) {
                v24 = v2_2.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v2_2.isNull(v11_1)) {
                v25 = v2_2.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v2_2.getInt(v12_1);
            if (!v2_2.isNull(v13_1)) {
                v27 = v2_2.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_2.isNull(v14_1)) {
                v28 = v2_2.getString(v14_1);
            } else {
                v28 = 0;
            }
            if (!v2_2.isNull(v15_1)) {
                v4_0 = v2_2.getString(v15_1);
            }
            v4_0 = new com.yunke.repository.db.table.MsgKeywordModel(v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v4_0);
        }
        v2_2.close();
        v3_1.release();
        return v4_0;
    }

    public com.yunke.repository.db.table.MsgKeywordModel queryRecentSameMessage(String p31, String p32, String p33)
    {
        androidx.room.RoomSQLiteQuery v4_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM msg_keyword_model WHERE packageName=? AND message=? AND customerWxNickName=? ORDER BY _id DESC LIMIT 1", 3);
        if (p31 != null) {
            v4_1.bindString(1, p31);
        } else {
            v4_1.bindNull(1);
        }
        if (p32 != null) {
            v4_1.bindString(2, p32);
        } else {
            v4_1.bindNull(2);
        }
        if (p33 != null) {
            v4_1.bindString(3, p33);
        } else {
            v4_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.MsgKeywordModel v3_0 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v4_1, 0, 0);
        try {
            boolean v0_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            com.yunke.repository.db.DataConverters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "combinationMsg");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "screenshotTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "roomid");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "toNickName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userWxNickName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customerWxNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "message");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "keyword");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "scriptLibraryId");
        } catch (boolean v0_13) {
            v2_2.close();
            v4_1.release();
            throw v0_13;
        }
        if (v2_2.moveToFirst()) {
            String v19;
            int v18 = v2_2.getInt(v0_17);
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = 0;
            }
            boolean v0_21;
            if (!v2_2.isNull(v6_1)) {
                v0_21 = Long.valueOf(v2_2.getLong(v6_1));
            } else {
                v0_21 = 0;
            }
            String v21;
            java.util.Date v20 = this.__dataConverters.fromTimestamp(v0_21);
            if (!v2_2.isNull(v7_1)) {
                v21 = v2_2.getString(v7_1);
            } else {
                v21 = 0;
            }
            String v22;
            if (!v2_2.isNull(v8_1)) {
                v22 = v2_2.getString(v8_1);
            } else {
                v22 = 0;
            }
            String v23;
            if (!v2_2.isNull(v9_1)) {
                v23 = v2_2.getString(v9_1);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v2_2.isNull(v10_1)) {
                v24 = v2_2.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v2_2.isNull(v11_1)) {
                v25 = v2_2.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v2_2.getInt(v12_1);
            if (!v2_2.isNull(v13_1)) {
                v27 = v2_2.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_2.isNull(v14_1)) {
                v28 = v2_2.getString(v14_1);
            } else {
                v28 = 0;
            }
            if (!v2_2.isNull(v15_1)) {
                v3_0 = v2_2.getString(v15_1);
            }
            v3_0 = new com.yunke.repository.db.table.MsgKeywordModel(v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v3_0);
        }
        v2_2.close();
        v4_1.release();
        return v3_0;
    }
}
