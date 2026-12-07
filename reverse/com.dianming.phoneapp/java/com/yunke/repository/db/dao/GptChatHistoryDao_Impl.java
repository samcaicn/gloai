package com.yunke.repository.db.dao;
public final class GptChatHistoryDao_Impl implements com.yunke.repository.db.dao.GptChatHistoryDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfGptChatHistoryModel;

    public GptChatHistoryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfGptChatHistoryModel = new com.yunke.repository.db.dao.GptChatHistoryDao_Impl$1(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.GptChatHistoryDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void chatHistoryInsert(com.yunke.repository.db.table.GptChatHistoryModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfGptChatHistoryModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public String getChatHistory(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select chat from gpt_chat_history_table where userId=? and id=?", 2);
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
        String v1_1 = 0;
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_3.moveToFirst()) {
                if (!v4_3.isNull(0)) {
                    v1_1 = v4_3.getString(0);
                } else {
                }
            }
        } catch (Throwable v5_2) {
            v4_3.close();
            v0_1.release();
            throw v5_2;
        }
        v4_3.close();
        v0_1.release();
        return v1_1;
    }
}
