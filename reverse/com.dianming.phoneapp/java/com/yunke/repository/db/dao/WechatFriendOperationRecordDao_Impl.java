package com.yunke.repository.db.dao;
public final class WechatFriendOperationRecordDao_Impl implements com.yunke.repository.db.dao.WechatFriendOperationRecordDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfWechatFriendOperationRecordModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatFriendOperationRecordModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendOperationDeleteSql;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfWechatFriendOperationRecordModelAsWechatFriendOperationRecordModel;

    public WechatFriendOperationRecordDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfWechatFriendOperationRecordModel = new com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl$1(this, p2);
        this.__deletionAdapterOfWechatFriendOperationRecordModel = new com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl$2(this, p2);
        this.__updateAdapterOfWechatFriendOperationRecordModelAsWechatFriendOperationRecordModel = new com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl$3(this, p2);
        this.__preparedStmtOfWechatFriendOperationDeleteSql = new com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl$4(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public varargs void wechatFriendOperationDelete(com.yunke.repository.db.table.WechatFriendOperationRecordModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfWechatFriendOperationRecordModel.handleMultiple(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void wechatFriendOperationDeleteSql()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendOperationDeleteSql.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendOperationDeleteSql.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendOperationDeleteSql.release(v0_2);
            throw v1_2;
        }
    }

    public long wechatFriendOperationInsert(com.yunke.repository.db.table.WechatFriendOperationRecordModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWechatFriendOperationRecordModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List wechatFriendOperationQuerySyncCommunicationTime(String p21)
    {
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.RoomSQLiteQuery.acquire("select *from  wechat_friend_operation_record_table where type=4 and syncTime is null  and userId=? ", 1);
        if (p21 != null) {
            v2_2.bindString(1, p21);
        } else {
            v2_2.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_2, 0, 0);
        try {
            int v0_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "userId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "userWxId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "friendWxId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "type");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "salesProgressId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "contactResultsId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "communicationTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "companyWechat");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "syncTime");
            java.util.ArrayList v15_1 = new java.util.ArrayList(v3_1.getCount());
        } catch (int v0_11) {
            androidx.room.RoomSQLiteQuery v16_0 = v2_2;
            v3_1.close();
            v16_0.release();
            throw v0_11;
        }
        while (v3_1.moveToNext()) {
            int v17;
            int v0_21;
            com.yunke.repository.db.table.WechatFriendOperationRecordModel v4_4 = new com.yunke.repository.db.table.WechatFriendOperationRecordModel();
            if (!v3_1.isNull(v0_20)) {
                v17 = v0_20;
                v0_21 = Integer.valueOf(v3_1.getInt(v0_20));
            } else {
                v17 = v0_20;
                v0_21 = 0;
            }
            int v0_23;
            v4_4.setId(v0_21);
            if (!v3_1.isNull(v5_1)) {
                v0_23 = v3_1.getString(v5_1);
            } else {
                v0_23 = 0;
            }
            int v0_25;
            v4_4.setUserId(v0_23);
            if (!v3_1.isNull(v6_1)) {
                v0_25 = v3_1.getString(v6_1);
            } else {
                v0_25 = 0;
            }
            int v0_28;
            v4_4.setUserWxId(v0_25);
            if (!v3_1.isNull(v7_1)) {
                v0_28 = v3_1.getString(v7_1);
            } else {
                v0_28 = 0;
            }
            int v0_1;
            v4_4.setFriendWxId(v0_28);
            if (!v3_1.isNull(v8_1)) {
                v0_1 = Integer.valueOf(v3_1.getInt(v8_1));
            } else {
                v0_1 = 0;
            }
            int v0_3;
            v4_4.setType(v0_1);
            if (!v3_1.isNull(v9_1)) {
                v0_3 = v3_1.getString(v9_1);
            } else {
                v0_3 = 0;
            }
            int v0_6;
            v4_4.setSalesProgressId(v0_3);
            if (!v3_1.isNull(v10_1)) {
                v0_6 = v3_1.getString(v10_1);
            } else {
                v0_6 = 0;
            }
            int v0_8;
            v4_4.setContactResultsId(v0_6);
            if (!v3_1.isNull(v11_1)) {
                v0_8 = v3_1.getString(v11_1);
            } else {
                v0_8 = 0;
            }
            int v0_10;
            v4_4.setRemark(v0_8);
            if (!v3_1.isNull(v12_1)) {
                v0_10 = Long.valueOf(v3_1.getLong(v12_1));
            } else {
                v0_10 = 0;
            }
            v16_0 = v2_2;
            try {
                int v0_15;
                v4_4.setCommunicationTime(this.__dataConverters.fromTimestamp(v0_10));
            } catch (int v0_11) {
            }
            if (!v3_1.isNull(v13_1)) {
                v0_15 = Integer.valueOf(v3_1.getInt(v13_1));
            } else {
                v0_15 = 0;
            }
            int v0_17;
            v4_4.setCompanyWechat(v0_15);
            if (!v3_1.isNull(v14_1)) {
                v0_17 = Long.valueOf(v3_1.getLong(v14_1));
            } else {
                v0_17 = 0;
            }
            v4_4.setSyncTime(this.__dataConverters.fromTimestamp(v0_17));
            v15_1.add(v4_4);
            v2_2 = v16_0;
            v0_20 = v17;
        }
        androidx.room.RoomSQLiteQuery v16_1 = v2_2;
        v3_1.close();
        v16_1.release();
        return v15_1;
    }

    public com.yunke.repository.db.table.WechatFriendOperationRecordModel wechatFriendOperationQuerySyncUpdateInfo(String p18)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("select *from  wechat_friend_operation_record_table where  syncTime is null  and (type=1 or  type=2 or type=3) and userId=? limit 1", 1);
        if (p18 != null) {
            v2_1.bindString(1, p18);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.WechatFriendOperationRecordModel v4_0 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            java.util.Date v0_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "id");
            com.yunke.repository.db.DataConverters v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "userId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "userWxId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "friendWxId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "type");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "salesProgressId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "contactResultsId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "remark");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "communicationTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "companyWechat");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "syncTime");
        } catch (java.util.Date v0_13) {
            v3_1.close();
            v2_1.release();
            throw v0_13;
        }
        if (v3_1.moveToFirst()) {
            java.util.Date v0_19;
            com.yunke.repository.db.table.WechatFriendOperationRecordModel v15_2 = new com.yunke.repository.db.table.WechatFriendOperationRecordModel();
            if (!v3_1.isNull(v0_17)) {
                v0_19 = Integer.valueOf(v3_1.getInt(v0_17));
            } else {
                v0_19 = 0;
            }
            java.util.Date v0_21;
            v15_2.setId(v0_19);
            if (!v3_1.isNull(v5_3)) {
                v0_21 = v3_1.getString(v5_3);
            } else {
                v0_21 = 0;
            }
            java.util.Date v0_23;
            v15_2.setUserId(v0_21);
            if (!v3_1.isNull(v6_1)) {
                v0_23 = v3_1.getString(v6_1);
            } else {
                v0_23 = 0;
            }
            java.util.Date v0_25;
            v15_2.setUserWxId(v0_23);
            if (!v3_1.isNull(v7_1)) {
                v0_25 = v3_1.getString(v7_1);
            } else {
                v0_25 = 0;
            }
            java.util.Date v0_29;
            v15_2.setFriendWxId(v0_25);
            if (!v3_1.isNull(v8_1)) {
                v0_29 = Integer.valueOf(v3_1.getInt(v8_1));
            } else {
                v0_29 = 0;
            }
            java.util.Date v0_31;
            v15_2.setType(v0_29);
            if (!v3_1.isNull(v9_1)) {
                v0_31 = v3_1.getString(v9_1);
            } else {
                v0_31 = 0;
            }
            java.util.Date v0_2;
            v15_2.setSalesProgressId(v0_31);
            if (!v3_1.isNull(v10_1)) {
                v0_2 = v3_1.getString(v10_1);
            } else {
                v0_2 = 0;
            }
            java.util.Date v0_5;
            v15_2.setContactResultsId(v0_2);
            if (!v3_1.isNull(v11_1)) {
                v0_5 = v3_1.getString(v11_1);
            } else {
                v0_5 = 0;
            }
            java.util.Date v0_7;
            v15_2.setRemark(v0_5);
            if (!v3_1.isNull(v12_1)) {
                v0_7 = Long.valueOf(v3_1.getLong(v12_1));
            } else {
                v0_7 = 0;
            }
            java.util.Date v0_11;
            v15_2.setCommunicationTime(this.__dataConverters.fromTimestamp(v0_7));
            if (!v3_1.isNull(v13_1)) {
                v0_11 = Integer.valueOf(v3_1.getInt(v13_1));
            } else {
                v0_11 = 0;
            }
            v15_2.setCompanyWechat(v0_11);
            if (!v3_1.isNull(v14_1)) {
                v4_0 = Long.valueOf(v3_1.getLong(v14_1));
            } else {
            }
            v15_2.setSyncTime(this.__dataConverters.fromTimestamp(v4_0));
            v4_0 = v15_2;
        }
        v3_1.close();
        v2_1.release();
        return v4_0;
    }

    public int wechatFriendOperationUpdate(com.yunke.repository.db.table.WechatFriendOperationRecordModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__updateAdapterOfWechatFriendOperationRecordModelAsWechatFriendOperationRecordModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
