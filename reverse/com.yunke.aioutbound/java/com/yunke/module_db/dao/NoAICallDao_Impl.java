package com.yunke.module_db.dao;
public final class NoAICallDao_Impl implements com.yunke.module_db.dao.NoAICallDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNoAICallDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateEndTime;

    public NoAICallDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfNoAICallDbBean = new com.yunke.module_db.dao.NoAICallDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateEndTime = new com.yunke.module_db.dao.NoAICallDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public boolean existsByCallTime(String p4, long p5, long p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT EXISTS(SELECT 1 FROM no_ai_call WHERE  phone =?  AND  start_time >= ?  AND  start_time <= ?  AND end_time =0 OR end_time >=?)", 4);
        int v2 = 1;
        if (p4 != 0) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, p5);
        v0_1.bindLong(3, p7);
        v0_1.bindLong(4, p5);
        this.__db.assertNotSuspendingTransaction();
        int v5_1 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                if (v3_2.getInt(0) == 0) {
                    v2 = 0;
                }
                v5_1 = v2;
            }
        } catch (int v4_5) {
            v3_2.close();
            v0_1.release();
            throw v4_5;
        }
        v3_2.close();
        v0_1.release();
        return v5_1;
    }

    public long insert(com.yunke.module_db.bean.NoAICallDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfNoAICallDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public int updateEndTime(long p3, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateEndTime.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateEndTime;
            v2_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateEndTime.release(v0_2);
            throw v3_2;
        }
    }
}
