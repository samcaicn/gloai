package com.yunke.repository.db.dao;
public final class WechatVideoCommentAggregateChatDao_Impl implements com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatVideoCommentAggregateChatModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend_1;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfWechatVideoCommentAggregateChatModel;

    public WechatVideoCommentAggregateChatDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfWechatVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$1(this, p2);
        this.__updateAdapterOfWechatVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend_1 = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteTask = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteTask_1 = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$6(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl$7(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao$DefaultImpls.executeInTransaction(p0, p1, p2);
    }

    static bridge synthetic com.yunke.repository.db.DataConverters b(com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long aggregateChatInsert(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWechatVideoCommentAggregateChatModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List aggregateChatInsertAll(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Throwable v2_2 = this.__insertionAdapterOfWechatVideoCommentAggregateChatModel.insertAndReturnIdsList(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_2;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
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

    public Object executeInTransaction(kotlin.jvm.functions.Function1 p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.j(this, p3), p4);
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel getAggregateChatNotSend(String p52)
    {
        int v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM wechat_video_comment_aggregate_chat_table WHERE userId=? AND isSend==0 AND sendStatus=0 limit 1", 1);
        if (p52 != null) {
            v2_1.bindString(1, p52);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            int v0_23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_1;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_23);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v3_6)) {
                    v38 = v6.getString(v3_6);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_2)) {
                    v39 = v6.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_4)) {
                    v40 = v6.getString(v5_4);
                } else {
                    v40 = 0;
                }
                int v0_22 = v17;
                String v41;
                if (!v6.isNull(v0_22)) {
                    v41 = v6.getString(v0_22);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v2_21));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_31) {
            v16 = v2_1;
        }
    }

    public java.util.List getTasksWithFailuresAndDistinctTaskKey()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT `wechat_video_comment_aggregate_chat_table`.`chatId` AS `chatId`, `wechat_video_comment_aggregate_chat_table`.`userId` AS `userId`, `wechat_video_comment_aggregate_chat_table`.`id` AS `id`, `wechat_video_comment_aggregate_chat_table`.`taskKey` AS `taskKey`, `wechat_video_comment_aggregate_chat_table`.`msgId` AS `msgId`, `wechat_video_comment_aggregate_chat_table`.`index` AS `index`, `wechat_video_comment_aggregate_chat_table`.`isSend` AS `isSend`, `wechat_video_comment_aggregate_chat_table`.`sendStatus` AS `sendStatus`, `wechat_video_comment_aggregate_chat_table`.`updateTime` AS `updateTime`, `wechat_video_comment_aggregate_chat_table`.`videoName` AS `videoName`, `wechat_video_comment_aggregate_chat_table`.`thirdUserId` AS `thirdUserId`, `wechat_video_comment_aggregate_chat_table`.`thirdUserNickName` AS `thirdUserNickName`, `wechat_video_comment_aggregate_chat_table`.`thirdFriendId` AS `thirdFriendId`, `wechat_video_comment_aggregate_chat_table`.`thirdFriendNickName` AS `thirdFriendNickName`, `wechat_video_comment_aggregate_chat_table`.`comment` AS `comment`, `wechat_video_comment_aggregate_chat_table`.`privateReply` AS `privateReply`, `wechat_video_comment_aggregate_chat_table`.`commentReply` AS `commentReply`, `wechat_video_comment_aggregate_chat_table`.`isLike` AS `isLike`, `wechat_video_comment_aggregate_chat_table`.`isFollow` AS `isFollow`, `wechat_video_comment_aggregate_chat_table`.`failuresNumber` AS `failuresNumber`, `wechat_video_comment_aggregate_chat_table`.`likeFrequency` AS `likeFrequency`, `wechat_video_comment_aggregate_chat_table`.`replyFrequency` AS `replyFrequency`, `wechat_video_comment_aggregate_chat_table`.`followFrequency` AS `followFrequency` FROM wechat_video_comment_aggregate_chat_table\n    WHERE taskKey != \'\' \n    AND taskKey IS NOT NULL\n    AND failuresNumber >= 3\n    GROUP BY taskKey\n    ORDER BY updateTime ASC\n    ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_3) {
            v5.close();
            v3.release();
            throw v0_3;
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
            int v14;
            int v13 = v5.getInt(5);
            if (v5.getInt(6) == 0) {
                v14 = 0;
            } else {
                v14 = 1;
            }
            int v6_23;
            int v15 = v5.getInt(7);
            if (!v5.isNull(8)) {
                v6_23 = Long.valueOf(v5.getLong(8));
            } else {
                v6_23 = 0;
            }
            String v17;
            java.util.Date v16 = this.__dataConverters.fromTimestamp(v6_23);
            if (!v5.isNull(9)) {
                v17 = v5.getString(9);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v5.isNull(10)) {
                v18 = v5.getString(10);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v5.isNull(11)) {
                v19 = v5.getString(11);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v5.isNull(12)) {
                v20 = v5.getString(12);
            } else {
                v20 = 0;
            }
            String v21;
            if (!v5.isNull(13)) {
                v21 = v5.getString(13);
            } else {
                v21 = 0;
            }
            String v22;
            if (!v5.isNull(14)) {
                v22 = v5.getString(14);
            } else {
                v22 = 0;
            }
            String v23;
            if (!v5.isNull(15)) {
                v23 = v5.getString(15);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v5.isNull(16)) {
                v24 = v5.getString(16);
            } else {
                v24 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v8, v9, v10_1, v11_1, v12_1, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v5.getInt(17), v5.getInt(18), v5.getInt(19), v5.getInt(20), v5.getInt(21), v5.getInt(22)));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageFromId(int p52)
    {
        int v3_0 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM wechat_video_comment_aggregate_chat_table WHERE chatId =?", 1);
        v3_0.bindLong(1, ((long) p52));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_0, 0, 0);
        try {
            int v0_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v2_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v3_0;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_2;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v3_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_2 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_20);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v2_6)) {
                    v38 = v6.getString(v2_6);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_2)) {
                    v39 = v6.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_4)) {
                    v40 = v6.getString(v5_4);
                } else {
                    v40 = 0;
                }
                int v0_23 = v17;
                String v41;
                if (!v6.isNull(v0_23)) {
                    v41 = v6.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_2 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v3_20));
            }
            v6.close();
            v16.release();
            return v5_2;
        } catch (int v0_31) {
            v16 = v3_0;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKey(String p49, Integer p50, String p51, String p52, String p53)
    {
        int v5_11 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND thirdUserNickName =?\n    AND taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 5);
        if (p49 != null) {
            v5_11.bindString(1, p49);
        } else {
            v5_11.bindNull(1);
        }
        if (p51 != 0) {
            v5_11.bindString(2, p51);
        } else {
            v5_11.bindNull(2);
        }
        if (p52 != 0) {
            v5_11.bindString(3, p52);
        } else {
            v5_11.bindNull(3);
        }
        if (p53 != 0) {
            v5_11.bindString(4, p53);
        } else {
            v5_11.bindNull(4);
        }
        if (p50 != null) {
            v5_11.bindLong(5, ((long) p50.intValue()));
        } else {
            v5_11.bindNull(5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_0 = androidx.room.util.DBUtil.query(this.__db, v5_11, 0, 0);
        try {
            int v0_40 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "chatId");
            com.yunke.repository.db.DataConverters v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "userId");
            long v8_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "videoName");
            boolean v2_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdUserId");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdUserNickName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v5_11;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v3_0;
                int v51_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdFriendNickName");
                int v52_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "comment");
                int v53_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "privateReply");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "commentReply");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isLike");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isFollow");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "failuresNumber");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "likeFrequency");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "replyFrequency");
                int v5_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "followFrequency");
            } catch (int v0_31) {
                v4_0.close();
                v16.release();
                throw v0_31;
            }
            if (!v4_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v26;
                int v25 = v4_0.getInt(v0_40);
                if (!v4_0.isNull(v6_2)) {
                    v26 = v4_0.getString(v6_2);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v4_0.isNull(v8_2)) {
                    v27 = v4_0.getString(v8_2);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v4_0.isNull(v9_1)) {
                    v28 = v4_0.getString(v9_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v4_0.isNull(v10_1)) {
                    v29 = v4_0.getString(v10_1);
                } else {
                    v29 = 0;
                }
                int v31;
                int v30 = v4_0.getInt(v11_1);
                if (v4_0.getInt(v12_1) == 0) {
                    v31 = 0;
                } else {
                    v31 = 1;
                }
                int v0_12;
                int v32 = v4_0.getInt(v13_1);
                if (!v4_0.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v4_0.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v34;
                java.util.Date v33 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v4_0.isNull(v15_1)) {
                    v34 = v4_0.getString(v15_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v4_0.isNull(v2_8)) {
                    v35 = v4_0.getString(v2_8);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v4_0.isNull(v3_5)) {
                    v36 = v4_0.getString(v3_5);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v4_0.isNull(v7_1)) {
                    v37 = v4_0.getString(v7_1);
                } else {
                    v37 = 0;
                }
                int v0_22 = v51_1;
                String v38;
                if (!v4_0.isNull(v0_22)) {
                    v38 = v4_0.getString(v0_22);
                } else {
                    v38 = 0;
                }
                int v0_24 = v52_1;
                String v39;
                if (!v4_0.isNull(v0_24)) {
                    v39 = v4_0.getString(v0_24);
                } else {
                    v39 = 0;
                }
                int v0_27 = v53_1;
                String v40;
                if (!v4_0.isNull(v0_27)) {
                    v40 = v4_0.getString(v0_27);
                } else {
                    v40 = 0;
                }
                int v0_29 = v17;
                String v41;
                if (!v4_0.isNull(v0_29)) {
                    v41 = v4_0.getString(v0_29);
                } else {
                    v41 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v4_0.getInt(v18), v4_0.getInt(v19), v4_0.getInt(v20), v4_0.getInt(v21), v4_0.getInt(v22), v4_0.getInt(v5_9));
            }
            v4_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_31) {
            v16 = v5_11;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKeyOne(Integer p52, String p53)
    {
        int v2_3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p53 != null) {
            v2_3.bindString(1, p53);
        } else {
            v2_3.bindNull(1);
        }
        if (p52 != null) {
            v2_3.bindLong(2, ((long) p52.intValue()));
        } else {
            v2_3.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_37 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v3_7)) {
                    v38 = v6.getString(v3_7);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_1)) {
                    v39 = v6.getString(v4_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_5)) {
                    v40 = v6.getString(v5_5);
                } else {
                    v40 = 0;
                }
                int v0_23 = v17;
                String v41;
                if (!v6.isNull(v0_23)) {
                    v41 = v6.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v2_1));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_31) {
            v16 = v2_3;
        }
    }

    public java.util.List selectPrivateSendMessageInteractionModel(String p54)
    {
        java.util.ArrayList v2_2 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_video_comment_aggregate_chat_table where userId=?", 1);
        if (p54 != null) {
            v2_2.bindString(1, p54);
        } else {
            v2_2.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_2, 0, 0);
        try {
            Throwable v0_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            androidx.room.RoomSQLiteQuery v16 = v2_2;
            try {
                int v17_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
                java.util.ArrayList v2_0 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_16) {
                v6.close();
                v16.release();
                throw v0_16;
            }
            while (v6.moveToNext()) {
                String v30;
                int v29 = v6.getInt(v0_10);
                if (!v6.isNull(v7_1)) {
                    v30 = v6.getString(v7_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v8_1)) {
                    v31 = v6.getString(v8_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v9_1)) {
                    v32 = v6.getString(v9_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v10_1)) {
                    v33 = v6.getString(v10_1);
                } else {
                    v33 = 0;
                }
                int v35;
                int v34 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v35 = 0;
                } else {
                    v35 = 1;
                }
                int v5_13;
                int v36 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v5_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v5_13 = 0;
                }
                Throwable v52 = v0_10;
                String v38;
                java.util.Date v37_1 = this.__dataConverters.fromTimestamp(v5_13);
                if (!v6.isNull(v15_1)) {
                    v38 = v6.getString(v15_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v3_2)) {
                    v39 = v6.getString(v3_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v4_2)) {
                    v40 = v6.getString(v4_2);
                } else {
                    v40 = 0;
                }
                Throwable v0_11 = v27;
                String v41;
                if (!v6.isNull(v0_11)) {
                    v41 = v6.getString(v0_11);
                } else {
                    v41 = 0;
                }
                int v5_16 = v17_8;
                String v42;
                if (!v6.isNull(v5_16)) {
                    v42 = v6.getString(v5_16);
                } else {
                    v42 = 0;
                }
                v27 = v0_11;
                Throwable v0_12 = v18;
                String v43;
                if (!v6.isNull(v0_12)) {
                    v43 = v6.getString(v0_12);
                } else {
                    v43 = 0;
                }
                v18 = v0_12;
                Throwable v0_13 = v19;
                String v44;
                if (!v6.isNull(v0_13)) {
                    v44 = v6.getString(v0_13);
                } else {
                    v44 = 0;
                }
                v19 = v0_13;
                Throwable v0_14 = v20;
                String v45;
                if (!v6.isNull(v0_14)) {
                    v45 = v6.getString(v0_14);
                } else {
                    v45 = 0;
                }
                v20 = v0_14;
                Throwable v0_15 = v21;
                v21 = v0_15;
                Throwable v0_17 = v22;
                v22 = v0_17;
                Throwable v0_18 = v23;
                v23 = v0_18;
                Throwable v0_19 = v24;
                v24 = v0_19;
                Throwable v0_20 = v25;
                v25 = v0_20;
                Throwable v0_21 = v26;
                v26 = v0_21;
                v2_0.add(new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v29, v30, v31, v32, v33, v34, v35, v36, v37_1, v38, v39, v40, v41, v42, v43, v44, v45, v6.getInt(v0_15), v6.getInt(v0_17), v6.getInt(v0_18), v6.getInt(v0_19), v6.getInt(v0_20), v6.getInt(v0_21)));
                v17_8 = v5_16;
                v0_10 = v52;
            }
            v6.close();
            v16.release();
            return v2_0;
        } catch (Throwable v0_16) {
            v16 = v2_2;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p52, Integer p53)
    {
        int v2_3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p52 != null) {
            v2_3.bindString(1, p52);
        } else {
            v2_3.bindNull(1);
        }
        if (p53 != null) {
            v2_3.bindLong(2, ((long) p53.intValue()));
        } else {
            v2_3.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_37 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v3_7)) {
                    v38 = v6.getString(v3_7);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_1)) {
                    v39 = v6.getString(v4_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_5)) {
                    v40 = v6.getString(v5_5);
                } else {
                    v40 = 0;
                }
                int v0_23 = v17;
                String v41;
                if (!v6.isNull(v0_23)) {
                    v41 = v6.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v2_1));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_31) {
            v16 = v2_3;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p50, Integer p51, String p52, String p53)
    {
        int v4_8 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND thirdUserNickName =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 4);
        if (p50 != null) {
            v4_8.bindString(1, p50);
        } else {
            v4_8.bindNull(1);
        }
        if (p52 != 0) {
            v4_8.bindString(2, p52);
        } else {
            v4_8.bindNull(2);
        }
        if (p53 != 0) {
            v4_8.bindString(3, p53);
        } else {
            v4_8.bindNull(3);
        }
        if (p51 != null) {
            v4_8.bindLong(4, ((long) p51.intValue()));
        } else {
            v4_8.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_8, 0, 0);
        try {
            int v0_39 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "videoName");
            boolean v2_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserId");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserNickName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v4_8;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v3_0;
                int v52_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendNickName");
                int v53_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "comment");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "privateReply");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "commentReply");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isLike");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isFollow");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "failuresNumber");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "likeFrequency");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyFrequency");
                int v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "followFrequency");
            } catch (int v0_31) {
                v5_0.close();
                v16.release();
                throw v0_31;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v27;
                int v26 = v5_0.getInt(v0_39);
                if (!v5_0.isNull(v7_3)) {
                    v27 = v5_0.getString(v7_3);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v5_0.isNull(v8_1)) {
                    v28 = v5_0.getString(v8_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v5_0.isNull(v9_1)) {
                    v29 = v5_0.getString(v9_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v5_0.isNull(v10_1)) {
                    v30 = v5_0.getString(v10_1);
                } else {
                    v30 = 0;
                }
                int v32;
                int v31 = v5_0.getInt(v11_1);
                if (v5_0.getInt(v12_1) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                int v0_13;
                int v33 = v5_0.getInt(v13_1);
                if (!v5_0.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v35;
                java.util.Date v34 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v5_0.isNull(v15_1)) {
                    v35 = v5_0.getString(v15_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v5_0.isNull(v2_8)) {
                    v36 = v5_0.getString(v2_8);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v5_0.isNull(v3_5)) {
                    v37 = v5_0.getString(v3_5);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v5_0.isNull(v6_1)) {
                    v38 = v5_0.getString(v6_1);
                } else {
                    v38 = 0;
                }
                int v0_22 = v52_1;
                String v39;
                if (!v5_0.isNull(v0_22)) {
                    v39 = v5_0.getString(v0_22);
                } else {
                    v39 = 0;
                }
                int v0_24 = v53_1;
                String v40;
                if (!v5_0.isNull(v0_24)) {
                    v40 = v5_0.getString(v0_24);
                } else {
                    v40 = 0;
                }
                int v0_26 = v17;
                String v41;
                if (!v5_0.isNull(v0_26)) {
                    v41 = v5_0.getString(v0_26);
                } else {
                    v41 = 0;
                }
                int v0_29 = v18;
                String v42;
                if (!v5_0.isNull(v0_29)) {
                    v42 = v5_0.getString(v0_29);
                } else {
                    v42 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v5_0.getInt(v19), v5_0.getInt(v20), v5_0.getInt(v21), v5_0.getInt(v22), v5_0.getInt(v23), v5_0.getInt(v4_6));
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_31) {
            v16 = v4_8;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModelByToday(String p52, Integer p53)
    {
        int v2_3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime DESC\n    LIMIT ?\n ", 2);
        if (p52 != null) {
            v2_3.bindString(1, p52);
        } else {
            v2_3.bindNull(1);
        }
        if (p53 != null) {
            v2_3.bindLong(2, ((long) p53.intValue()));
        } else {
            v2_3.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_37 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v3_7)) {
                    v38 = v6.getString(v3_7);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_1)) {
                    v39 = v6.getString(v4_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_5)) {
                    v40 = v6.getString(v5_5);
                } else {
                    v40 = 0;
                }
                int v0_23 = v17;
                String v41;
                if (!v6.isNull(v0_23)) {
                    v41 = v6.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v2_1));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_31) {
            v16 = v2_3;
        }
    }

    public com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p52, Integer p53)
    {
        int v2_3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM wechat_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p52 != null) {
            v2_3.bindString(1, p52);
        } else {
            v2_3.bindNull(1);
        }
        if (p53 != null) {
            v2_3.bindLong(2, ((long) p53.intValue()));
        } else {
            v2_3.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_3, 0, 0);
        try {
            int v0_37 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_3;
            try {
                com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_31) {
                v6.close();
                v16.release();
                throw v0_31;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v29;
                int v28 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v29 = v6.getString(v7_3);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v6.isNull(v8_1)) {
                    v30 = v6.getString(v8_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v6.isNull(v9_1)) {
                    v31 = v6.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v6.isNull(v10_1)) {
                    v32 = v6.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_12;
                int v35 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v37 = v6.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v3_7)) {
                    v38 = v6.getString(v3_7);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v4_1)) {
                    v39 = v6.getString(v4_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v5_5)) {
                    v40 = v6.getString(v5_5);
                } else {
                    v40 = 0;
                }
                int v0_23 = v17;
                String v41;
                if (!v6.isNull(v0_23)) {
                    v41 = v6.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v18;
                String v42;
                if (!v6.isNull(v0_25)) {
                    v42 = v6.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v19;
                String v43;
                if (!v6.isNull(v0_27)) {
                    v43 = v6.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v20;
                String v44;
                if (!v6.isNull(v0_29)) {
                    v44 = v6.getString(v0_29);
                } else {
                    v44 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v6.getInt(v21), v6.getInt(v22), v6.getInt(v23), v6.getInt(v24), v6.getInt(v25), v6.getInt(v2_1));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_31) {
            v16 = v2_3;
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

    public void updateModel(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfWechatVideoCommentAggregateChatModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
