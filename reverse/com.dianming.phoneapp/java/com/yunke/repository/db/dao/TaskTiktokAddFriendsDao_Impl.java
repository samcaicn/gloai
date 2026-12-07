package com.yunke.repository.db.dao;
public final class TaskTiktokAddFriendsDao_Impl implements com.yunke.repository.db.dao.TaskTiktokAddFriendsDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTaskTiktokAddFriendsModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTaskTiktokDelete;

    public TaskTiktokAddFriendsDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTaskTiktokAddFriendsModel = new com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl$1(this, p2);
        this.__preparedStmtOfTaskTiktokDelete = new com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl$2(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long taskTiktokAddFriendInsert(com.yunke.repository.db.table.TaskTiktokAddFriendsModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTaskTiktokAddFriendsModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.repository.db.table.TaskTiktokAddFriendsModel taskTiktokAddFriendPushState()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select `task_tiktok_add_friends_table`.`tikTokId` AS `tikTokId`, `task_tiktok_add_friends_table`.`tikTokName` AS `tikTokName`, `task_tiktok_add_friends_table`.`customerTikTokId` AS `customerTikTokId`, `task_tiktok_add_friends_table`.`customerTikTokName` AS `customerTikTokName`, `task_tiktok_add_friends_table`.`customerPhone` AS `customerPhone`, `task_tiktok_add_friends_table`.`customerRemark` AS `customerRemark`, `task_tiktok_add_friends_table`.`jdPinCode` AS `jdPinCode`, `task_tiktok_add_friends_table`.`jdAccountType` AS `jdAccountType`, `task_tiktok_add_friends_table`.`status` AS `status` from task_tiktok_add_friends_table limit 1", 0);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TaskTiktokAddFriendsModel v3 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                int v1_1;
                com.yunke.repository.db.table.TaskTiktokAddFriendsModel v4_2 = new com.yunke.repository.db.table.TaskTiktokAddFriendsModel();
                if (!v2_2.isNull(0)) {
                    v1_1 = v2_2.getString(0);
                } else {
                    v1_1 = 0;
                }
                int v1_3;
                v4_2.setTikTokId(v1_1);
                if (!v2_2.isNull(1)) {
                    v1_3 = v2_2.getString(1);
                } else {
                    v1_3 = 0;
                }
                int v1_5;
                v4_2.setTikTokName(v1_3);
                if (!v2_2.isNull(2)) {
                    v1_5 = v2_2.getString(2);
                } else {
                    v1_5 = 0;
                }
                int v1_7;
                v4_2.setCustomerTikTokId(v1_5);
                if (!v2_2.isNull(3)) {
                    v1_7 = v2_2.getString(3);
                } else {
                    v1_7 = 0;
                }
                int v1_9;
                v4_2.setCustomerTikTokName(v1_7);
                if (!v2_2.isNull(4)) {
                    v1_9 = v2_2.getString(4);
                } else {
                    v1_9 = 0;
                }
                int v1_11;
                v4_2.setCustomerPhone(v1_9);
                if (!v2_2.isNull(5)) {
                    v1_11 = v2_2.getString(5);
                } else {
                    v1_11 = 0;
                }
                int v1_13;
                v4_2.setCustomerRemark(v1_11);
                if (!v2_2.isNull(6)) {
                    v1_13 = v2_2.getString(6);
                } else {
                    v1_13 = 0;
                }
                v4_2.setJdPinCode(v1_13);
                if (!v2_2.isNull(7)) {
                    v3 = v2_2.getString(7);
                } else {
                }
                v4_2.setJdAccountType(v3);
                v4_2.setStatus(v2_2.getInt(8));
                v3 = v4_2;
            }
        } catch (int v1_15) {
            v2_2.close();
            v0_1.release();
            throw v1_15;
        }
        v2_2.close();
        v0_1.release();
        return v3;
    }

    public void taskTiktokDelete(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTaskTiktokDelete.acquire();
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
            this.__preparedStmtOfTaskTiktokDelete.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfTaskTiktokDelete.release(v0_2);
            throw v3_4;
        }
    }
}
