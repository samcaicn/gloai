package com.yunke.repository.db.dao;
public final class AutoReplyGroupDao_Impl implements com.yunke.repository.db.dao.AutoReplyGroupDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAutoReplyGroupModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyGroupQueryGroupAddCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyGroupQueryGroupDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyGroupQueryGroupUpdatePid;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyGroupQueryGroupUpdateSwitch;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyGroupUpdate;

    public AutoReplyGroupDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAutoReplyGroupModel = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$1(this, p2);
        this.__preparedStmtOfAutoReplyGroupQueryGroupAddCount = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$2(this, p2);
        this.__preparedStmtOfAutoReplyGroupQueryGroupDelete = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$3(this, p2);
        this.__preparedStmtOfAutoReplyGroupQueryGroupUpdateSwitch = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$4(this, p2);
        this.__preparedStmtOfAutoReplyGroupUpdate = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$5(this, p2);
        this.__preparedStmtOfAutoReplyGroupQueryGroupUpdatePid = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl$6(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AutoReplyGroupDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGetDefaultModel(String p20, String p21, long p22)
    {
        com.yunke.repository.db.table.AutoReplyGroupModel v5_1 = androidx.room.RoomSQLiteQuery.acquire("select * from auto_reply_group_table where groupName=? and userId=? and messageSwitch and ( startTime<=0 or endTime<=0 or (startTime <= endTime and ? BETWEEN startTime and endTime) or (startTime > endTime AND (? >= startTime OR? <= endTime)) ) ", 5);
        if (p20 != null) {
            v5_1.bindString(1, p20);
        } else {
            v5_1.bindNull(1);
        }
        if (p21 != null) {
            v5_1.bindString(2, p21);
        } else {
            v5_1.bindNull(2);
        }
        v5_1.bindLong(3, p22);
        v5_1.bindLong(4, p22);
        v5_1.bindLong(5, p22);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4 = androidx.room.util.DBUtil.query(this.__db, v5_1, 0, 0);
        try {
            int v0_36 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "id");
            com.yunke.repository.db.DataConverters v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "userId");
            long v8_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "groupName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "wechatLabel");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "suffix");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "count");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "messageSwitch");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "createTime");
            boolean v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "updateTime");
            com.yunke.repository.db.table.AutoReplyGroupModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "sendTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "library");
            androidx.room.RoomSQLiteQuery v17 = v5_1;
            try {
                com.yunke.repository.db.table.AutoReplyGroupModel v3_1;
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "largeLanguageModel");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "pid");
                com.yunke.repository.db.table.AutoReplyGroupModel v5_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4, "source");
            } catch (int v0_33) {
                v4.close();
                v17.release();
                throw v0_33;
            }
            if (!v4.moveToFirst()) {
                v3_1 = 0;
            } else {
                int v0_39;
                int v18_1 = v5_7;
                com.yunke.repository.db.table.AutoReplyGroupModel v5_9 = new com.yunke.repository.db.table.AutoReplyGroupModel();
                v5_9.setId(v4.getInt(v0_36));
                if (!v4.isNull(v6_2)) {
                    v0_39 = v4.getString(v6_2);
                } else {
                    v0_39 = 0;
                }
                int v0_1;
                v5_9.setUserId(v0_39);
                if (!v4.isNull(v8_6)) {
                    v0_1 = v4.getString(v8_6);
                } else {
                    v0_1 = 0;
                }
                int v0_3;
                v5_9.setGroupName(v0_1);
                v5_9.setStartTime(v4.getLong(v9_1));
                v5_9.setEndTime(v4.getLong(v10_1));
                if (!v4.isNull(v11_1)) {
                    v0_3 = v4.getString(v11_1);
                } else {
                    v0_3 = 0;
                }
                int v0_6;
                v5_9.setWechatLabel(v0_3);
                if (!v4.isNull(v12_1)) {
                    v0_6 = v4.getString(v12_1);
                } else {
                    v0_6 = 0;
                }
                int v0_9;
                v5_9.setSuffix(v0_6);
                v5_9.setCount(v4.getLong(v13_1));
                if (!v4.isNull(v14_1)) {
                    v0_9 = Integer.valueOf(v4.getInt(v14_1));
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                if (v0_9 != 0) {
                    int v16;
                    if (v0_9.intValue() == 0) {
                        v16 = 0;
                    } else {
                        v16 = 1;
                    }
                    v0_11 = Boolean.valueOf(v16);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_9.setMessageSwitch(v0_11);
                if (!v4.isNull(v15_1)) {
                    v0_13 = Long.valueOf(v4.getLong(v15_1));
                } else {
                    v0_13 = 0;
                }
                int v0_17;
                v5_9.setCreateTime(this.__dataConverters.fromTimestamp(v0_13));
                if (!v4.isNull(v2_7)) {
                    v0_17 = Long.valueOf(v4.getLong(v2_7));
                } else {
                    v0_17 = 0;
                }
                int v0_21;
                v5_9.setUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v4.isNull(v3_5)) {
                    v0_21 = Integer.valueOf(v4.getInt(v3_5));
                } else {
                    v0_21 = 0;
                }
                int v0_25;
                v5_9.setSendTime(v0_21);
                if (!v4.isNull(v7_1)) {
                    v0_25 = Integer.valueOf(v4.getInt(v7_1));
                } else {
                    v0_25 = 0;
                }
                int v0_28;
                v5_9.setLibrary(v0_25);
                int v0_26 = v22_1;
                if (!v4.isNull(v0_26)) {
                    v0_28 = Integer.valueOf(v4.getInt(v0_26));
                } else {
                    v0_28 = 0;
                }
                int v0_30;
                v5_9.setLargeLanguageModel(v0_28);
                int v0_29 = v23;
                if (!v4.isNull(v0_29)) {
                    v0_30 = v4.getString(v0_29);
                } else {
                    v0_30 = 0;
                }
                com.yunke.repository.db.table.AutoReplyGroupModel v3_0;
                v5_9.setPid(v0_30);
                int v0_31 = v18_1;
                if (!v4.isNull(v0_31)) {
                    v3_0 = v4.getString(v0_31);
                } else {
                    v3_0 = 0;
                }
                v5_9.setSource(v3_0);
                v3_1 = v5_9;
            }
            v4.close();
            v17.release();
            return v3_1;
        } catch (int v0_33) {
            v17 = v5_1;
        }
    }

    public String autoReplyGetIdSuffix(String p4, int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select suffix from auto_reply_group_table  where userId=? and id=?", 2);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p5));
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

    public long autoReplyGroupInsert(com.yunke.repository.db.table.AutoReplyGroupModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAutoReplyGroupModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public long autoReplyGroupQueryCount(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT EXISTS(SELECT 1 FROM auto_reply_group_table WHERE userId = ?)", 1);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            long v1_4;
            if (!v4_1.moveToFirst()) {
                v1_4 = 0;
            } else {
                v1_4 = v4_1.getLong(0);
            }
        } catch (long v1_3) {
            v4_1.close();
            v0_1.release();
            throw v1_3;
        }
        v4_1.close();
        v0_1.release();
        return v1_4;
    }

    public void autoReplyGroupQueryGroupAddCount(int p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyGroupQueryGroupAddCount.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupAddCount.release(v0_2);
            return;
        } catch (Throwable v5_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupAddCount.release(v0_2);
            throw v5_5;
        }
    }

    public void autoReplyGroupQueryGroupDelete(int p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyGroupQueryGroupDelete.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupDelete.release(v0_2);
            return;
        } catch (Throwable v5_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupDelete.release(v0_2);
            throw v5_5;
        }
    }

    public com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGroupQueryGroupId(int p22, String p23)
    {
        com.yunke.repository.db.table.AutoReplyGroupModel v2_1 = androidx.room.RoomSQLiteQuery.acquire("select * from auto_reply_group_table where id=? and userId=?", 2);
        v2_1.bindLong(1, ((long) p22));
        if (p23 != null) {
            v2_1.bindString(2, p23);
        } else {
            v2_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "id");
            long v7_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "groupName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "wechatLabel");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "suffix");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "count");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "messageSwitch");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "createTime");
            boolean v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "updateTime");
            com.yunke.repository.db.table.AutoReplyGroupModel v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "sendTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "library");
            androidx.room.RoomSQLiteQuery v17 = v2_1;
            try {
                com.yunke.repository.db.table.AutoReplyGroupModel v4_2;
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "largeLanguageModel");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "pid");
                com.yunke.repository.db.table.AutoReplyGroupModel v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "source");
            } catch (int v0_31) {
                v5.close();
                v17.release();
                throw v0_31;
            }
            if (!v5.moveToFirst()) {
                v4_2 = 0;
            } else {
                int v0_35;
                int v20_1 = v2_7;
                com.yunke.repository.db.table.AutoReplyGroupModel v2_9 = new com.yunke.repository.db.table.AutoReplyGroupModel();
                v2_9.setId(v5.getInt(v0_32));
                if (!v5.isNull(v7_6)) {
                    v0_35 = v5.getString(v7_6);
                } else {
                    v0_35 = 0;
                }
                int v0_37;
                v2_9.setUserId(v0_35);
                if (!v5.isNull(v8_1)) {
                    v0_37 = v5.getString(v8_1);
                } else {
                    v0_37 = 0;
                }
                int v0_2;
                v2_9.setGroupName(v0_37);
                v2_9.setStartTime(v5.getLong(v9_1));
                v2_9.setEndTime(v5.getLong(v10_1));
                if (!v5.isNull(v11_1)) {
                    v0_2 = v5.getString(v11_1);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v2_9.setWechatLabel(v0_2);
                if (!v5.isNull(v12_1)) {
                    v0_4 = v5.getString(v12_1);
                } else {
                    v0_4 = 0;
                }
                int v0_7;
                v2_9.setSuffix(v0_4);
                v2_9.setCount(v5.getLong(v13_1));
                if (!v5.isNull(v14_1)) {
                    v0_7 = Integer.valueOf(v5.getInt(v14_1));
                } else {
                    v0_7 = 0;
                }
                int v0_10;
                if (v0_7 != 0) {
                    int v16;
                    if (v0_7.intValue() == 0) {
                        v16 = 0;
                    } else {
                        v16 = 1;
                    }
                    v0_10 = Boolean.valueOf(v16);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v2_9.setMessageSwitch(v0_10);
                if (!v5.isNull(v15_1)) {
                    v0_12 = Long.valueOf(v5.getLong(v15_1));
                } else {
                    v0_12 = 0;
                }
                int v0_16;
                v2_9.setCreateTime(this.__dataConverters.fromTimestamp(v0_12));
                if (!v5.isNull(v3_7)) {
                    v0_16 = Long.valueOf(v5.getLong(v3_7));
                } else {
                    v0_16 = 0;
                }
                int v0_20;
                v2_9.setUpdateTime(this.__dataConverters.fromTimestamp(v0_16));
                if (!v5.isNull(v4_4)) {
                    v0_20 = Integer.valueOf(v5.getInt(v4_4));
                } else {
                    v0_20 = 0;
                }
                int v0_23;
                v2_9.setSendTime(v0_20);
                if (!v5.isNull(v6_1)) {
                    v0_23 = Integer.valueOf(v5.getInt(v6_1));
                } else {
                    v0_23 = 0;
                }
                int v0_26;
                v2_9.setLibrary(v0_23);
                int v0_24 = v18;
                if (!v5.isNull(v0_24)) {
                    v0_26 = Integer.valueOf(v5.getInt(v0_24));
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v2_9.setLargeLanguageModel(v0_26);
                int v0_27 = v19;
                if (!v5.isNull(v0_27)) {
                    v0_28 = v5.getString(v0_27);
                } else {
                    v0_28 = 0;
                }
                com.yunke.repository.db.table.AutoReplyGroupModel v4_1;
                v2_9.setPid(v0_28);
                int v0_29 = v20_1;
                if (!v5.isNull(v0_29)) {
                    v4_1 = v5.getString(v0_29);
                } else {
                    v4_1 = 0;
                }
                v2_9.setSource(v4_1);
                v4_2 = v2_9;
            }
            v5.close();
            v17.release();
            return v4_2;
        } catch (int v0_31) {
            v17 = v2_1;
        }
    }

    public com.yunke.repository.db.table.AutoReplyGroupModel autoReplyGroupQueryGroupName(String p22, String p23)
    {
        com.yunke.repository.db.table.AutoReplyGroupModel v3_1 = androidx.room.RoomSQLiteQuery.acquire("select * from auto_reply_group_table where groupName=? and userId=?", 2);
        if (p22 != null) {
            v3_1.bindString(1, p22);
        } else {
            v3_1.bindNull(1);
        }
        if (p23 != null) {
            v3_1.bindString(2, p23);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            long v7_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "groupName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "startTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "endTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatLabel");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "suffix");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "count");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "messageSwitch");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
            boolean v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            com.yunke.repository.db.table.AutoReplyGroupModel v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendTime");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "library");
            androidx.room.RoomSQLiteQuery v17 = v3_1;
            try {
                com.yunke.repository.db.table.AutoReplyGroupModel v4_2;
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "largeLanguageModel");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "pid");
                com.yunke.repository.db.table.AutoReplyGroupModel v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
            } catch (int v0_30) {
                v6.close();
                v17.release();
                throw v0_30;
            }
            if (!v6.moveToFirst()) {
                v4_2 = 0;
            } else {
                int v0_35;
                int v20_1 = v3_7;
                com.yunke.repository.db.table.AutoReplyGroupModel v3_9 = new com.yunke.repository.db.table.AutoReplyGroupModel();
                v3_9.setId(v6.getInt(v0_32));
                if (!v6.isNull(v7_6)) {
                    v0_35 = v6.getString(v7_6);
                } else {
                    v0_35 = 0;
                }
                int v0_37;
                v3_9.setUserId(v0_35);
                if (!v6.isNull(v8_1)) {
                    v0_37 = v6.getString(v8_1);
                } else {
                    v0_37 = 0;
                }
                int v0_2;
                v3_9.setGroupName(v0_37);
                v3_9.setStartTime(v6.getLong(v9_1));
                v3_9.setEndTime(v6.getLong(v10_1));
                if (!v6.isNull(v11_1)) {
                    v0_2 = v6.getString(v11_1);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v3_9.setWechatLabel(v0_2);
                if (!v6.isNull(v12_1)) {
                    v0_4 = v6.getString(v12_1);
                } else {
                    v0_4 = 0;
                }
                int v0_7;
                v3_9.setSuffix(v0_4);
                v3_9.setCount(v6.getLong(v13_1));
                if (!v6.isNull(v14_1)) {
                    v0_7 = Integer.valueOf(v6.getInt(v14_1));
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                if (v0_7 != 0) {
                    int v16;
                    if (v0_7.intValue() == 0) {
                        v16 = 0;
                    } else {
                        v16 = 1;
                    }
                    v0_9 = Boolean.valueOf(v16);
                } else {
                    v0_9 = 0;
                }
                int v0_12;
                v3_9.setMessageSwitch(v0_9);
                if (!v6.isNull(v15_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v15_1));
                } else {
                    v0_12 = 0;
                }
                int v0_15;
                v3_9.setCreateTime(this.__dataConverters.fromTimestamp(v0_12));
                if (!v6.isNull(v2_7)) {
                    v0_15 = Long.valueOf(v6.getLong(v2_7));
                } else {
                    v0_15 = 0;
                }
                int v0_20;
                v3_9.setUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6.isNull(v4_5)) {
                    v0_20 = Integer.valueOf(v6.getInt(v4_5));
                } else {
                    v0_20 = 0;
                }
                int v0_23;
                v3_9.setSendTime(v0_20);
                if (!v6.isNull(v5_1)) {
                    v0_23 = Integer.valueOf(v6.getInt(v5_1));
                } else {
                    v0_23 = 0;
                }
                int v0_26;
                v3_9.setLibrary(v0_23);
                int v0_24 = v18;
                if (!v6.isNull(v0_24)) {
                    v0_26 = Integer.valueOf(v6.getInt(v0_24));
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v3_9.setLargeLanguageModel(v0_26);
                int v0_27 = v19;
                if (!v6.isNull(v0_27)) {
                    v0_28 = v6.getString(v0_27);
                } else {
                    v0_28 = 0;
                }
                com.yunke.repository.db.table.AutoReplyGroupModel v4_1;
                v3_9.setPid(v0_28);
                int v0_29 = v20_1;
                if (!v6.isNull(v0_29)) {
                    v4_1 = v6.getString(v0_29);
                } else {
                    v4_1 = 0;
                }
                v3_9.setSource(v4_1);
                v4_2 = v3_9;
            }
            v6.close();
            v17.release();
            return v4_2;
        } catch (int v0_30) {
            v17 = v3_1;
        }
    }

    public long autoReplyGroupQueryGroupQueryCount(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select SUM(count) from auto_reply_group_table where userId=? ", 1);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            long v1_4;
            if (!v4_1.moveToFirst()) {
                v1_4 = 0;
            } else {
                v1_4 = v4_1.getLong(0);
            }
        } catch (long v1_3) {
            v4_1.close();
            v0_1.release();
            throw v1_3;
        }
        v4_1.close();
        v0_1.release();
        return v1_4;
    }

    public void autoReplyGroupQueryGroupUpdatePid(String p4, int p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyGroupQueryGroupUpdatePid.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupUpdatePid.release(v0_2);
            return;
        } catch (Throwable v4_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupUpdatePid.release(v0_2);
            throw v4_6;
        }
    }

    public void autoReplyGroupQueryGroupUpdateSwitch(boolean p4, java.util.Date p5, int p6, String p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyGroupQueryGroupUpdateSwitch.acquire();
        v0_2.bindLong(1, ((long) p4));
        Throwable v4_1 = this.__dataConverters.dateToTimestamp(p5);
        if (v4_1 != null) {
            v0_2.bindLong(2, v4_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, ((long) p6));
        if (p7 != null) {
            v0_2.bindString(4, p7);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupUpdateSwitch.release(v0_2);
            return;
        } catch (Throwable v4_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupQueryGroupUpdateSwitch.release(v0_2);
            throw v4_8;
        }
    }

    public java.util.List autoReplyGroupQueryScheme(String p21, int p22, int p23)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("select g.id,g.groupName,g.messageSwitch,g.startTime,g.endTime,g.count from auto_reply_group_table g  where g.userid=? order by g.createTime desc limit ? offset ? ", 3);
        if (p21 != null) {
            v2_1.bindString(1, p21);
        } else {
            v2_1.bindNull(1);
        }
        v2_1.bindLong(2, ((long) p23));
        v2_1.bindLong(3, ((long) p22));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_5 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            java.util.ArrayList v8_1 = new java.util.ArrayList(v5_5.getCount());
        } catch (Throwable v0_3) {
            v5_5.close();
            v2_1.release();
            throw v0_3;
        }
        while (v5_5.moveToNext()) {
            String v12;
            int v11 = v5_5.getInt(0);
            if (!v5_5.isNull(1)) {
                v12 = v5_5.getString(1);
            } else {
                v12 = 0;
            }
            int v13;
            if (v5_5.getInt(2) == 0) {
                v13 = 0;
            } else {
                v13 = 1;
            }
            v8_1.add(new com.yunke.repository.db.table.AutoReplySchemeModel(v11, v12, v13, v5_5.getLong(3), v5_5.getLong(4), v5_5.getLong(5)));
        }
        v5_5.close();
        v2_1.release();
        return v8_1;
    }

    public void autoReplyGroupUpdate(String p5, long p6, long p8, String p10, String p11, boolean p12, java.util.Date p13, int p14, String p15, int p16, int p17, int p18, String p19)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v2_2 = this.__preparedStmtOfAutoReplyGroupUpdate.acquire();
        if (p5 != null) {
            v2_2.bindString(1, p5);
        } else {
            v2_2.bindNull(1);
        }
        v2_2.bindLong(2, p6);
        v2_2.bindLong(3, p8);
        if (p10 != null) {
            v2_2.bindString(4, p10);
        } else {
            v2_2.bindNull(4);
        }
        if (p11 != null) {
            v2_2.bindString(5, p11);
        } else {
            v2_2.bindNull(5);
        }
        v2_2.bindLong(6, ((long) p12));
        Throwable v5_7 = this.__dataConverters.dateToTimestamp(p13);
        if (v5_7 != null) {
            v2_2.bindLong(7, v5_7.longValue());
        } else {
            v2_2.bindNull(7);
        }
        v2_2.bindLong(8, ((long) p16));
        v2_2.bindLong(9, ((long) p17));
        v2_2.bindLong(10, ((long) p18));
        if (p19 != null) {
            v2_2.bindString(11, p19);
        } else {
            v2_2.bindNull(11);
        }
        v2_2.bindLong(12, ((long) p14));
        if (p15 != null) {
            v2_2.bindString(13, p15);
        } else {
            v2_2.bindNull(13);
        }
        this.__db.beginTransaction();
        try {
            v2_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupUpdate.release(v2_2);
            return;
        } catch (Throwable v0) {
            Throwable v5_18 = v0;
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyGroupUpdate.release(v2_2);
            throw v5_18;
        }
    }

    public java.util.List getsss(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select mes.message from auto_reply_group_table gp join auto_reply_keywords_table keys join auto_reply_message_table mes where gp.messageSwitch and (keys.accurateWords=? or keys.fuzzyWords like \'%\' || ? || \'%\' ) and mes.groupId=gp.id ", 2);
        if (p6 != null) {
            v0_1.bindString(1, p6);
        } else {
            v0_1.bindNull(1);
        }
        if (p6 != null) {
            v0_1.bindString(2, p6);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList(v6_3.getCount());
        } catch (Throwable v1_2) {
            v6_3.close();
            v0_1.release();
            throw v1_2;
        }
        while (v6_3.moveToNext()) {
            String v4_3;
            if (!v6_3.isNull(0)) {
                v4_3 = v6_3.getString(0);
            } else {
                v4_3 = 0;
            }
            v3_1.add(v4_3);
        }
        v6_3.close();
        v0_1.release();
        return v3_1;
    }
}
