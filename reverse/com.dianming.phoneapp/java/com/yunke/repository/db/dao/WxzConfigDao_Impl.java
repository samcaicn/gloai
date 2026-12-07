package com.yunke.repository.db.dao;
public final class WxzConfigDao_Impl implements com.yunke.repository.db.dao.WxzConfigDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWxzConfigModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWxzConfigDelete;

    public WxzConfigDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfWxzConfigModel = new com.yunke.repository.db.dao.WxzConfigDao_Impl$1(this, p2);
        this.__preparedStmtOfWxzConfigDelete = new com.yunke.repository.db.dao.WxzConfigDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int wxzConfigDelete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWxzConfigDelete.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWxzConfigDelete.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            this.__db.endTransaction();
            this.__preparedStmtOfWxzConfigDelete.release(v0_2);
            throw v1_0;
        }
    }

    public long wxzConfigInsert(com.yunke.repository.db.table.WxzConfigModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWxzConfigModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public String wxzConfigQuery()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select config from wxz_config_table  limit 1", 0);
        this.__db.assertNotSuspendingTransaction();
        String v3 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                if (!v2_2.isNull(0)) {
                    v3 = v2_2.getString(0);
                } else {
                }
            }
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v3;
    }
}
