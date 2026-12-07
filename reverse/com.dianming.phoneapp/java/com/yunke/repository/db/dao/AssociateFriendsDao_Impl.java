package com.yunke.repository.db.dao;
public final class AssociateFriendsDao_Impl implements com.yunke.repository.db.dao.AssociateFriendsDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfAssociateFriendsModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAssociateFriendsModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAssociateFriendsModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAssociateFriendsDeleteByPushComplete;

    public AssociateFriendsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAssociateFriendsModel = new com.yunke.repository.db.dao.AssociateFriendsDao_Impl$1(this, p2);
        this.__insertionAdapterOfAssociateFriendsModel_1 = new com.yunke.repository.db.dao.AssociateFriendsDao_Impl$2(this, p2);
        this.__deletionAdapterOfAssociateFriendsModel = new com.yunke.repository.db.dao.AssociateFriendsDao_Impl$3(this, p2);
        this.__preparedStmtOfAssociateFriendsDeleteByPushComplete = new com.yunke.repository.db.dao.AssociateFriendsDao_Impl$4(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AssociateFriendsDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void associateFriendsDelete(com.yunke.repository.db.table.AssociateFriendsModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAssociateFriendsModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void associateFriendsDeleteByPushComplete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAssociateFriendsDeleteByPushComplete.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAssociateFriendsDeleteByPushComplete.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfAssociateFriendsDeleteByPushComplete.release(v0_2);
            throw v1_2;
        }
    }

    public long associateFriendsInsert(com.yunke.repository.db.table.AssociateFriendsModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAssociateFriendsModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public varargs void associateFriendsInsert(com.yunke.repository.db.table.AssociateFriendsModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAssociateFriendsModel_1.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.AssociateFriendsModel associateFriendsQueryNotPush()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `task_result_table`.`id` AS `id`, `task_result_table`.`result` AS `result`, `task_result_table`.`pushState` AS `pushState`, `task_result_table`.`createTime` AS `createTime` FROM task_result_table WHERE pushState==0 limit 1", 0);
        this.__db.assertNotSuspendingTransaction();
        String v3_0 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        if (v2_2.moveToFirst()) {
            String v4_2;
            IllegalStateException v1_1 = v2_2.getInt(0);
            if (!v2_2.isNull(1)) {
                v4_2 = v2_2.getString(1);
            } else {
                v4_2 = 0;
            }
            int v5_2 = v2_2.getInt(2);
            if (!v2_2.isNull(3)) {
                v3_0 = Long.valueOf(v2_2.getLong(3));
            } else {
            }
            String v3_1 = this.__dataConverters.fromTimestamp(v3_0);
            if (v3_1 == null) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                v3_0 = new com.yunke.repository.db.table.AssociateFriendsModel(v1_1, v4_2, v5_2, v3_1);
            }
        }
        v2_2.close();
        v0_1.release();
        return v3_0;
    }
}
