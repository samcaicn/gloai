package com.yunke.repository.db.dao;
public final class WechatRoomMsgDao_Impl implements com.yunke.repository.db.dao.WechatRoomMsgDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatRoomMsgModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateSelectById;

    public WechatRoomMsgDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfWechatRoomMsgModel = new com.yunke.repository.db.dao.WechatRoomMsgDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateSelectById = new com.yunke.repository.db.dao.WechatRoomMsgDao_Impl$2(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.WechatRoomMsgDao_Impl$3(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            throw v1_2;
        }
    }

    public java.util.List getAccountsAll()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `wechat_room_msg_all`.`id` AS `id`, `wechat_room_msg_all`.`msgId` AS `msgId`, `wechat_room_msg_all`.`roomId` AS `roomId`, `wechat_room_msg_all`.`roomName` AS `roomName`, `wechat_room_msg_all`.`sendId` AS `sendId`, `wechat_room_msg_all`.`sendName` AS `sendName`, `wechat_room_msg_all`.`content` AS `content`, `wechat_room_msg_all`.`contentReply` AS `contentReply`, `wechat_room_msg_all`.`isSend` AS `isSend`, `wechat_room_msg_all`.`time` AS `time` FROM wechat_room_msg_all", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_5) {
            v5.close();
            v3.release();
            throw v0_5;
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
            String v12_1;
            if (!v5.isNull(4)) {
                v12_1 = v5.getString(4);
            } else {
                v12_1 = 0;
            }
            String v13_1;
            if (!v5.isNull(5)) {
                v13_1 = v5.getString(5);
            } else {
                v13_1 = 0;
            }
            String v14_1;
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
            int v16;
            if (v5.getInt(8) == 0) {
                v16 = 0;
            } else {
                v16 = 1;
            }
            v0_2.add(new com.yunke.repository.db.table.WechatRoomMsgModel(v8, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16, v5.getLong(9)));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public long insertAppInstanceModel(com.yunke.repository.db.table.WechatRoomMsgModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWechatRoomMsgModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public void updateSelectById(String p4, boolean p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateSelectById.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateSelectById.release(v0_2);
            return;
        } catch (Throwable v4_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateSelectById.release(v0_2);
            throw v4_5;
        }
    }
}
