package com.yunke.repository.db.dao;
public final class RpaFunctionDao_Impl implements com.yunke.repository.db.dao.RpaFunctionDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfRpaFunctionModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteRpaFunction;

    public RpaFunctionDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfRpaFunctionModel = new com.yunke.repository.db.dao.RpaFunctionDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteRpaFunction = new com.yunke.repository.db.dao.RpaFunctionDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteRpaFunction()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteRpaFunction.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteRpaFunction.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteRpaFunction.release(v0_2);
            throw v1_2;
        }
    }

    public java.util.List getAllRpaFunction()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select `rpa_function_table`.`id` AS `id`, `rpa_function_table`.`value` AS `value` from rpa_function_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        while (v2_2.moveToNext()) {
            com.yunke.repository.db.table.RpaFunctionModel v4_3 = new com.yunke.repository.db.table.RpaFunctionModel();
            v4_3.setId(v2_2.getInt(0));
            v4_3.setValue(v2_2.getInt(1));
            v3_1.add(v4_3);
        }
        v2_2.close();
        v0_1.release();
        return v3_1;
    }

    public java.util.List getOpenRpaFunctionId()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from rpa_function_table where value==1", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        while (v2_2.moveToNext()) {
            v3_1.add(Integer.valueOf(v2_2.getInt(0)));
        }
        v2_2.close();
        v0_1.release();
        return v3_1;
    }

    public int getRpaFunctionFromId(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT value from rpa_function_table where id=?", 1);
        v0_1.bindLong(1, ((long) p5));
        this.__db.assertNotSuspendingTransaction();
        int v2_0 = 0;
        android.database.Cursor v5_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v5_1.moveToFirst()) {
                v2_0 = v5_1.getInt(0);
            }
        } catch (Throwable v1_2) {
            v5_1.close();
            v0_1.release();
            throw v1_2;
        }
        v5_1.close();
        v0_1.release();
        return v2_0;
    }

    public void rpaFunctionInsert(com.yunke.repository.db.table.RpaFunctionModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRpaFunctionModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void rpaFunctionInsert(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRpaFunctionModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
