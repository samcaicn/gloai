package com.yunke.repository.db.dao;
public final class FunctionalFrequencyDao_Impl implements com.yunke.repository.db.dao.FunctionalFrequencyDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfFunctionalFrequencyModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateFrequency;

    public FunctionalFrequencyDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfFunctionalFrequencyModel = new com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateFrequency = new com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int getAddFriendCountDay(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select addFriendCountDay from functional_frequency_table WHERE `key`=?", 1);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v2 = 0;
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_1.moveToFirst()) {
                v2 = v4_1.getInt(0);
            }
        } catch (Throwable v1_3) {
            v4_1.close();
            v0_1.release();
            throw v1_3;
        }
        v4_1.close();
        v0_1.release();
        return v2;
    }

    public int getAutoVerifyCountDay(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select autoVerifyCountDay from functional_frequency_table WHERE `key`=?", 1);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v2 = 0;
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_1.moveToFirst()) {
                v2 = v4_1.getInt(0);
            }
        } catch (Throwable v1_3) {
            v4_1.close();
            v0_1.release();
            throw v1_3;
        }
        v4_1.close();
        v0_1.release();
        return v2;
    }

    public com.yunke.repository.db.table.FunctionalFrequencyModel getModel(String p46)
    {
        int v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM functional_frequency_table WHERE `key`=?", 1);
        if (p46 != null) {
            v2_1.bindString(1, p46);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "key");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendSwitch");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendCountDay");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendCountBatch");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendBatchSearchCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendBatchIntervalLeft");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "addFriendBatchIntervalRight");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "autoVerifySwitch");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "autoVerifyCountDay");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgSwitch");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgCountDay");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgCountHour");
            com.yunke.repository.db.table.FunctionalFrequencyModel v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgIntervalLeft");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgIntervalRight");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                com.yunke.repository.db.table.FunctionalFrequencyModel v4_1;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgReceiverIntervalLeft");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "batchMsgReceiverIntervalRight");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "assFriendCountDay");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "assFriendCountHour");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "assFriendIntervalLeft");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "assFriendIntervalRight");
                int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "friendCircleLikeMaxDay");
            } catch (int v0_10) {
                v3_1.close();
                v16.release();
                throw v0_10;
            }
            if (!v3_1.moveToFirst()) {
                v4_1 = 0;
            } else {
                String v24;
                if (!v3_1.isNull(v0_9)) {
                    v24 = v3_1.getString(v0_9);
                } else {
                    v24 = 0;
                }
                v4_1 = new com.yunke.repository.db.table.FunctionalFrequencyModel(v24, v3_1.getInt(v5_1), v3_1.getInt(v6_1), v3_1.getInt(v7_1), v3_1.getInt(v8_1), v3_1.getInt(v9_1), v3_1.getInt(v10_1), v3_1.getInt(v11_1), v3_1.getInt(v12_1), v3_1.getInt(v13_1), v3_1.getInt(v14_1), v3_1.getInt(v15_1), v3_1.getInt(v4_3), v3_1.getInt(v1_2), v3_1.getInt(v17), v3_1.getInt(v18), v3_1.getInt(v19), v3_1.getInt(v20), v3_1.getInt(v21), v3_1.getInt(v22), v3_1.getInt(v2_15));
            }
            v3_1.close();
            v16.release();
            return v4_1;
        } catch (int v0_10) {
            v16 = v2_1;
        }
    }

    public void insertAll(com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfFunctionalFrequencyModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void updateFrequency(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateFrequency.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateFrequency.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateFrequency.release(v0_2);
            throw v3_4;
        }
    }
}
