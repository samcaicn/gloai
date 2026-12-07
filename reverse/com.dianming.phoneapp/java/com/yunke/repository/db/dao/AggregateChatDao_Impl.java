package com.yunke.repository.db.dao;
public final class AggregateChatDao_Impl implements com.yunke.repository.db.dao.AggregateChatDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAggregateChatModel;
    private final com.yunke.repository.db.ListConverters __listConverters;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend_1;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfAggregateChatModel;

    public AggregateChatDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__listConverters = new com.yunke.repository.db.ListConverters();
        this.__db = p2;
        this.__insertionAdapterOfAggregateChatModel = new com.yunke.repository.db.dao.AggregateChatDao_Impl$1(this, p2);
        this.__updateAdapterOfAggregateChatModel = new com.yunke.repository.db.dao.AggregateChatDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend = new com.yunke.repository.db.dao.AggregateChatDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend_1 = new com.yunke.repository.db.dao.AggregateChatDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteTask = new com.yunke.repository.db.dao.AggregateChatDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteTask_1 = new com.yunke.repository.db.dao.AggregateChatDao_Impl$6(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.AggregateChatDao_Impl$7(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AggregateChatDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    static bridge synthetic com.yunke.repository.db.ListConverters b(com.yunke.repository.db.dao.AggregateChatDao_Impl p0)
    {
        return p0.__listConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long aggregateChatInsert(com.yunke.repository.db.table.AggregateChatModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAggregateChatModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public int checkDuplicateMessage(String p4, String p5, String p6, int p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM aggregate_chat_table WHERE id = ? AND msgId = ? AND userId = ? AND wechatType = ?", 4);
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
        if (p6 != 0) {
            v0_1.bindString(3, p6);
        } else {
            v0_1.bindNull(3);
        }
        v0_1.bindLong(4, ((long) p7));
        this.__db.assertNotSuspendingTransaction();
        int v6_1 = 0;
        android.database.Cursor v4_5 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_5.moveToFirst()) {
                v6_1 = v4_5.getInt(0);
            }
        } catch (Throwable v5_3) {
            v4_5.close();
            v0_1.release();
            throw v5_3;
        }
        v4_5.close();
        v0_1.release();
        return v6_1;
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

    public int deleteTask(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteTask_1.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTask_1.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTask_1.release(v0_2);
            throw v3_2;
        }
    }

    public void deleteTask(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteTask.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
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
            this.__preparedStmtOfDeleteTask.release(v0_2);
            return;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteTask.release(v0_2);
            throw v3_5;
        }
    }

    public com.yunke.repository.db.table.AggregateChatModel getAggregateChatNotSend(String p62, String p63)
    {
        int v3_12 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM AGGREGATE_CHAT_TABLE WHERE userId=? AND pushType=? AND isSend==0 AND sendStatus=0 limit 1", 2);
        if (p62 != null) {
            v3_12.bindString(1, p62);
        } else {
            v3_12.bindNull(1);
        }
        if (p63 != null) {
            v3_12.bindString(2, p63);
        } else {
            v3_12.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_12, 0, 0);
        try {
            com.yunke.repository.db.ListConverters v0_30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            long v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "pushType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendType");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "logId");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            boolean v2_18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            com.yunke.repository.db.table.AggregateChatModel v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isOnlyAuto");
            androidx.room.RoomSQLiteQuery v16 = v3_12;
            try {
                com.yunke.repository.db.table.AggregateChatModel v4_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxId");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxAlias");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusPhone");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusRemark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusNickName");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxAlias");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxName");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageNickName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageCompanyNickName");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteInfo");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendName");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendCompanyName");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgContentList");
                int v3_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            } catch (com.yunke.repository.db.ListConverters v0_51) {
                v6.close();
                v16.release();
                throw v0_51;
            }
            if (!v6.moveToFirst()) {
                v4_0 = 0;
            } else {
                String v34;
                int v33 = v6.getInt(v0_30);
                if (!v6.isNull(v7_2)) {
                    v34 = v6.getString(v7_2);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v8_1)) {
                    v35 = v6.getString(v8_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v6.isNull(v9_1)) {
                    v36 = v6.getString(v9_1);
                } else {
                    v36 = 0;
                }
                Integer v37;
                if (!v6.isNull(v10_1)) {
                    v37 = Integer.valueOf(v6.getInt(v10_1));
                } else {
                    v37 = 0;
                }
                Integer v38;
                if (!v6.isNull(v11_1)) {
                    v38 = Integer.valueOf(v6.getInt(v11_1));
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v12_1)) {
                    v39 = v6.getString(v12_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v13_1)) {
                    v40 = v6.getString(v13_1);
                } else {
                    v40 = 0;
                }
                int v41;
                if (v6.getInt(v14_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                com.yunke.repository.db.ListConverters v0_21;
                int v42 = v6.getInt(v15_1);
                if (!v6.isNull(v2_18)) {
                    v0_21 = Long.valueOf(v6.getLong(v2_18));
                } else {
                    v0_21 = 0;
                }
                String v46;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_21);
                int v44 = v6.getInt(v4_5);
                int v45 = v6.getInt(v5_1);
                com.yunke.repository.db.ListConverters v0_22 = v17;
                if (!v6.isNull(v0_22)) {
                    v46 = v6.getString(v0_22);
                } else {
                    v46 = 0;
                }
                com.yunke.repository.db.ListConverters v0_25 = v18;
                String v47;
                if (!v6.isNull(v0_25)) {
                    v47 = v6.getString(v0_25);
                } else {
                    v47 = 0;
                }
                com.yunke.repository.db.ListConverters v0_27 = v19;
                String v48;
                if (!v6.isNull(v0_27)) {
                    v48 = v6.getString(v0_27);
                } else {
                    v48 = 0;
                }
                com.yunke.repository.db.ListConverters v0_29 = v20;
                String v49;
                if (!v6.isNull(v0_29)) {
                    v49 = v6.getString(v0_29);
                } else {
                    v49 = 0;
                }
                com.yunke.repository.db.ListConverters v0_32 = v21;
                String v50;
                if (!v6.isNull(v0_32)) {
                    v50 = v6.getString(v0_32);
                } else {
                    v50 = 0;
                }
                com.yunke.repository.db.ListConverters v0_34 = v22;
                String v51;
                if (!v6.isNull(v0_34)) {
                    v51 = v6.getString(v0_34);
                } else {
                    v51 = 0;
                }
                com.yunke.repository.db.ListConverters v0_36 = v23;
                String v52;
                if (!v6.isNull(v0_36)) {
                    v52 = v6.getString(v0_36);
                } else {
                    v52 = 0;
                }
                com.yunke.repository.db.ListConverters v0_38 = v24;
                String v53;
                if (!v6.isNull(v0_38)) {
                    v53 = v6.getString(v0_38);
                } else {
                    v53 = 0;
                }
                com.yunke.repository.db.ListConverters v0_40 = v25;
                String v54;
                if (!v6.isNull(v0_40)) {
                    v54 = v6.getString(v0_40);
                } else {
                    v54 = 0;
                }
                com.yunke.repository.db.ListConverters v0_42 = v26;
                String v55;
                if (!v6.isNull(v0_42)) {
                    v55 = v6.getString(v0_42);
                } else {
                    v55 = 0;
                }
                com.yunke.repository.db.ListConverters v0_44 = v27;
                String v56;
                if (!v6.isNull(v0_44)) {
                    v56 = v6.getString(v0_44);
                } else {
                    v56 = 0;
                }
                com.yunke.repository.db.ListConverters v0_46 = v28;
                String v57;
                if (!v6.isNull(v0_46)) {
                    v57 = v6.getString(v0_46);
                } else {
                    v57 = 0;
                }
                com.yunke.repository.db.ListConverters v0_48 = v29;
                String v58;
                if (!v6.isNull(v0_48)) {
                    v58 = v6.getString(v0_48);
                } else {
                    v58 = 0;
                }
                com.yunke.repository.db.ListConverters v0_50 = v30;
                com.yunke.repository.db.table.AggregateChatModel v4_2;
                if (!v6.isNull(v0_50)) {
                    v4_2 = v6.getString(v0_50);
                } else {
                    v4_2 = 0;
                }
                v4_0 = new com.yunke.repository.db.table.AggregateChatModel(v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, this.__listConverters.toMsgContentList(v4_2), v6.getInt(v3_10));
            }
            v6.close();
            v16.release();
            return v4_0;
        } catch (com.yunke.repository.db.ListConverters v0_51) {
            v16 = v3_12;
        }
    }

    public com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageFromId(int p62)
    {
        int v3_8 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM aggregate_chat_table WHERE chatId =?", 1);
        v3_8.bindLong(1, ((long) p62));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_8, 0, 0);
        try {
            com.yunke.repository.db.ListConverters v0_18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            long v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "pushType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendType");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "logId");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            boolean v2_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
            com.yunke.repository.db.table.AggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isOnlyAuto");
            androidx.room.RoomSQLiteQuery v16 = v3_8;
            try {
                com.yunke.repository.db.table.AggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxId");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxAlias");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusPhone");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusRemark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusNickName");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxAlias");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxName");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageNickName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageCompanyNickName");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteInfo");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendName");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendCompanyName");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgContentList");
                int v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            } catch (com.yunke.repository.db.ListConverters v0_50) {
                v6.close();
                v16.release();
                throw v0_50;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v34;
                int v33 = v6.getInt(v0_18);
                if (!v6.isNull(v7_2)) {
                    v34 = v6.getString(v7_2);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v8_1)) {
                    v35 = v6.getString(v8_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v6.isNull(v9_1)) {
                    v36 = v6.getString(v9_1);
                } else {
                    v36 = 0;
                }
                Integer v37;
                if (!v6.isNull(v10_1)) {
                    v37 = Integer.valueOf(v6.getInt(v10_1));
                } else {
                    v37 = 0;
                }
                Integer v38;
                if (!v6.isNull(v11_1)) {
                    v38 = Integer.valueOf(v6.getInt(v11_1));
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v12_1)) {
                    v39 = v6.getString(v12_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v13_1)) {
                    v40 = v6.getString(v13_1);
                } else {
                    v40 = 0;
                }
                int v41;
                if (v6.getInt(v14_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                com.yunke.repository.db.ListConverters v0_22;
                int v42 = v6.getInt(v15_1);
                if (!v6.isNull(v2_17)) {
                    v0_22 = Long.valueOf(v6.getLong(v2_17));
                } else {
                    v0_22 = 0;
                }
                String v46;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_22);
                int v44 = v6.getInt(v4_2);
                int v45 = v6.getInt(v5_4);
                com.yunke.repository.db.ListConverters v0_23 = v17;
                if (!v6.isNull(v0_23)) {
                    v46 = v6.getString(v0_23);
                } else {
                    v46 = 0;
                }
                com.yunke.repository.db.ListConverters v0_25 = v18;
                String v47;
                if (!v6.isNull(v0_25)) {
                    v47 = v6.getString(v0_25);
                } else {
                    v47 = 0;
                }
                com.yunke.repository.db.ListConverters v0_27 = v19;
                String v48;
                if (!v6.isNull(v0_27)) {
                    v48 = v6.getString(v0_27);
                } else {
                    v48 = 0;
                }
                com.yunke.repository.db.ListConverters v0_29 = v20;
                String v49;
                if (!v6.isNull(v0_29)) {
                    v49 = v6.getString(v0_29);
                } else {
                    v49 = 0;
                }
                com.yunke.repository.db.ListConverters v0_31 = v21;
                String v50;
                if (!v6.isNull(v0_31)) {
                    v50 = v6.getString(v0_31);
                } else {
                    v50 = 0;
                }
                com.yunke.repository.db.ListConverters v0_33 = v22;
                String v51;
                if (!v6.isNull(v0_33)) {
                    v51 = v6.getString(v0_33);
                } else {
                    v51 = 0;
                }
                com.yunke.repository.db.ListConverters v0_35 = v23;
                String v52;
                if (!v6.isNull(v0_35)) {
                    v52 = v6.getString(v0_35);
                } else {
                    v52 = 0;
                }
                com.yunke.repository.db.ListConverters v0_37 = v24;
                String v53;
                if (!v6.isNull(v0_37)) {
                    v53 = v6.getString(v0_37);
                } else {
                    v53 = 0;
                }
                com.yunke.repository.db.ListConverters v0_39 = v25;
                String v54;
                if (!v6.isNull(v0_39)) {
                    v54 = v6.getString(v0_39);
                } else {
                    v54 = 0;
                }
                com.yunke.repository.db.ListConverters v0_41 = v26;
                String v55;
                if (!v6.isNull(v0_41)) {
                    v55 = v6.getString(v0_41);
                } else {
                    v55 = 0;
                }
                com.yunke.repository.db.ListConverters v0_43 = v27;
                String v56;
                if (!v6.isNull(v0_43)) {
                    v56 = v6.getString(v0_43);
                } else {
                    v56 = 0;
                }
                com.yunke.repository.db.ListConverters v0_45 = v28;
                String v57;
                if (!v6.isNull(v0_45)) {
                    v57 = v6.getString(v0_45);
                } else {
                    v57 = 0;
                }
                com.yunke.repository.db.ListConverters v0_47 = v29;
                String v58;
                if (!v6.isNull(v0_47)) {
                    v58 = v6.getString(v0_47);
                } else {
                    v58 = 0;
                }
                com.yunke.repository.db.ListConverters v0_49 = v30;
                com.yunke.repository.db.table.AggregateChatModel v5_2;
                if (!v6.isNull(v0_49)) {
                    v5_2 = v6.getString(v0_49);
                } else {
                    v5_2 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.AggregateChatModel(v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, this.__listConverters.toMsgContentList(v5_2), v6.getInt(v3_7));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (com.yunke.repository.db.ListConverters v0_50) {
            v16 = v3_8;
        }
    }

    public java.util.List selectPrivateSendMessageInteractionModel(String p64)
    {
        java.util.ArrayList v2_12 = androidx.room.RoomSQLiteQuery.acquire("select * from aggregate_chat_table where userId=?", 1);
        if (p64 != null) {
            v2_12.bindString(1, p64);
        } else {
            v2_12.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_12, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "pushType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendType");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "logId");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
            androidx.room.RoomSQLiteQuery v16 = v2_12;
            try {
                int v17_29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxId");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusWxAlias");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusPhone");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusRemark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "cusNickName");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxAlias");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxName");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageNickName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteMessageCompanyNickName");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "quoteInfo");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendName");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendCompanyName");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgContentList");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isOnlyAuto");
                java.util.ArrayList v2_10 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_20) {
                v6.close();
                v16.release();
                throw v0_20;
            }
            while (v6.moveToNext()) {
                String v35;
                int v34 = v6.getInt(v0_3);
                if (!v6.isNull(v7_1)) {
                    v35 = v6.getString(v7_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v6.isNull(v8_1)) {
                    v36 = v6.getString(v8_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v9_1)) {
                    v37 = v6.getString(v9_1);
                } else {
                    v37 = 0;
                }
                Integer v38;
                if (!v6.isNull(v10_1)) {
                    v38 = Integer.valueOf(v6.getInt(v10_1));
                } else {
                    v38 = 0;
                }
                Integer v39;
                if (!v6.isNull(v11_1)) {
                    v39 = Integer.valueOf(v6.getInt(v11_1));
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v12_1)) {
                    v40 = v6.getString(v12_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v13_1)) {
                    v41 = v6.getString(v13_1);
                } else {
                    v41 = 0;
                }
                int v42;
                if (v6.getInt(v14_1) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v5_21;
                int v43 = v6.getInt(v15_1);
                if (!v6.isNull(v3_3)) {
                    v5_21 = Long.valueOf(v6.getLong(v3_3));
                } else {
                    v5_21 = 0;
                }
                Throwable v62 = v0_3;
                String v47;
                java.util.Date v44_1 = this.__dataConverters.fromTimestamp(v5_21);
                int v45 = v6.getInt(v4_2);
                Throwable v0_5 = v32;
                int v46 = v6.getInt(v0_5);
                int v5_22 = v17_29;
                if (!v6.isNull(v5_22)) {
                    v47 = v6.getString(v5_22);
                } else {
                    v47 = 0;
                }
                v32 = v0_5;
                Throwable v0_6 = v18;
                String v48;
                if (!v6.isNull(v0_6)) {
                    v48 = v6.getString(v0_6);
                } else {
                    v48 = 0;
                }
                v18 = v0_6;
                Throwable v0_7 = v19;
                String v49;
                if (!v6.isNull(v0_7)) {
                    v49 = v6.getString(v0_7);
                } else {
                    v49 = 0;
                }
                v19 = v0_7;
                Throwable v0_8 = v20;
                String v50;
                if (!v6.isNull(v0_8)) {
                    v50 = v6.getString(v0_8);
                } else {
                    v50 = 0;
                }
                v20 = v0_8;
                Throwable v0_9 = v21;
                String v51;
                if (!v6.isNull(v0_9)) {
                    v51 = v6.getString(v0_9);
                } else {
                    v51 = 0;
                }
                v21 = v0_9;
                Throwable v0_10 = v22;
                String v52;
                if (!v6.isNull(v0_10)) {
                    v52 = v6.getString(v0_10);
                } else {
                    v52 = 0;
                }
                v22 = v0_10;
                Throwable v0_11 = v23;
                String v53;
                if (!v6.isNull(v0_11)) {
                    v53 = v6.getString(v0_11);
                } else {
                    v53 = 0;
                }
                v23 = v0_11;
                Throwable v0_12 = v24;
                String v54;
                if (!v6.isNull(v0_12)) {
                    v54 = v6.getString(v0_12);
                } else {
                    v54 = 0;
                }
                v24 = v0_12;
                Throwable v0_13 = v25;
                String v55;
                if (!v6.isNull(v0_13)) {
                    v55 = v6.getString(v0_13);
                } else {
                    v55 = 0;
                }
                v25 = v0_13;
                Throwable v0_14 = v26;
                String v56;
                if (!v6.isNull(v0_14)) {
                    v56 = v6.getString(v0_14);
                } else {
                    v56 = 0;
                }
                v26 = v0_14;
                Throwable v0_15 = v27;
                String v57;
                if (!v6.isNull(v0_15)) {
                    v57 = v6.getString(v0_15);
                } else {
                    v57 = 0;
                }
                v27 = v0_15;
                Throwable v0_16 = v28;
                String v58;
                if (!v6.isNull(v0_16)) {
                    v58 = v6.getString(v0_16);
                } else {
                    v58 = 0;
                }
                v28 = v0_16;
                Throwable v0_17 = v29;
                String v59;
                if (!v6.isNull(v0_17)) {
                    v59 = v6.getString(v0_17);
                } else {
                    v59 = 0;
                }
                v29 = v0_17;
                Throwable v0_18 = v30;
                Throwable v0_19;
                if (!v6.isNull(v0_18)) {
                    v30 = v0_18;
                    v0_19 = v6.getString(v0_18);
                } else {
                    v30 = v0_18;
                    v0_19 = 0;
                }
                int v17_28 = v3_3;
                Throwable v0_21 = v31;
                v2_10.add(new com.yunke.repository.db.table.AggregateChatModel(v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44_1, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, this.__listConverters.toMsgContentList(v0_19), v6.getInt(v0_21)));
                v31 = v0_21;
                v3_3 = v17_28;
                v0_3 = v62;
                v17_29 = v5_22;
            }
            v6.close();
            v16.release();
            return v2_10;
        } catch (Throwable v0_20) {
            v16 = v2_12;
        }
    }

    public com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p60, Integer p61, java.util.List p62, Integer p63)
    {
        int v2_30 = androidx.room.util.StringUtil.newStringBuilder();
        v2_30.append("\n");
        v2_30.append("    SELECT * FROM aggregate_chat_table");
        v2_30.append("\n");
        v2_30.append("    WHERE userId = ");
        v2_30.append("?");
        v2_30.append("\n");
        v2_30.append("    AND failuresNumber < 3");
        v2_30.append("\n");
        v2_30.append("   AND (");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" IS NULL) OR");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" > 0 AND isOnlyAuto > 0) OR");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" < 0 AND isOnlyAuto <= 0)");
        v2_30.append("\n");
        v2_30.append(")");
        v2_30.append("\n");
        v2_30.append("    AND pushType IN (");
        android.database.Cursor v6_4 = p62.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_30, v6_4);
        v2_30.append(")");
        v2_30.append("\n");
        v2_30.append("    ORDER BY");
        v2_30.append("\n");
        v2_30.append("        updateTime ASC");
        v2_30.append("\n");
        v2_30.append("    LIMIT ");
        v2_30.append("?");
        v2_30.append("\n");
        v2_30.append(" ");
        boolean v3_19 = 5;
        android.database.Cursor v6_5 = (v6_4 + 5);
        int v2_32 = androidx.room.RoomSQLiteQuery.acquire(v2_30.toString(), v6_5);
        if (p60 != null) {
            v2_32.bindString(1, p60);
        } else {
            v2_32.bindNull(1);
        }
        if (p63 != 0) {
            v2_32.bindLong(2, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(2);
        }
        if (p63 != 0) {
            v2_32.bindLong(3, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(3);
        }
        if (p63 != 0) {
            v2_32.bindLong(4, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(4);
        }
        com.yunke.repository.db.ListConverters v0_56 = p62.iterator();
        while (v0_56.hasNext()) {
            com.yunke.repository.db.table.AggregateChatModel v5_11 = ((String) v0_56.next());
            if (v5_11 != null) {
                v2_32.bindString(v3_19, v5_11);
            } else {
                v2_32.bindNull(v3_19);
            }
            v3_19++;
        }
        if (p61 != null) {
            v2_32.bindLong(v6_5, ((long) p61.intValue()));
        } else {
            v2_32.bindNull(v6_5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_0 = androidx.room.util.DBUtil.query(this.__db, v2_32, 0, 0);
        try {
            com.yunke.repository.db.ListConverters v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "chatId");
            long v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "pushType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "friendType");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "wechatType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "logId");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "msgId");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "isSend");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendStatus");
            boolean v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "updateTime");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "failuresNumber");
            com.yunke.repository.db.table.AggregateChatModel v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "isOnlyAuto");
            androidx.room.RoomSQLiteQuery v16 = v2_32;
            try {
                com.yunke.repository.db.table.AggregateChatModel v5_6;
                int v62_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusWxId");
                int v63_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusWxAlias");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusPhone");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusRemark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusNickName");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxId");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxAlias");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxName");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteMessageNickName");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteMessageCompanyNickName");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteInfo");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendName");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendCompanyName");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "msgContentList");
                int v2_29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "index");
            } catch (com.yunke.repository.db.ListConverters v0_5) {
                v6_0.close();
                v16.release();
                throw v0_5;
            }
            if (!v6_0.moveToFirst()) {
                v5_6 = 0;
            } else {
                String v32;
                int v31 = v6_0.getInt(v0_4);
                if (!v6_0.isNull(v7_1)) {
                    v32 = v6_0.getString(v7_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6_0.isNull(v8_1)) {
                    v33 = v6_0.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6_0.isNull(v9_1)) {
                    v34 = v6_0.getString(v9_1);
                } else {
                    v34 = 0;
                }
                Integer v35;
                if (!v6_0.isNull(v10_1)) {
                    v35 = Integer.valueOf(v6_0.getInt(v10_1));
                } else {
                    v35 = 0;
                }
                Integer v36;
                if (!v6_0.isNull(v11_1)) {
                    v36 = Integer.valueOf(v6_0.getInt(v11_1));
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6_0.isNull(v12_1)) {
                    v37 = v6_0.getString(v12_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6_0.isNull(v13_1)) {
                    v38 = v6_0.getString(v13_1);
                } else {
                    v38 = 0;
                }
                int v39;
                if (v6_0.getInt(v14_1) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                com.yunke.repository.db.ListConverters v0_24;
                int v40 = v6_0.getInt(v15_1);
                if (!v6_0.isNull(v3_2)) {
                    v0_24 = Long.valueOf(v6_0.getLong(v3_2));
                } else {
                    v0_24 = 0;
                }
                String v44;
                java.util.Date v41 = this.__dataConverters.fromTimestamp(v0_24);
                int v42 = v6_0.getInt(v4_2);
                int v43 = v6_0.getInt(v5_3);
                com.yunke.repository.db.ListConverters v0_25 = v62_1;
                if (!v6_0.isNull(v0_25)) {
                    v44 = v6_0.getString(v0_25);
                } else {
                    v44 = 0;
                }
                com.yunke.repository.db.ListConverters v0_27 = v63_1;
                String v45;
                if (!v6_0.isNull(v0_27)) {
                    v45 = v6_0.getString(v0_27);
                } else {
                    v45 = 0;
                }
                com.yunke.repository.db.ListConverters v0_29 = v17;
                String v46;
                if (!v6_0.isNull(v0_29)) {
                    v46 = v6_0.getString(v0_29);
                } else {
                    v46 = 0;
                }
                com.yunke.repository.db.ListConverters v0_31 = v18;
                String v47;
                if (!v6_0.isNull(v0_31)) {
                    v47 = v6_0.getString(v0_31);
                } else {
                    v47 = 0;
                }
                com.yunke.repository.db.ListConverters v0_33 = v19;
                String v48;
                if (!v6_0.isNull(v0_33)) {
                    v48 = v6_0.getString(v0_33);
                } else {
                    v48 = 0;
                }
                com.yunke.repository.db.ListConverters v0_35 = v20;
                String v49;
                if (!v6_0.isNull(v0_35)) {
                    v49 = v6_0.getString(v0_35);
                } else {
                    v49 = 0;
                }
                com.yunke.repository.db.ListConverters v0_37 = v21;
                String v50;
                if (!v6_0.isNull(v0_37)) {
                    v50 = v6_0.getString(v0_37);
                } else {
                    v50 = 0;
                }
                com.yunke.repository.db.ListConverters v0_39 = v22;
                String v51;
                if (!v6_0.isNull(v0_39)) {
                    v51 = v6_0.getString(v0_39);
                } else {
                    v51 = 0;
                }
                com.yunke.repository.db.ListConverters v0_41 = v23;
                String v52;
                if (!v6_0.isNull(v0_41)) {
                    v52 = v6_0.getString(v0_41);
                } else {
                    v52 = 0;
                }
                com.yunke.repository.db.ListConverters v0_43 = v24;
                String v53;
                if (!v6_0.isNull(v0_43)) {
                    v53 = v6_0.getString(v0_43);
                } else {
                    v53 = 0;
                }
                com.yunke.repository.db.ListConverters v0_45 = v25;
                String v54;
                if (!v6_0.isNull(v0_45)) {
                    v54 = v6_0.getString(v0_45);
                } else {
                    v54 = 0;
                }
                com.yunke.repository.db.ListConverters v0_47 = v26;
                String v55;
                if (!v6_0.isNull(v0_47)) {
                    v55 = v6_0.getString(v0_47);
                } else {
                    v55 = 0;
                }
                com.yunke.repository.db.ListConverters v0_49 = v27;
                String v56;
                if (!v6_0.isNull(v0_49)) {
                    v56 = v6_0.getString(v0_49);
                } else {
                    v56 = 0;
                }
                com.yunke.repository.db.ListConverters v0_51 = v28;
                com.yunke.repository.db.table.AggregateChatModel v5_9;
                if (!v6_0.isNull(v0_51)) {
                    v5_9 = v6_0.getString(v0_51);
                } else {
                    v5_9 = 0;
                }
                v5_6 = new com.yunke.repository.db.table.AggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, this.__listConverters.toMsgContentList(v5_9), v6_0.getInt(v2_29));
            }
            v6_0.close();
            v16.release();
            return v5_6;
        } catch (com.yunke.repository.db.ListConverters v0_5) {
            v16 = v2_32;
        }
    }

    public com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p60, Integer p61, java.util.List p62, Integer p63)
    {
        int v2_30 = androidx.room.util.StringUtil.newStringBuilder();
        v2_30.append("\n");
        v2_30.append("    SELECT * FROM aggregate_chat_table");
        v2_30.append("\n");
        v2_30.append("    WHERE userId = ");
        v2_30.append("?");
        v2_30.append("\n");
        v2_30.append("    AND failuresNumber < 3");
        v2_30.append("\n");
        v2_30.append("    AND (");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" IS NULL) OR");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" > 0 AND isOnlyAuto > 0) OR");
        v2_30.append("\n");
        v2_30.append("    (");
        v2_30.append("?");
        v2_30.append(" < 0 AND isOnlyAuto <= 0)");
        v2_30.append("\n");
        v2_30.append(")");
        v2_30.append("\n");
        v2_30.append("    AND pushType IN (");
        android.database.Cursor v6_4 = p62.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_30, v6_4);
        v2_30.append(")");
        v2_30.append("\n");
        v2_30.append("    ORDER BY");
        v2_30.append("\n");
        v2_30.append("        updateTime ASC");
        v2_30.append("\n");
        v2_30.append("    LIMIT ");
        v2_30.append("?");
        v2_30.append("\n");
        v2_30.append(" ");
        boolean v3_19 = 5;
        android.database.Cursor v6_5 = (v6_4 + 5);
        int v2_32 = androidx.room.RoomSQLiteQuery.acquire(v2_30.toString(), v6_5);
        if (p60 != null) {
            v2_32.bindString(1, p60);
        } else {
            v2_32.bindNull(1);
        }
        if (p63 != 0) {
            v2_32.bindLong(2, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(2);
        }
        if (p63 != 0) {
            v2_32.bindLong(3, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(3);
        }
        if (p63 != 0) {
            v2_32.bindLong(4, ((long) p63.intValue()));
        } else {
            v2_32.bindNull(4);
        }
        com.yunke.repository.db.ListConverters v0_56 = p62.iterator();
        while (v0_56.hasNext()) {
            com.yunke.repository.db.table.AggregateChatModel v5_11 = ((String) v0_56.next());
            if (v5_11 != null) {
                v2_32.bindString(v3_19, v5_11);
            } else {
                v2_32.bindNull(v3_19);
            }
            v3_19++;
        }
        if (p61 != null) {
            v2_32.bindLong(v6_5, ((long) p61.intValue()));
        } else {
            v2_32.bindNull(v6_5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_0 = androidx.room.util.DBUtil.query(this.__db, v2_32, 0, 0);
        try {
            com.yunke.repository.db.ListConverters v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "chatId");
            long v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "pushType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "friendType");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "wechatType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "logId");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "msgId");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "isSend");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendStatus");
            boolean v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "updateTime");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "failuresNumber");
            com.yunke.repository.db.table.AggregateChatModel v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "isOnlyAuto");
            androidx.room.RoomSQLiteQuery v16 = v2_32;
            try {
                com.yunke.repository.db.table.AggregateChatModel v5_6;
                int v62_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusWxId");
                int v63_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusWxAlias");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusPhone");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusRemark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "cusNickName");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxId");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxAlias");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "userWxName");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteMessageNickName");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteMessageCompanyNickName");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "quoteInfo");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendName");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "sendCompanyName");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "msgContentList");
                int v2_29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_0, "index");
            } catch (com.yunke.repository.db.ListConverters v0_5) {
                v6_0.close();
                v16.release();
                throw v0_5;
            }
            if (!v6_0.moveToFirst()) {
                v5_6 = 0;
            } else {
                String v32;
                int v31 = v6_0.getInt(v0_4);
                if (!v6_0.isNull(v7_1)) {
                    v32 = v6_0.getString(v7_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6_0.isNull(v8_1)) {
                    v33 = v6_0.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6_0.isNull(v9_1)) {
                    v34 = v6_0.getString(v9_1);
                } else {
                    v34 = 0;
                }
                Integer v35;
                if (!v6_0.isNull(v10_1)) {
                    v35 = Integer.valueOf(v6_0.getInt(v10_1));
                } else {
                    v35 = 0;
                }
                Integer v36;
                if (!v6_0.isNull(v11_1)) {
                    v36 = Integer.valueOf(v6_0.getInt(v11_1));
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6_0.isNull(v12_1)) {
                    v37 = v6_0.getString(v12_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6_0.isNull(v13_1)) {
                    v38 = v6_0.getString(v13_1);
                } else {
                    v38 = 0;
                }
                int v39;
                if (v6_0.getInt(v14_1) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                com.yunke.repository.db.ListConverters v0_24;
                int v40 = v6_0.getInt(v15_1);
                if (!v6_0.isNull(v3_2)) {
                    v0_24 = Long.valueOf(v6_0.getLong(v3_2));
                } else {
                    v0_24 = 0;
                }
                String v44;
                java.util.Date v41 = this.__dataConverters.fromTimestamp(v0_24);
                int v42 = v6_0.getInt(v4_2);
                int v43 = v6_0.getInt(v5_3);
                com.yunke.repository.db.ListConverters v0_25 = v62_1;
                if (!v6_0.isNull(v0_25)) {
                    v44 = v6_0.getString(v0_25);
                } else {
                    v44 = 0;
                }
                com.yunke.repository.db.ListConverters v0_27 = v63_1;
                String v45;
                if (!v6_0.isNull(v0_27)) {
                    v45 = v6_0.getString(v0_27);
                } else {
                    v45 = 0;
                }
                com.yunke.repository.db.ListConverters v0_29 = v17;
                String v46;
                if (!v6_0.isNull(v0_29)) {
                    v46 = v6_0.getString(v0_29);
                } else {
                    v46 = 0;
                }
                com.yunke.repository.db.ListConverters v0_31 = v18;
                String v47;
                if (!v6_0.isNull(v0_31)) {
                    v47 = v6_0.getString(v0_31);
                } else {
                    v47 = 0;
                }
                com.yunke.repository.db.ListConverters v0_33 = v19;
                String v48;
                if (!v6_0.isNull(v0_33)) {
                    v48 = v6_0.getString(v0_33);
                } else {
                    v48 = 0;
                }
                com.yunke.repository.db.ListConverters v0_35 = v20;
                String v49;
                if (!v6_0.isNull(v0_35)) {
                    v49 = v6_0.getString(v0_35);
                } else {
                    v49 = 0;
                }
                com.yunke.repository.db.ListConverters v0_37 = v21;
                String v50;
                if (!v6_0.isNull(v0_37)) {
                    v50 = v6_0.getString(v0_37);
                } else {
                    v50 = 0;
                }
                com.yunke.repository.db.ListConverters v0_39 = v22;
                String v51;
                if (!v6_0.isNull(v0_39)) {
                    v51 = v6_0.getString(v0_39);
                } else {
                    v51 = 0;
                }
                com.yunke.repository.db.ListConverters v0_41 = v23;
                String v52;
                if (!v6_0.isNull(v0_41)) {
                    v52 = v6_0.getString(v0_41);
                } else {
                    v52 = 0;
                }
                com.yunke.repository.db.ListConverters v0_43 = v24;
                String v53;
                if (!v6_0.isNull(v0_43)) {
                    v53 = v6_0.getString(v0_43);
                } else {
                    v53 = 0;
                }
                com.yunke.repository.db.ListConverters v0_45 = v25;
                String v54;
                if (!v6_0.isNull(v0_45)) {
                    v54 = v6_0.getString(v0_45);
                } else {
                    v54 = 0;
                }
                com.yunke.repository.db.ListConverters v0_47 = v26;
                String v55;
                if (!v6_0.isNull(v0_47)) {
                    v55 = v6_0.getString(v0_47);
                } else {
                    v55 = 0;
                }
                com.yunke.repository.db.ListConverters v0_49 = v27;
                String v56;
                if (!v6_0.isNull(v0_49)) {
                    v56 = v6_0.getString(v0_49);
                } else {
                    v56 = 0;
                }
                com.yunke.repository.db.ListConverters v0_51 = v28;
                com.yunke.repository.db.table.AggregateChatModel v5_9;
                if (!v6_0.isNull(v0_51)) {
                    v5_9 = v6_0.getString(v0_51);
                } else {
                    v5_9 = 0;
                }
                v5_6 = new com.yunke.repository.db.table.AggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, this.__listConverters.toMsgContentList(v5_9), v6_0.getInt(v2_29));
            }
            v6_0.close();
            v16.release();
            return v5_6;
        } catch (com.yunke.repository.db.ListConverters v0_5) {
            v16 = v2_32;
        }
    }

    public int updateAggregateChatSend(int p5, String p6, String p7, int p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAggregateChatSend.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, ((long) p8));
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        if (p7 != null) {
            v0_2.bindString(4, p7);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_4 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend.release(v0_2);
            return v5_4;
        } catch (Throwable v5_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend.release(v0_2);
            throw v5_5;
        }
    }

    public int updateAggregateChatSend(int p5, String p6, String p7, int p8, int p9)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAggregateChatSend_1.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, ((long) p8));
        v0_2.bindLong(3, ((long) p9));
        if (p6 != null) {
            v0_2.bindString(4, p6);
        } else {
            v0_2.bindNull(4);
        }
        if (p7 != null) {
            v0_2.bindString(5, p7);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_5 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend_1.release(v0_2);
            return v5_5;
        } catch (Throwable v5_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend_1.release(v0_2);
            throw v5_6;
        }
    }

    public void updateModel(com.yunke.repository.db.table.AggregateChatModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfAggregateChatModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
