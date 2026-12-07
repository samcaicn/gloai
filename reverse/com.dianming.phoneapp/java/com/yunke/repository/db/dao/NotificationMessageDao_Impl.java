package com.yunke.repository.db.dao;
public final class NotificationMessageDao_Impl implements com.yunke.repository.db.dao.NotificationMessageDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfNotificationMessageModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNotificationMessageModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllExceptionMessages;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteExceptionMessagesByInstance;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteExceptionMessagesByTimeRange;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteFailedMessages;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteMessagesByExceptionType;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteNotificationMessageById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOldMessages;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteOldUnmanagedMessages;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfIncrementFailCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfResetFailCount;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfNotificationMessageModel;

    public NotificationMessageDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfNotificationMessageModel = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$1(this, p2);
        this.__deletionAdapterOfNotificationMessageModel = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$2(this, p2);
        this.__updateAdapterOfNotificationMessageModel = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteNotificationMessageById = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteOldMessages = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteMessagesByExceptionType = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$6(this, p2);
        this.__preparedStmtOfDeleteAllExceptionMessages = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$7(this, p2);
        this.__preparedStmtOfDeleteExceptionMessagesByTimeRange = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$8(this, p2);
        this.__preparedStmtOfDeleteExceptionMessagesByInstance = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$9(this, p2);
        this.__preparedStmtOfIncrementFailCount = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$10(this, p2);
        this.__preparedStmtOfResetFailCount = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$11(this, p2);
        this.__preparedStmtOfDeleteFailedMessages = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$12(this, p2);
        this.__preparedStmtOfDeleteOldUnmanagedMessages = new com.yunke.repository.db.dao.NotificationMessageDao_Impl$13(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int checkDuplicateMessage(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("\n        SELECT COUNT(*) FROM notification_message_table \n        WHERE compositeKey = ? \n        AND messageContent = ?\n    ", 2);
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

    public int deleteAllExceptionMessages()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAllExceptionMessages.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllExceptionMessages.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllExceptionMessages.release(v0_2);
            throw v1_0;
        }
    }

    public int deleteExceptionMessagesByInstance(int p5, int p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteExceptionMessagesByInstance.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, ((long) p6));
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteExceptionMessagesByInstance.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteExceptionMessagesByInstance.release(v0_2);
            throw v5_3;
        }
    }

    public int deleteExceptionMessagesByTimeRange(int p5, long p6, long p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteExceptionMessagesByTimeRange.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, p6);
        v0_2.bindLong(3, p8);
        this.__db.beginTransaction();
        try {
            Throwable v5_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteExceptionMessagesByTimeRange.release(v0_2);
            return v5_3;
        } catch (Throwable v5_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteExceptionMessagesByTimeRange.release(v0_2);
            throw v5_4;
        }
    }

    public int deleteFailedMessages()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteFailedMessages.acquire();
        this.__db.beginTransaction();
        try {
            Throwable v1_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteFailedMessages.release(v0_2);
            return v1_2;
        } catch (Throwable v1_0) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteFailedMessages.release(v0_2);
            throw v1_0;
        }
    }

    public int deleteMessagesByExceptionType(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteMessagesByExceptionType.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            Throwable v5_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteMessagesByExceptionType.release(v0_2);
            return v5_1;
        } catch (Throwable v5_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteMessagesByExceptionType.release(v0_2);
            throw v5_2;
        }
    }

    public int deleteNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__deletionAdapterOfNotificationMessageModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int deleteNotificationMessageById(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteNotificationMessageById.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            Throwable v5_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteNotificationMessageById.release(v0_2);
            return v5_1;
        } catch (Throwable v5_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteNotificationMessageById.release(v0_2);
            throw v5_2;
        }
    }

    public int deleteOldMessages(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOldMessages.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldMessages.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldMessages.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteOldUnmanagedMessages(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteOldUnmanagedMessages.acquire();
        v0_2.bindLong(1, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldUnmanagedMessages.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteOldUnmanagedMessages.release(v0_2);
            throw v3_2;
        }
    }

    public int getAllExceptionMessageCount()
    {
        int v1_0 = 0;
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE exceptionType > 0", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                v1_0 = v2_2.getInt(0);
            }
        } catch (int v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v1_0;
    }

    public java.util.List getAllExceptionMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE exceptionType > 0 AND failCount < 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public java.util.List getAllNormalMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE exceptionType = 0 AND failCount < 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public java.util.List getAllNotificationMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public java.util.List getAllNotificationMessagesByExceptionType(int p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE exceptionType = ? ORDER BY receiveTime DESC", 1);
        v3_0.bindLong(1, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_4);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_4;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_5 = v18_2;
                String v44;
                if (!v6.isNull(v0_5)) {
                    v44 = v6.getString(v0_5);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_5;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_4 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_9) {
            v16 = v3_0;
        }
    }

    public java.util.List getAllUserIds()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT DISTINCT notificationUserId FROM notification_message_table ORDER BY notificationUserId", 0);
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

    public java.util.List getAllWechatInstanceNumbers()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT DISTINCT wechatInstanceNumber FROM notification_message_table ORDER BY wechatInstanceNumber", 0);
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

    public java.util.List getCloneAppNotificationMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE isCloneApp = 1 AND failCount < 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public int getFailedMessageCount()
    {
        int v1_0 = 0;
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE failCount >= 3", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                v1_0 = v2_2.getInt(0);
            }
        } catch (int v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v1_0;
    }

    public java.util.List getFailedMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE failCount >= 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public java.util.List getFriendVerificationMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE exceptionType = 1 AND failCount < 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public com.yunke.repository.db.table.NotificationMessageModel getLatestFriendVerificationMessage()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE exceptionType = 1 AND failCount < 3 ORDER BY receiveTime DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.NotificationMessageModel v4 = 0;
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            if (v5.moveToFirst()) {
                String v8;
                int v7 = v5.getInt(0);
                if (!v5.isNull(1)) {
                    v8 = v5.getString(1);
                } else {
                    v8 = 0;
                }
                String v9_1;
                if (!v5.isNull(2)) {
                    v9_1 = v5.getString(2);
                } else {
                    v9_1 = 0;
                }
                String v10_1;
                if (!v5.isNull(3)) {
                    v10_1 = v5.getString(3);
                } else {
                    v10_1 = 0;
                }
                String v13_1;
                int v11 = v5.getInt(4);
                int v12 = v5.getInt(5);
                if (!v5.isNull(6)) {
                    v13_1 = v5.getString(6);
                } else {
                    v13_1 = 0;
                }
                String v14_1;
                if (!v5.isNull(7)) {
                    v14_1 = v5.getString(7);
                } else {
                    v14_1 = 0;
                }
                String v15_1;
                if (!v5.isNull(8)) {
                    v15_1 = v5.getString(8);
                } else {
                    v15_1 = 0;
                }
                String v18_1;
                int v16 = v5.getInt(9);
                int v17 = v5.getInt(10);
                if (!v5.isNull(11)) {
                    v18_1 = v5.getString(11);
                } else {
                    v18_1 = 0;
                }
                int v23;
                long v19 = v5.getLong(12);
                long v21 = v5.getLong(13);
                if (v5.getInt(14) == 0) {
                    v23 = 0;
                } else {
                    v23 = 1;
                }
                String v24;
                if (!v5.isNull(15)) {
                    v24 = v5.getString(15);
                } else {
                    v24 = 0;
                }
                int v25 = v5.getInt(16);
                if (!v5.isNull(17)) {
                    v4 = v5.getString(17);
                }
                v4 = new com.yunke.repository.db.table.NotificationMessageModel(v7, v8, v9_1, v10_1, v11, v12, v13_1, v14_1, v15_1, v16, v17, v18_1, v19, v21, v23, v24, v25, v4, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21));
            }
        } catch (int v0_4) {
            v5.close();
            v3.release();
            throw v0_4;
        }
        v5.close();
        v3.release();
        return v4;
    }

    public com.yunke.repository.db.table.NotificationMessageModel getLatestFriendVerificationMessage(int p53)
    {
        int v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE exceptionType = 1 AND failCount < 3 AND saveState = ? ORDER BY receiveTime DESC LIMIT 1", 1);
        v3_0.bindLong(1, ((long) p53));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            int v0_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            com.yunke.repository.db.table.NotificationMessageModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v5_2;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v3_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
            } catch (int v0_24) {
                v6.close();
                v16.release();
                throw v0_24;
            }
            if (!v6.moveToFirst()) {
                v5_2 = 0;
            } else {
                String v27;
                int v26 = v6.getInt(v0_20);
                if (!v6.isNull(v7_1)) {
                    v27 = v6.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6.isNull(v8_1)) {
                    v28 = v6.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v9_1)) {
                    v29 = v6.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v32;
                int v30 = v6.getInt(v10_1);
                int v31 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v32 = v6.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v13_1)) {
                    v33 = v6.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v14_1)) {
                    v34 = v6.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v37;
                int v35 = v6.getInt(v15_1);
                int v36 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v37 = v6.getString(v4_2);
                } else {
                    v37 = 0;
                }
                int v42;
                long v38 = v6.getLong(v5_4);
                long v40 = v6.getLong(v1_4);
                if (v6.getInt(v17) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v0_18 = v18;
                String v43;
                if (!v6.isNull(v0_18)) {
                    v43 = v6.getString(v0_18);
                } else {
                    v43 = 0;
                }
                String v45;
                int v44 = v6.getInt(v19);
                int v0_22 = v20;
                if (!v6.isNull(v0_22)) {
                    v45 = v6.getString(v0_22);
                } else {
                    v45 = 0;
                }
                v5_2 = new com.yunke.repository.db.table.NotificationMessageModel(v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v40, v42, v43, v44, v45, v6.getLong(v21), v6.getLong(v22), v6.getInt(v23), v6.getInt(v3_16));
            }
            v6.close();
            v16.release();
            return v5_2;
        } catch (int v0_24) {
            v16 = v3_0;
        }
    }

    public com.yunke.repository.db.table.NotificationMessageModel getLatestNotificationMessage(int p53, String p54)
    {
        int v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE wechatInstanceNumber = ? AND senderName = ? ORDER BY receiveTime DESC LIMIT 1", 2);
        v2_1.bindLong(1, ((long) p53));
        if (p54 != null) {
            v2_1.bindString(2, p54);
        } else {
            v2_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "messageType");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "exceptionType");
            com.yunke.repository.db.table.NotificationMessageModel v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "groupName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v4_2;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isCloneApp");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "notificationId");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "failCount");
                int v2_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "saveState");
            } catch (int v0_24) {
                v5.close();
                v16.release();
                throw v0_24;
            }
            if (!v5.moveToFirst()) {
                v4_2 = 0;
            } else {
                String v27;
                int v26 = v5.getInt(v0_28);
                if (!v5.isNull(v7_1)) {
                    v27 = v5.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v5.isNull(v8_1)) {
                    v28 = v5.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v5.isNull(v9_1)) {
                    v29 = v5.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v32;
                int v30 = v5.getInt(v10_1);
                int v31 = v5.getInt(v11_1);
                if (!v5.isNull(v12_1)) {
                    v32 = v5.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v5.isNull(v13_1)) {
                    v33 = v5.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v5.isNull(v14_1)) {
                    v34 = v5.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v37;
                int v35 = v5.getInt(v15_1);
                int v36 = v5.getInt(v3_3);
                if (!v5.isNull(v4_4)) {
                    v37 = v5.getString(v4_4);
                } else {
                    v37 = 0;
                }
                int v42;
                long v38 = v5.getLong(v6_1);
                long v40 = v5.getLong(v1_4);
                if (v5.getInt(v17) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v0_19 = v18;
                String v43;
                if (!v5.isNull(v0_19)) {
                    v43 = v5.getString(v0_19);
                } else {
                    v43 = 0;
                }
                String v45;
                int v44 = v5.getInt(v19);
                int v0_22 = v20;
                if (!v5.isNull(v0_22)) {
                    v45 = v5.getString(v0_22);
                } else {
                    v45 = 0;
                }
                v4_2 = new com.yunke.repository.db.table.NotificationMessageModel(v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v40, v42, v43, v44, v45, v5.getLong(v21), v5.getLong(v22), v5.getInt(v23), v5.getInt(v2_17));
            }
            v5.close();
            v16.release();
            return v4_2;
        } catch (int v0_24) {
            v16 = v2_1;
        }
    }

    public java.util.List getMainAppNotificationMessages()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `notification_message_table`.`id` AS `id`, `notification_message_table`.`userId` AS `userId`, `notification_message_table`.`senderName` AS `senderName`, `notification_message_table`.`messageContent` AS `messageContent`, `notification_message_table`.`notificationUserId` AS `notificationUserId`, `notification_message_table`.`wechatInstanceNumber` AS `wechatInstanceNumber`, `notification_message_table`.`compositeKey` AS `compositeKey`, `notification_message_table`.`packageName` AS `packageName`, `notification_message_table`.`originalNotificationKey` AS `originalNotificationKey`, `notification_message_table`.`messageType` AS `messageType`, `notification_message_table`.`exceptionType` AS `exceptionType`, `notification_message_table`.`groupName` AS `groupName`, `notification_message_table`.`receiveTime` AS `receiveTime`, `notification_message_table`.`notificationPostTime` AS `notificationPostTime`, `notification_message_table`.`isCloneApp` AS `isCloneApp`, `notification_message_table`.`userHandle` AS `userHandle`, `notification_message_table`.`notificationId` AS `notificationId`, `notification_message_table`.`remark` AS `remark`, `notification_message_table`.`createTime` AS `createTime`, `notification_message_table`.`updateTime` AS `updateTime`, `notification_message_table`.`failCount` AS `failCount`, `notification_message_table`.`saveState` AS `saveState` FROM notification_message_table WHERE isCloneApp = 0 AND failCount < 3 ORDER BY receiveTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_2) {
            v5.close();
            v3.release();
            throw v0_2;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10_1;
            if (!v5.isNull(2)) {
                v10_1 = v5.getString(2);
            } else {
                v10_1 = 0;
            }
            String v11_1;
            if (!v5.isNull(3)) {
                v11_1 = v5.getString(3);
            } else {
                v11_1 = 0;
            }
            String v14_1;
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            if (!v5.isNull(6)) {
                v14_1 = v5.getString(6);
            } else {
                v14_1 = 0;
            }
            String v15_1;
            if (!v5.isNull(7)) {
                v15_1 = v5.getString(7);
            } else {
                v15_1 = 0;
            }
            String v16_1;
            if (!v5.isNull(8)) {
                v16_1 = v5.getString(8);
            } else {
                v16_1 = 0;
            }
            String v19_1;
            int v17 = v5.getInt(9);
            int v18 = v5.getInt(10);
            if (!v5.isNull(11)) {
                v19_1 = v5.getString(11);
            } else {
                v19_1 = 0;
            }
            int v24;
            long v20 = v5.getLong(12);
            long v22 = v5.getLong(13);
            if (v5.getInt(14) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            String v25;
            if (!v5.isNull(15)) {
                v25 = v5.getString(15);
            } else {
                v25 = 0;
            }
            String v27;
            int v26 = v5.getInt(16);
            if (!v5.isNull(17)) {
                v27 = v5.getString(17);
            } else {
                v27 = 0;
            }
            v0_3.add(new com.yunke.repository.db.table.NotificationMessageModel(v8, v9, v10_1, v11_1, v12, v13, v14_1, v15_1, v16_1, v17, v18, v19_1, v20, v22, v24, v25, v26, v27, v5.getLong(18), v5.getLong(19), v5.getInt(20), v5.getInt(21)));
        }
        v5.close();
        v3.release();
        return v0_3;
    }

    public int getMessageCountByExceptionType(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE exceptionType = ?", 1);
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

    public int getMessageCountByInstanceNumber(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE wechatInstanceNumber = ?", 1);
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

    public int getMessageCountByUserId(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE notificationUserId = ?", 1);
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

    public java.util.List getMessagesByExceptionTypeAndInstance(int p54, int p55)
    {
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE exceptionType = ? AND wechatInstanceNumber = ? AND failCount < 3 ORDER BY receiveTime DESC", 2);
        v3_1.bindLong(1, ((long) p54));
        v3_1.bindLong(2, ((long) p55));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "messageType");
            Throwable v0_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "exceptionType");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationPostTime");
                java.util.ArrayList v3_0 = new java.util.ArrayList(v2_2.getCount());
            } catch (Throwable v0_6) {
                v2_2.close();
                v16.release();
                throw v0_6;
            }
            while (v2_2.moveToNext()) {
                String v28;
                int v27 = v2_2.getInt(v6_1);
                if (!v2_2.isNull(v7_1)) {
                    v28 = v2_2.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v8_1)) {
                    v29 = v2_2.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_2.isNull(v9_1)) {
                    v30 = v2_2.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v2_2.getInt(v10_1);
                int v32 = v2_2.getInt(v11_1);
                if (!v2_2.isNull(v12_1)) {
                    v33 = v2_2.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v2_2.isNull(v13_1)) {
                    v34 = v2_2.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v2_2.isNull(v14_1)) {
                    v35 = v2_2.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v2_2.getInt(v15_1);
                int v37 = v2_2.getInt(v0_11);
                if (!v2_2.isNull(v4_3)) {
                    v38 = v2_2.getString(v4_3);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v2_2.getLong(v5_2);
                int v1_16 = v25_1;
                long v41 = v2_2.getLong(v1_16);
                int v25_0 = v0_11;
                Throwable v0_1 = v17_1;
                if (v2_2.getInt(v0_1) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_1;
                Throwable v0_2 = v18_2;
                String v44;
                if (!v2_2.isNull(v0_2)) {
                    v44 = v2_2.getString(v0_2);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_2;
                Throwable v0_3 = v19;
                String v46;
                int v45 = v2_2.getInt(v0_3);
                v19 = v0_3;
                Throwable v0_4 = v20_2;
                if (!v2_2.isNull(v0_4)) {
                    v46 = v2_2.getString(v0_4);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_4;
                Throwable v0_5 = v21;
                v21 = v0_5;
                Throwable v0_7 = v22;
                v22 = v0_7;
                Throwable v0_8 = v23;
                v23 = v0_8;
                Throwable v0_9 = v24;
                v24 = v0_9;
                v3_0.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v2_2.getLong(v0_5), v2_2.getLong(v0_7), v2_2.getInt(v0_8), v2_2.getInt(v0_9)));
                v0_11 = v25_0;
                v25_1 = v1_16;
            }
            v2_2.close();
            v16.release();
            return v3_0;
        } catch (Throwable v0_6) {
            v16 = v3_1;
        }
    }

    public int getNormalMessageCount()
    {
        int v1_0 = 0;
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE exceptionType = 0", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                v1_0 = v2_2.getInt(0);
            }
        } catch (int v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v1_0;
    }

    public com.yunke.repository.db.table.NotificationMessageModel getNotificationMessageById(int p53)
    {
        int v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE id = ?", 1);
        v3_0.bindLong(1, ((long) p53));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            int v0_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            com.yunke.repository.db.table.NotificationMessageModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v5_2;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v3_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
            } catch (int v0_24) {
                v6.close();
                v16.release();
                throw v0_24;
            }
            if (!v6.moveToFirst()) {
                v5_2 = 0;
            } else {
                String v27;
                int v26 = v6.getInt(v0_20);
                if (!v6.isNull(v7_1)) {
                    v27 = v6.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6.isNull(v8_1)) {
                    v28 = v6.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v9_1)) {
                    v29 = v6.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v32;
                int v30 = v6.getInt(v10_1);
                int v31 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v32 = v6.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v13_1)) {
                    v33 = v6.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v14_1)) {
                    v34 = v6.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v37;
                int v35 = v6.getInt(v15_1);
                int v36 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v37 = v6.getString(v4_2);
                } else {
                    v37 = 0;
                }
                int v42;
                long v38 = v6.getLong(v5_4);
                long v40 = v6.getLong(v1_4);
                if (v6.getInt(v17) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v0_18 = v18;
                String v43;
                if (!v6.isNull(v0_18)) {
                    v43 = v6.getString(v0_18);
                } else {
                    v43 = 0;
                }
                String v45;
                int v44 = v6.getInt(v19);
                int v0_22 = v20;
                if (!v6.isNull(v0_22)) {
                    v45 = v6.getString(v0_22);
                } else {
                    v45 = 0;
                }
                v5_2 = new com.yunke.repository.db.table.NotificationMessageModel(v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v40, v42, v43, v44, v45, v6.getLong(v21), v6.getLong(v22), v6.getInt(v23), v6.getInt(v3_16));
            }
            v6.close();
            v16.release();
            return v5_2;
        } catch (int v0_24) {
            v16 = v3_0;
        }
    }

    public java.util.List getNotificationMessagesByCompositeKey(String p54)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE compositeKey = ? ORDER BY receiveTime DESC", 1);
        if (p54 != null) {
            v2_1.bindString(1, p54);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v2_19 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_5);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v3_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_5;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_4 = v18_2;
                String v44;
                if (!v6.isNull(v0_4)) {
                    v44 = v6.getString(v0_4);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_4;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v2_19.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_5 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v2_19;
        } catch (Throwable v0_9) {
            v16 = v2_1;
        }
    }

    public com.yunke.repository.db.table.NotificationMessageModel getNotificationMessagesByExceptionType(String p53, int p54)
    {
        int v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE userId =? And exceptionType = ?  ORDER BY receiveTime DESC LIMIT 1", 2);
        if (p53 != null) {
            v2_1.bindString(1, p53);
        } else {
            v2_1.bindNull(1);
        }
        v2_1.bindLong(2, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            com.yunke.repository.db.table.NotificationMessageModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v5_3;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v2_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
            } catch (int v0_25) {
                v6.close();
                v16.release();
                throw v0_25;
            }
            if (!v6.moveToFirst()) {
                v5_3 = 0;
            } else {
                String v27;
                int v26 = v6.getInt(v0_29);
                if (!v6.isNull(v7_1)) {
                    v27 = v6.getString(v7_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6.isNull(v8_1)) {
                    v28 = v6.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v9_1)) {
                    v29 = v6.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v32;
                int v30 = v6.getInt(v10_1);
                int v31 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v32 = v6.getString(v12_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v13_1)) {
                    v33 = v6.getString(v13_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v14_1)) {
                    v34 = v6.getString(v14_1);
                } else {
                    v34 = 0;
                }
                String v37;
                int v35 = v6.getInt(v15_1);
                int v36 = v6.getInt(v3_3);
                if (!v6.isNull(v4_1)) {
                    v37 = v6.getString(v4_1);
                } else {
                    v37 = 0;
                }
                int v42;
                long v38 = v6.getLong(v5_5);
                long v40 = v6.getLong(v1_4);
                if (v6.getInt(v17) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v0_20 = v18;
                String v43;
                if (!v6.isNull(v0_20)) {
                    v43 = v6.getString(v0_20);
                } else {
                    v43 = 0;
                }
                String v45;
                int v44 = v6.getInt(v19);
                int v0_23 = v20;
                if (!v6.isNull(v0_23)) {
                    v45 = v6.getString(v0_23);
                } else {
                    v45 = 0;
                }
                v5_3 = new com.yunke.repository.db.table.NotificationMessageModel(v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v40, v42, v43, v44, v45, v6.getLong(v21), v6.getLong(v22), v6.getInt(v23), v6.getInt(v2_17));
            }
            v6.close();
            v16.release();
            return v5_3;
        } catch (int v0_25) {
            v16 = v2_1;
        }
    }

    public java.util.List getNotificationMessagesByExceptionType(int p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE exceptionType = ? AND failCount < 3 ORDER BY receiveTime DESC", 1);
        v3_0.bindLong(1, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_4);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_4;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_5 = v18_2;
                String v44;
                if (!v6.isNull(v0_5)) {
                    v44 = v6.getString(v0_5);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_5;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_4 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_9) {
            v16 = v3_0;
        }
    }

    public java.util.List getNotificationMessagesByInstanceNumber(int p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE wechatInstanceNumber = ? ORDER BY receiveTime DESC", 1);
        v3_0.bindLong(1, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_4);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_4;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_5 = v18_2;
                String v44;
                if (!v6.isNull(v0_5)) {
                    v44 = v6.getString(v0_5);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_5;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_4 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_9) {
            v16 = v3_0;
        }
    }

    public java.util.List getNotificationMessagesBySenderName(String p54)
    {
        java.util.ArrayList v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE senderName = ? ORDER BY receiveTime DESC", 1);
        if (p54 != null) {
            v2_1.bindString(1, p54);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v2_19 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_5);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v3_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_5;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_4 = v18_2;
                String v44;
                if (!v6.isNull(v0_4)) {
                    v44 = v6.getString(v0_4);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_4;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v2_19.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_5 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v2_19;
        } catch (Throwable v0_9) {
            v16 = v2_1;
        }
    }

    public java.util.List getNotificationMessagesByTimeRange(long p52, long p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE receiveTime BETWEEN ? AND ? ORDER BY receiveTime DESC", 2);
        v3_0.bindLong(1, p52);
        v3_0.bindLong(2, p54);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "messageType");
            Throwable v0_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v54_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isCloneApp");
                int v55 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userHandle");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationId");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "failCount");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "saveState");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v2_2.getCount());
            } catch (Throwable v0_6) {
                v2_2.close();
                v16.release();
                throw v0_6;
            }
            while (v2_2.moveToNext()) {
                String v26;
                int v25 = v2_2.getInt(v6_1);
                if (!v2_2.isNull(v7_1)) {
                    v26 = v2_2.getString(v7_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_2.isNull(v8_1)) {
                    v27 = v2_2.getString(v8_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v2_2.isNull(v9_1)) {
                    v28 = v2_2.getString(v9_1);
                } else {
                    v28 = 0;
                }
                String v31;
                int v29 = v2_2.getInt(v10_1);
                int v30 = v2_2.getInt(v11_1);
                if (!v2_2.isNull(v12_1)) {
                    v31 = v2_2.getString(v12_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_2.isNull(v13_1)) {
                    v32 = v2_2.getString(v13_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_2.isNull(v14_1)) {
                    v33 = v2_2.getString(v14_1);
                } else {
                    v33 = 0;
                }
                String v36;
                int v34 = v2_2.getInt(v15_1);
                int v35 = v2_2.getInt(v0_11);
                if (!v2_2.isNull(v4_2)) {
                    v36 = v2_2.getString(v4_2);
                } else {
                    v36 = 0;
                }
                int v41;
                long v37 = v2_2.getLong(v5_2);
                int v1_16 = v23_1;
                long v39 = v2_2.getLong(v1_16);
                int v23_0 = v0_11;
                Throwable v0_1 = v54_1;
                if (v2_2.getInt(v0_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                v54_1 = v0_1;
                Throwable v0_2 = v55;
                String v42;
                if (!v2_2.isNull(v0_2)) {
                    v42 = v2_2.getString(v0_2);
                } else {
                    v42 = 0;
                }
                v55 = v0_2;
                Throwable v0_3 = v17;
                String v44;
                int v43 = v2_2.getInt(v0_3);
                v17 = v0_3;
                Throwable v0_4 = v18_2;
                if (!v2_2.isNull(v0_4)) {
                    v44 = v2_2.getString(v0_4);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_4;
                Throwable v0_5 = v19;
                v19 = v0_5;
                Throwable v0_7 = v20;
                v20 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_9 = v22;
                v22 = v0_9;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v39, v41, v42, v43, v44, v2_2.getLong(v0_5), v2_2.getLong(v0_7), v2_2.getInt(v0_8), v2_2.getInt(v0_9)));
                v0_11 = v23_0;
                v23_1 = v1_16;
            }
            v2_2.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_6) {
            v16 = v3_0;
        }
    }

    public java.util.List getNotificationMessagesByType(int p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE messageType = ? ORDER BY receiveTime DESC", 1);
        v3_0.bindLong(1, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_4);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_4;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_5 = v18_2;
                String v44;
                if (!v6.isNull(v0_5)) {
                    v44 = v6.getString(v0_5);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_5;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_4 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_9) {
            v16 = v3_0;
        }
    }

    public java.util.List getNotificationMessagesByUserId(int p54)
    {
        java.util.ArrayList v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE notificationUserId = ? ORDER BY receiveTime DESC", 1);
        v3_0.bindLong(1, ((long) p54));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "exceptionType");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "receiveTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCloneApp");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userHandle");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationId");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "saveState");
                int v25_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "notificationPostTime");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_9) {
                v6.close();
                v16.release();
                throw v0_9;
            }
            while (v6.moveToNext()) {
                String v28;
                int v27 = v6.getInt(v0_4);
                if (!v6.isNull(v7_1)) {
                    v28 = v6.getString(v7_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6.isNull(v8_1)) {
                    v29 = v6.getString(v8_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v9_1)) {
                    v30 = v6.getString(v9_1);
                } else {
                    v30 = 0;
                }
                String v33;
                int v31 = v6.getInt(v10_1);
                int v32 = v6.getInt(v11_1);
                if (!v6.isNull(v12_1)) {
                    v33 = v6.getString(v12_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v13_1)) {
                    v34 = v6.getString(v13_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v14_1)) {
                    v35 = v6.getString(v14_1);
                } else {
                    v35 = 0;
                }
                String v38;
                int v36 = v6.getInt(v15_1);
                int v37 = v6.getInt(v2_2);
                if (!v6.isNull(v4_2)) {
                    v38 = v6.getString(v4_2);
                } else {
                    v38 = 0;
                }
                int v43;
                long v39 = v6.getLong(v5_2);
                int v1_15 = v25_1;
                long v41 = v6.getLong(v1_15);
                int v25_0 = v0_4;
                Throwable v0_3 = v17_1;
                if (v6.getInt(v0_3) == 0) {
                    v43 = 0;
                } else {
                    v43 = 1;
                }
                v17_1 = v0_3;
                Throwable v0_5 = v18_2;
                String v44;
                if (!v6.isNull(v0_5)) {
                    v44 = v6.getString(v0_5);
                } else {
                    v44 = 0;
                }
                v18_2 = v0_5;
                Throwable v0_6 = v19;
                String v46;
                int v45 = v6.getInt(v0_6);
                v19 = v0_6;
                Throwable v0_7 = v20_2;
                if (!v6.isNull(v0_7)) {
                    v46 = v6.getString(v0_7);
                } else {
                    v46 = 0;
                }
                v20_2 = v0_7;
                Throwable v0_8 = v21;
                v21 = v0_8;
                Throwable v0_10 = v22;
                v22 = v0_10;
                Throwable v0_11 = v23;
                v23 = v0_11;
                Throwable v0_12 = v24;
                v24 = v0_12;
                v3_18.add(new com.yunke.repository.db.table.NotificationMessageModel(v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v41, v43, v44, v45, v46, v6.getLong(v0_8), v6.getLong(v0_10), v6.getInt(v0_11), v6.getInt(v0_12)));
                v0_4 = v25_0;
                v25_1 = v1_15;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (Throwable v0_9) {
            v16 = v3_0;
        }
    }

    public com.yunke.repository.db.table.NotificationMessageModel getRecentSimilarMessage(String p51, String p52, long p53)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n        SELECT * FROM notification_message_table \n        WHERE compositeKey = ? \n        AND messageContent = ? \n        AND receiveTime >= ? \n        ORDER BY receiveTime DESC \n        LIMIT 1\n    ", 3);
        if (p51 != null) {
            v3_1.bindString(1, p51);
        } else {
            v3_1.bindNull(1);
        }
        if (p52 != null) {
            v3_1.bindString(2, p52);
        } else {
            v3_1.bindNull(2);
        }
        v3_1.bindLong(3, p53);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "messageType");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "exceptionType");
            com.yunke.repository.db.table.NotificationMessageModel v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "groupName");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v4_0;
                int v53_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "isCloneApp");
                int v54 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "userHandle");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "notificationId");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "createTime");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "updateTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "failCount");
                int v3_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "saveState");
            } catch (int v0_25) {
                v6_1.close();
                v16.release();
                throw v0_25;
            }
            if (!v6_1.moveToFirst()) {
                v4_0 = 0;
            } else {
                String v25;
                int v24 = v6_1.getInt(v0_29);
                if (!v6_1.isNull(v7_1)) {
                    v25 = v6_1.getString(v7_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v6_1.isNull(v8_1)) {
                    v26 = v6_1.getString(v8_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_1.isNull(v9_1)) {
                    v27 = v6_1.getString(v9_1);
                } else {
                    v27 = 0;
                }
                String v30;
                int v28 = v6_1.getInt(v10_1);
                int v29 = v6_1.getInt(v11_1);
                if (!v6_1.isNull(v12_1)) {
                    v30 = v6_1.getString(v12_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6_1.isNull(v13_1)) {
                    v31 = v6_1.getString(v13_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6_1.isNull(v14_1)) {
                    v32 = v6_1.getString(v14_1);
                } else {
                    v32 = 0;
                }
                String v35;
                int v33 = v6_1.getInt(v15_1);
                int v34 = v6_1.getInt(v2_3);
                if (!v6_1.isNull(v4_5)) {
                    v35 = v6_1.getString(v4_5);
                } else {
                    v35 = 0;
                }
                int v40;
                long v36 = v6_1.getLong(v5_1);
                long v38 = v6_1.getLong(v1_4);
                if (v6_1.getInt(v53_1) == 0) {
                    v40 = 0;
                } else {
                    v40 = 1;
                }
                int v0_19 = v54;
                String v41;
                if (!v6_1.isNull(v0_19)) {
                    v41 = v6_1.getString(v0_19);
                } else {
                    v41 = 0;
                }
                String v43;
                int v42 = v6_1.getInt(v17);
                int v0_22 = v18;
                if (!v6_1.isNull(v0_22)) {
                    v43 = v6_1.getString(v0_22);
                } else {
                    v43 = 0;
                }
                v4_0 = new com.yunke.repository.db.table.NotificationMessageModel(v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v38, v40, v41, v42, v43, v6_1.getLong(v19), v6_1.getLong(v20), v6_1.getInt(v21), v6_1.getInt(v3_17));
            }
            v6_1.close();
            v16.release();
            return v4_0;
        } catch (int v0_25) {
            v16 = v3_1;
        }
    }

    public com.yunke.repository.db.table.NotificationMessageModel getTodayLatestFriendVerificationMessage(int p51, long p52, long p54)
    {
        int v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM notification_message_table WHERE exceptionType = 1 AND failCount < 3 AND saveState = ? AND createTime BETWEEN ? AND ? ORDER BY receiveTime DESC LIMIT 1", 3);
        v3_0.bindLong(1, ((long) p51));
        v3_0.bindLong(2, p52);
        v3_0.bindLong(3, p54);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            String v6_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "senderName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "messageContent");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "notificationUserId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "wechatInstanceNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "compositeKey");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "packageName");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "originalNotificationKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "messageType");
            int v0_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "exceptionType");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupName");
            com.yunke.repository.db.table.NotificationMessageModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "receiveTime");
            boolean v1_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "notificationPostTime");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                com.yunke.repository.db.table.NotificationMessageModel v5_1;
                int v54_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "isCloneApp");
                int v55 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "userHandle");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "notificationId");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "failCount");
                int v3_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "saveState");
            } catch (int v0_10) {
                v2_3.close();
                v16.release();
                throw v0_10;
            }
            if (!v2_3.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v25;
                int v24 = v2_3.getInt(v6_13);
                if (!v2_3.isNull(v7_1)) {
                    v25 = v2_3.getString(v7_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v2_3.isNull(v8_1)) {
                    v26 = v2_3.getString(v8_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_3.isNull(v9_1)) {
                    v27 = v2_3.getString(v9_1);
                } else {
                    v27 = 0;
                }
                String v30;
                int v28 = v2_3.getInt(v10_1);
                int v29 = v2_3.getInt(v11_1);
                if (!v2_3.isNull(v12_1)) {
                    v30 = v2_3.getString(v12_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_3.isNull(v13_1)) {
                    v31 = v2_3.getString(v13_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_3.isNull(v14_1)) {
                    v32 = v2_3.getString(v14_1);
                } else {
                    v32 = 0;
                }
                String v35;
                int v33 = v2_3.getInt(v15_1);
                int v34 = v2_3.getInt(v0_15);
                if (!v2_3.isNull(v4_3)) {
                    v35 = v2_3.getString(v4_3);
                } else {
                    v35 = 0;
                }
                int v40;
                long v36 = v2_3.getLong(v5_5);
                long v38 = v2_3.getLong(v1_4);
                if (v2_3.getInt(v54_1) == 0) {
                    v40 = 0;
                } else {
                    v40 = 1;
                }
                int v0_5 = v55;
                String v41;
                if (!v2_3.isNull(v0_5)) {
                    v41 = v2_3.getString(v0_5);
                } else {
                    v41 = 0;
                }
                String v43;
                int v42 = v2_3.getInt(v17);
                int v0_8 = v18;
                if (!v2_3.isNull(v0_8)) {
                    v43 = v2_3.getString(v0_8);
                } else {
                    v43 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.NotificationMessageModel(v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v38, v40, v41, v42, v43, v2_3.getLong(v19), v2_3.getLong(v20), v2_3.getInt(v21), v2_3.getInt(v3_16));
            }
            v2_3.close();
            v16.release();
            return v5_1;
        } catch (int v0_10) {
            v16 = v3_0;
        }
    }

    public int incrementFailCount(int p4, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfIncrementFailCount.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, ((long) p4));
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfIncrementFailCount.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfIncrementFailCount.release(v0_2);
            throw v4_3;
        }
    }

    public long insertNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfNotificationMessageModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List insertNotificationMessages(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__insertionAdapterOfNotificationMessageModel.insertAndReturnIdsList(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int isCompositeKeyExists(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM notification_message_table WHERE compositeKey = ?", 1);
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

    public int resetFailCount(int p4, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfResetFailCount.acquire();
        v0_2.bindLong(1, p5);
        v0_2.bindLong(2, ((long) p4));
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfResetFailCount.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfResetFailCount.release(v0_2);
            throw v4_3;
        }
    }

    public int updateNotificationMessage(com.yunke.repository.db.table.NotificationMessageModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__updateAdapterOfNotificationMessageModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
