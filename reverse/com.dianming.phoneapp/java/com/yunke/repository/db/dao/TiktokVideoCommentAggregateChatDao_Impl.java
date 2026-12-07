package com.yunke.repository.db.dao;
public final class TiktokVideoCommentAggregateChatDao_Impl implements com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTiktokVideoCommentAggregateChatModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend_1;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTiktokVideoCommentAggregateChatModel;

    public TiktokVideoCommentAggregateChatDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfTiktokVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$1(this, p2);
        this.__updateAdapterOfTiktokVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend_1 = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteTask = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteTask_1 = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$6(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl$7(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao$DefaultImpls.executeInTransaction(p0, p1, p2);
    }

    static bridge synthetic com.yunke.repository.db.DataConverters b(com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long aggregateChatInsert(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfTiktokVideoCommentAggregateChatModel.insertAndReturnId(p3);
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
            Throwable v2_2 = this.__insertionAdapterOfTiktokVideoCommentAggregateChatModel.insertAndReturnIdsList(p2);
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
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.h(this, p3), p4);
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel getAggregateChatNotSend(String p58)
    {
        int v2_6 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM tiktok_video_comment_aggregate_chat_table WHERE userId=? AND isSend==0 AND sendStatus=0 limit 1", 1);
        if (p58 != null) {
            v2_6.bindString(1, p58);
        } else {
            v2_6.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_6, 0, 0);
        try {
            int v0_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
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
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_6;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_37) {
                v6.close();
                v16.release();
                throw v0_37;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_19);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_12;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_12 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_12 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v3_7)) {
                    v41 = v6.getString(v3_7);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_2)) {
                    v42 = v6.getString(v4_2);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_4)) {
                    v43 = v6.getString(v5_4);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_35 = v25;
                if (!v6.isNull(v0_35)) {
                    v52 = v6.getString(v0_35);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v2_4));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_37) {
            v16 = v2_6;
        }
    }

    public java.util.List getTasksWithFailuresAndDistinctTaskKey()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT `tiktok_video_comment_aggregate_chat_table`.`chatId` AS `chatId`, `tiktok_video_comment_aggregate_chat_table`.`userId` AS `userId`, `tiktok_video_comment_aggregate_chat_table`.`id` AS `id`, `tiktok_video_comment_aggregate_chat_table`.`taskKey` AS `taskKey`, `tiktok_video_comment_aggregate_chat_table`.`msgId` AS `msgId`, `tiktok_video_comment_aggregate_chat_table`.`index` AS `index`, `tiktok_video_comment_aggregate_chat_table`.`isSend` AS `isSend`, `tiktok_video_comment_aggregate_chat_table`.`sendStatus` AS `sendStatus`, `tiktok_video_comment_aggregate_chat_table`.`updateTime` AS `updateTime`, `tiktok_video_comment_aggregate_chat_table`.`videoName` AS `videoName`, `tiktok_video_comment_aggregate_chat_table`.`thirdUserId` AS `thirdUserId`, `tiktok_video_comment_aggregate_chat_table`.`thirdUserNickName` AS `thirdUserNickName`, `tiktok_video_comment_aggregate_chat_table`.`thirdFriendId` AS `thirdFriendId`, `tiktok_video_comment_aggregate_chat_table`.`thirdFriendNickName` AS `thirdFriendNickName`, `tiktok_video_comment_aggregate_chat_table`.`comment` AS `comment`, `tiktok_video_comment_aggregate_chat_table`.`privateReply` AS `privateReply`, `tiktok_video_comment_aggregate_chat_table`.`commentReply` AS `commentReply`, `tiktok_video_comment_aggregate_chat_table`.`isLike` AS `isLike`, `tiktok_video_comment_aggregate_chat_table`.`isFollow` AS `isFollow`, `tiktok_video_comment_aggregate_chat_table`.`oneClickLeadStatus` AS `oneClickLeadStatus`, `tiktok_video_comment_aggregate_chat_table`.`businessToolStatus` AS `businessToolStatus`, `tiktok_video_comment_aggregate_chat_table`.`businessToolName` AS `businessToolName`, `tiktok_video_comment_aggregate_chat_table`.`failuresNumber` AS `failuresNumber`, `tiktok_video_comment_aggregate_chat_table`.`likeFrequency` AS `likeFrequency`, `tiktok_video_comment_aggregate_chat_table`.`replyFrequency` AS `replyFrequency`, `tiktok_video_comment_aggregate_chat_table`.`followFrequency` AS `followFrequency` FROM tiktok_video_comment_aggregate_chat_table\n    WHERE taskKey != \'\' \n    AND taskKey IS NOT NULL\n    AND failuresNumber >= 3\n    GROUP BY taskKey\n    ORDER BY updateTime ASC\n    ", 0);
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
            int v6_27;
            int v15 = v5.getInt(7);
            if (!v5.isNull(8)) {
                v6_27 = Long.valueOf(v5.getLong(8));
            } else {
                v6_27 = 0;
            }
            String v17;
            java.util.Date v16 = this.__dataConverters.fromTimestamp(v6_27);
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
            String v29;
            int v25 = v5.getInt(17);
            int v26 = v5.getInt(18);
            int v27 = v5.getInt(19);
            int v28 = v5.getInt(20);
            if (!v5.isNull(21)) {
                v29 = v5.getString(21);
            } else {
                v29 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v8, v9, v10_1, v11_1, v12_1, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v5.getInt(22), v5.getInt(23), v5.getInt(24), v5.getInt(25)));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageFromId(int p58)
    {
        int v3_4 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM tiktok_video_comment_aggregate_chat_table WHERE chatId =?", 1);
        v3_4.bindLong(1, ((long) p58));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_4, 0, 0);
        try {
            int v0_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v3_4;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_37) {
                v6.close();
                v16.release();
                throw v0_37;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_16);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_13;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v2_7)) {
                    v41 = v6.getString(v2_7);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_2)) {
                    v42 = v6.getString(v4_2);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_4)) {
                    v43 = v6.getString(v5_4);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_35 = v25;
                if (!v6.isNull(v0_35)) {
                    v52 = v6.getString(v0_35);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v3_3));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_37) {
            v16 = v3_4;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKey(String p55, Integer p56, String p57, String p58, String p59)
    {
        int v5_17 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND thirdUserNickName =?\n    AND taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 5);
        if (p55 != null) {
            v5_17.bindString(1, p55);
        } else {
            v5_17.bindNull(1);
        }
        if (p57 != 0) {
            v5_17.bindString(2, p57);
        } else {
            v5_17.bindNull(2);
        }
        if (p58 != 0) {
            v5_17.bindString(3, p58);
        } else {
            v5_17.bindNull(3);
        }
        if (p59 != 0) {
            v5_17.bindString(4, p59);
        } else {
            v5_17.bindNull(4);
        }
        if (p56 != null) {
            v5_17.bindLong(5, ((long) p56.intValue()));
        } else {
            v5_17.bindNull(5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_0 = androidx.room.util.DBUtil.query(this.__db, v5_17, 0, 0);
        try {
            int v0_44 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "chatId");
            com.yunke.repository.db.DataConverters v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "userId");
            long v8_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "videoName");
            boolean v2_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdUserId");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdUserNickName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v5_17;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_0;
                int v57_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "thirdFriendNickName");
                int v58_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "comment");
                int v59_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "privateReply");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "commentReply");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isLike");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "isFollow");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "oneClickLeadStatus");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "businessToolStatus");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "businessToolName");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "replyFrequency");
                int v5_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "followFrequency");
            } catch (int v0_37) {
                v4_0.close();
                v16.release();
                throw v0_37;
            }
            if (!v4_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v29;
                int v28 = v4_0.getInt(v0_44);
                if (!v4_0.isNull(v6_2)) {
                    v29 = v4_0.getString(v6_2);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v4_0.isNull(v8_2)) {
                    v30 = v4_0.getString(v8_2);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v4_0.isNull(v9_1)) {
                    v31 = v4_0.getString(v9_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v4_0.isNull(v10_1)) {
                    v32 = v4_0.getString(v10_1);
                } else {
                    v32 = 0;
                }
                int v34;
                int v33 = v4_0.getInt(v11_1);
                if (v4_0.getInt(v12_1) == 0) {
                    v34 = 0;
                } else {
                    v34 = 1;
                }
                int v0_13;
                int v35 = v4_0.getInt(v13_1);
                if (!v4_0.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v4_0.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v37;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v4_0.isNull(v15_1)) {
                    v37 = v4_0.getString(v15_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v4_0.isNull(v2_9)) {
                    v38 = v4_0.getString(v2_9);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v4_0.isNull(v3_5)) {
                    v39 = v4_0.getString(v3_5);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v4_0.isNull(v7_1)) {
                    v40 = v4_0.getString(v7_1);
                } else {
                    v40 = 0;
                }
                int v0_23 = v57_1;
                String v41;
                if (!v4_0.isNull(v0_23)) {
                    v41 = v4_0.getString(v0_23);
                } else {
                    v41 = 0;
                }
                int v0_25 = v58_1;
                String v42;
                if (!v4_0.isNull(v0_25)) {
                    v42 = v4_0.getString(v0_25);
                } else {
                    v42 = 0;
                }
                int v0_27 = v59_1;
                String v43;
                if (!v4_0.isNull(v0_27)) {
                    v43 = v4_0.getString(v0_27);
                } else {
                    v43 = 0;
                }
                int v0_29 = v17;
                String v44;
                if (!v4_0.isNull(v0_29)) {
                    v44 = v4_0.getString(v0_29);
                } else {
                    v44 = 0;
                }
                String v49;
                int v45 = v4_0.getInt(v18);
                int v46 = v4_0.getInt(v19);
                int v47 = v4_0.getInt(v20);
                int v48 = v4_0.getInt(v21);
                int v0_35 = v22;
                if (!v4_0.isNull(v0_35)) {
                    v49 = v4_0.getString(v0_35);
                } else {
                    v49 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v4_0.getInt(v23), v4_0.getInt(v24), v4_0.getInt(v25), v4_0.getInt(v5_15));
            }
            v4_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_37) {
            v16 = v5_17;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKeyOne(Integer p58, String p59)
    {
        int v2_9 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE  taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p59 != null) {
            v2_9.bindString(1, p59);
        } else {
            v2_9.bindNull(1);
        }
        if (p58 != null) {
            v2_9.bindLong(2, ((long) p58.intValue()));
        } else {
            v2_9.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_9, 0, 0);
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
            boolean v3_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_9;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_39) {
                v6.close();
                v16.release();
                throw v0_39;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_13;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v3_8)) {
                    v41 = v6.getString(v3_8);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_1)) {
                    v42 = v6.getString(v4_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_5)) {
                    v43 = v6.getString(v5_5);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_36 = v25;
                if (!v6.isNull(v0_36)) {
                    v52 = v6.getString(v0_36);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v2_7));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_39) {
            v16 = v2_9;
        }
    }

    public java.util.List selectPrivateSendMessageInteractionModel(String p60)
    {
        java.util.ArrayList v2_8 = androidx.room.RoomSQLiteQuery.acquire("select * from tiktok_video_comment_aggregate_chat_table where userId=?", 1);
        if (p60 != null) {
            v2_8.bindString(1, p60);
        } else {
            v2_8.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_8, 0, 0);
        try {
            Throwable v0_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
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
            androidx.room.RoomSQLiteQuery v16 = v2_8;
            try {
                int v17_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
                java.util.ArrayList v2_6 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_21) {
                v6.close();
                v16.release();
                throw v0_21;
            }
            while (v6.moveToNext()) {
                String v33;
                int v32 = v6.getInt(v0_6);
                if (!v6.isNull(v7_1)) {
                    v33 = v6.getString(v7_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v8_1)) {
                    v34 = v6.getString(v8_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v9_1)) {
                    v35 = v6.getString(v9_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v6.isNull(v10_1)) {
                    v36 = v6.getString(v10_1);
                } else {
                    v36 = 0;
                }
                int v38;
                int v37 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v38 = 0;
                } else {
                    v38 = 1;
                }
                int v5_13;
                int v39 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v5_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v5_13 = 0;
                }
                Throwable v58 = v0_6;
                String v41;
                java.util.Date v40_1 = this.__dataConverters.fromTimestamp(v5_13);
                if (!v6.isNull(v15_1)) {
                    v41 = v6.getString(v15_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v3_2)) {
                    v42 = v6.getString(v3_2);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v4_2)) {
                    v43 = v6.getString(v4_2);
                } else {
                    v43 = 0;
                }
                Throwable v0_11 = v30;
                String v44;
                if (!v6.isNull(v0_11)) {
                    v44 = v6.getString(v0_11);
                } else {
                    v44 = 0;
                }
                int v5_16 = v17_10;
                String v45;
                if (!v6.isNull(v5_16)) {
                    v45 = v6.getString(v5_16);
                } else {
                    v45 = 0;
                }
                v30 = v0_11;
                Throwable v0_12 = v18;
                String v46;
                if (!v6.isNull(v0_12)) {
                    v46 = v6.getString(v0_12);
                } else {
                    v46 = 0;
                }
                v18 = v0_12;
                Throwable v0_13 = v19;
                String v47;
                if (!v6.isNull(v0_13)) {
                    v47 = v6.getString(v0_13);
                } else {
                    v47 = 0;
                }
                v19 = v0_13;
                Throwable v0_14 = v20;
                String v48;
                if (!v6.isNull(v0_14)) {
                    v48 = v6.getString(v0_14);
                } else {
                    v48 = 0;
                }
                v20 = v0_14;
                Throwable v0_15 = v21;
                String v53;
                int v49 = v6.getInt(v0_15);
                v21 = v0_15;
                Throwable v0_16 = v22;
                int v50 = v6.getInt(v0_16);
                v22 = v0_16;
                Throwable v0_17 = v23;
                int v51 = v6.getInt(v0_17);
                v23 = v0_17;
                Throwable v0_18 = v24;
                int v52 = v6.getInt(v0_18);
                v24 = v0_18;
                Throwable v0_19 = v25;
                if (!v6.isNull(v0_19)) {
                    v53 = v6.getString(v0_19);
                } else {
                    v53 = 0;
                }
                v25 = v0_19;
                Throwable v0_20 = v26;
                v26 = v0_20;
                Throwable v0_22 = v27;
                v27 = v0_22;
                Throwable v0_23 = v28;
                v28 = v0_23;
                Throwable v0_24 = v29;
                v29 = v0_24;
                v2_6.add(new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v32, v33, v34, v35, v36, v37, v38, v39, v40_1, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v6.getInt(v0_20), v6.getInt(v0_22), v6.getInt(v0_23), v6.getInt(v0_24)));
                v17_10 = v5_16;
                v0_6 = v58;
            }
            v6.close();
            v16.release();
            return v2_6;
        } catch (Throwable v0_21) {
            v16 = v2_8;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p58, Integer p59)
    {
        int v2_9 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p58 != null) {
            v2_9.bindString(1, p58);
        } else {
            v2_9.bindNull(1);
        }
        if (p59 != null) {
            v2_9.bindLong(2, ((long) p59.intValue()));
        } else {
            v2_9.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_9, 0, 0);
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
            boolean v3_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_9;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_39) {
                v6.close();
                v16.release();
                throw v0_39;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_13;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v3_8)) {
                    v41 = v6.getString(v3_8);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_1)) {
                    v42 = v6.getString(v4_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_5)) {
                    v43 = v6.getString(v5_5);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_36 = v25;
                if (!v6.isNull(v0_36)) {
                    v52 = v6.getString(v0_36);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v2_7));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_39) {
            v16 = v2_9;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p56, Integer p57, String p58, String p59)
    {
        int v4_14 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND thirdUserNickName =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 4);
        if (p56 != null) {
            v4_14.bindString(1, p56);
        } else {
            v4_14.bindNull(1);
        }
        if (p58 != 0) {
            v4_14.bindString(2, p58);
        } else {
            v4_14.bindNull(2);
        }
        if (p59 != 0) {
            v4_14.bindString(3, p59);
        } else {
            v4_14.bindNull(3);
        }
        if (p57 != null) {
            v4_14.bindLong(4, ((long) p57.intValue()));
        } else {
            v4_14.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_14, 0, 0);
        try {
            int v0_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "videoName");
            boolean v2_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserId");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserNickName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v4_14;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v3_0;
                int v58_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendNickName");
                int v59_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "comment");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "privateReply");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "commentReply");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isLike");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isFollow");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "oneClickLeadStatus");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "businessToolStatus");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "businessToolName");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "failuresNumber");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "likeFrequency");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyFrequency");
                int v4_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "followFrequency");
            } catch (int v0_38) {
                v5_0.close();
                v16.release();
                throw v0_38;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v30;
                int v29 = v5_0.getInt(v0_43);
                if (!v5_0.isNull(v7_3)) {
                    v30 = v5_0.getString(v7_3);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v5_0.isNull(v8_1)) {
                    v31 = v5_0.getString(v8_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v5_0.isNull(v9_1)) {
                    v32 = v5_0.getString(v9_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v5_0.isNull(v10_1)) {
                    v33 = v5_0.getString(v10_1);
                } else {
                    v33 = 0;
                }
                int v35;
                int v34 = v5_0.getInt(v11_1);
                if (v5_0.getInt(v12_1) == 0) {
                    v35 = 0;
                } else {
                    v35 = 1;
                }
                int v0_13;
                int v36 = v5_0.getInt(v13_1);
                if (!v5_0.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v38;
                java.util.Date v37 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v5_0.isNull(v15_1)) {
                    v38 = v5_0.getString(v15_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v5_0.isNull(v2_9)) {
                    v39 = v5_0.getString(v2_9);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v5_0.isNull(v3_5)) {
                    v40 = v5_0.getString(v3_5);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v5_0.isNull(v6_1)) {
                    v41 = v5_0.getString(v6_1);
                } else {
                    v41 = 0;
                }
                int v0_22 = v58_1;
                String v42;
                if (!v5_0.isNull(v0_22)) {
                    v42 = v5_0.getString(v0_22);
                } else {
                    v42 = 0;
                }
                int v0_24 = v59_1;
                String v43;
                if (!v5_0.isNull(v0_24)) {
                    v43 = v5_0.getString(v0_24);
                } else {
                    v43 = 0;
                }
                int v0_27 = v17;
                String v44;
                if (!v5_0.isNull(v0_27)) {
                    v44 = v5_0.getString(v0_27);
                } else {
                    v44 = 0;
                }
                int v0_29 = v18;
                String v45;
                if (!v5_0.isNull(v0_29)) {
                    v45 = v5_0.getString(v0_29);
                } else {
                    v45 = 0;
                }
                String v50;
                int v46 = v5_0.getInt(v19);
                int v47 = v5_0.getInt(v20);
                int v48 = v5_0.getInt(v21);
                int v49 = v5_0.getInt(v22);
                int v0_35 = v23;
                if (!v5_0.isNull(v0_35)) {
                    v50 = v5_0.getString(v0_35);
                } else {
                    v50 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v5_0.getInt(v24), v5_0.getInt(v25), v5_0.getInt(v26), v5_0.getInt(v4_12));
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_38) {
            v16 = v4_14;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModelByToday(String p58, Integer p59)
    {
        int v2_9 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime DESC\n    LIMIT ?\n ", 2);
        if (p58 != null) {
            v2_9.bindString(1, p58);
        } else {
            v2_9.bindNull(1);
        }
        if (p59 != null) {
            v2_9.bindLong(2, ((long) p59.intValue()));
        } else {
            v2_9.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_9, 0, 0);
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
            boolean v3_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_9;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_39) {
                v6.close();
                v16.release();
                throw v0_39;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_13;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v3_8)) {
                    v41 = v6.getString(v3_8);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_1)) {
                    v42 = v6.getString(v4_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_5)) {
                    v43 = v6.getString(v5_5);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_36 = v25;
                if (!v6.isNull(v0_36)) {
                    v52 = v6.getString(v0_36);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v2_7));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_39) {
            v16 = v2_9;
        }
    }

    public com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p58, Integer p59)
    {
        int v2_9 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM tiktok_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p58 != null) {
            v2_9.bindString(1, p58);
        } else {
            v2_9.bindNull(1);
        }
        if (p59 != null) {
            v2_9.bindLong(2, ((long) p59.intValue()));
        } else {
            v2_9.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_9, 0, 0);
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
            boolean v3_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_9;
            try {
                com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v5_0;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "comment");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "privateReply");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "commentReply");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isLike");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isFollow");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "oneClickLeadStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "businessToolName");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failuresNumber");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "likeFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyFrequency");
                int v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
            } catch (int v0_39) {
                v6.close();
                v16.release();
                throw v0_39;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v32;
                int v31 = v6.getInt(v0_37);
                if (!v6.isNull(v7_3)) {
                    v32 = v6.getString(v7_3);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v6.isNull(v8_1)) {
                    v33 = v6.getString(v8_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v6.isNull(v9_1)) {
                    v34 = v6.getString(v9_1);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v6.isNull(v10_1)) {
                    v35 = v6.getString(v10_1);
                } else {
                    v35 = 0;
                }
                int v37;
                int v36 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v37 = 0;
                } else {
                    v37 = 1;
                }
                int v0_13;
                int v38 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v40;
                java.util.Date v39 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v40 = v6.getString(v15_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v6.isNull(v3_8)) {
                    v41 = v6.getString(v3_8);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v6.isNull(v4_1)) {
                    v42 = v6.getString(v4_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v6.isNull(v5_5)) {
                    v43 = v6.getString(v5_5);
                } else {
                    v43 = 0;
                }
                int v0_23 = v17;
                String v44;
                if (!v6.isNull(v0_23)) {
                    v44 = v6.getString(v0_23);
                } else {
                    v44 = 0;
                }
                int v0_25 = v18;
                String v45;
                if (!v6.isNull(v0_25)) {
                    v45 = v6.getString(v0_25);
                } else {
                    v45 = 0;
                }
                int v0_27 = v19;
                String v46;
                if (!v6.isNull(v0_27)) {
                    v46 = v6.getString(v0_27);
                } else {
                    v46 = 0;
                }
                int v0_29 = v20;
                String v47;
                if (!v6.isNull(v0_29)) {
                    v47 = v6.getString(v0_29);
                } else {
                    v47 = 0;
                }
                String v52;
                int v48 = v6.getInt(v21);
                int v49 = v6.getInt(v22);
                int v50 = v6.getInt(v23);
                int v51 = v6.getInt(v24);
                int v0_36 = v25;
                if (!v6.isNull(v0_36)) {
                    v52 = v6.getString(v0_36);
                } else {
                    v52 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v6.getInt(v26), v6.getInt(v27), v6.getInt(v28), v6.getInt(v2_7));
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (int v0_39) {
            v16 = v2_9;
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

    public void updateModel(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTiktokVideoCommentAggregateChatModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
