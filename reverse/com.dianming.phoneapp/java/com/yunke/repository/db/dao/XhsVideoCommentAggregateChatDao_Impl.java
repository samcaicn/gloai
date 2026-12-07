package com.yunke.repository.db.dao;
public final class XhsVideoCommentAggregateChatDao_Impl implements com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfXHSVideoCommentAggregateChatModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteTask_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend_1;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfXHSVideoCommentAggregateChatModel;

    public XhsVideoCommentAggregateChatDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfXHSVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$1(this, p2);
        this.__updateAdapterOfXHSVideoCommentAggregateChatModel = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend_1 = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteTask = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteTask_1 = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$6(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl$7(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao$DefaultImpls.executeInTransaction(p0, p1, p2);
    }

    static bridge synthetic com.yunke.repository.db.DataConverters b(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long aggregateChatInsert(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfXHSVideoCommentAggregateChatModel.insertAndReturnId(p3);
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
            Throwable v2_2 = this.__insertionAdapterOfXHSVideoCommentAggregateChatModel.insertAndReturnIdsList(p2);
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
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.l(this, p3), p4);
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel getAggregateChatNotSend(String p66)
    {
        int v2_14 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM xhs_video_comment_aggregate_chat_table WHERE userId=? AND isSend==0 AND sendStatus=0 limit 1", 1);
        if (p66 != null) {
            v2_14.bindString(1, p66);
        } else {
            v2_14.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_14, 0, 0);
        try {
            boolean v0_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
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
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_14;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_0;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v2_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_46) {
                v6.close();
                v16.release();
                throw v0_46;
            }
            if (!v6.moveToFirst()) {
                v5_0 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_14);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_13;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v3_8)) {
                    v45 = v6.getString(v3_8);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_2)) {
                    v46 = v6.getString(v4_2);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_4)) {
                    v47 = v6.getString(v5_4);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_27 = v19;
                String v50;
                if (!v6.isNull(v0_27)) {
                    v50 = v6.getString(v0_27);
                } else {
                    v50 = 0;
                }
                boolean v0_29 = v20;
                String v51;
                if (!v6.isNull(v0_29)) {
                    v51 = v6.getString(v0_29);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_35 = v25;
                if (!v6.isNull(v0_35)) {
                    v56 = v6.getString(v0_35);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_41 = v30;
                if (!v6.isNull(v0_41)) {
                    v61 = v6.getString(v0_41);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v2_12)) {
                    v64 = v6.getString(v2_12);
                } else {
                    v64 = 0;
                }
                v5_0 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_0;
        } catch (boolean v0_46) {
            v16 = v2_14;
        }
    }

    public java.util.List getTasksWithFailuresAndDistinctTaskKey()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT `xhs_video_comment_aggregate_chat_table`.`chatId` AS `chatId`, `xhs_video_comment_aggregate_chat_table`.`userId` AS `userId`, `xhs_video_comment_aggregate_chat_table`.`id` AS `id`, `xhs_video_comment_aggregate_chat_table`.`taskKey` AS `taskKey`, `xhs_video_comment_aggregate_chat_table`.`msgId` AS `msgId`, `xhs_video_comment_aggregate_chat_table`.`index` AS `index`, `xhs_video_comment_aggregate_chat_table`.`isSend` AS `isSend`, `xhs_video_comment_aggregate_chat_table`.`sendStatus` AS `sendStatus`, `xhs_video_comment_aggregate_chat_table`.`updateTime` AS `updateTime`, `xhs_video_comment_aggregate_chat_table`.`videoName` AS `videoName`, `xhs_video_comment_aggregate_chat_table`.`thirdUserId` AS `thirdUserId`, `xhs_video_comment_aggregate_chat_table`.`thirdUserNickName` AS `thirdUserNickName`, `xhs_video_comment_aggregate_chat_table`.`thirdFriendId` AS `thirdFriendId`, `xhs_video_comment_aggregate_chat_table`.`thirdFriendNickName` AS `thirdFriendNickName`, `xhs_video_comment_aggregate_chat_table`.`comment` AS `comment`, `xhs_video_comment_aggregate_chat_table`.`privateReply` AS `privateReply`, `xhs_video_comment_aggregate_chat_table`.`commentReply` AS `commentReply`, `xhs_video_comment_aggregate_chat_table`.`isLike` AS `isLike`, `xhs_video_comment_aggregate_chat_table`.`isFollow` AS `isFollow`, `xhs_video_comment_aggregate_chat_table`.`oneClickLeadStatus` AS `oneClickLeadStatus`, `xhs_video_comment_aggregate_chat_table`.`businessToolStatus` AS `businessToolStatus`, `xhs_video_comment_aggregate_chat_table`.`businessToolName` AS `businessToolName`, `xhs_video_comment_aggregate_chat_table`.`failuresNumber` AS `failuresNumber`, `xhs_video_comment_aggregate_chat_table`.`likeFrequency` AS `likeFrequency`, `xhs_video_comment_aggregate_chat_table`.`replyFrequency` AS `replyFrequency`, `xhs_video_comment_aggregate_chat_table`.`followFrequency` AS `followFrequency`, `xhs_video_comment_aggregate_chat_table`.`platform` AS `platform`, `xhs_video_comment_aggregate_chat_table`.`replyCommentPmEnabled` AS `replyCommentPmEnabled`, `xhs_video_comment_aggregate_chat_table`.`replyCommentPmType` AS `replyCommentPmType`, `xhs_video_comment_aggregate_chat_table`.`replyCommentPmContent` AS `replyCommentPmContent` FROM xhs_video_comment_aggregate_chat_table\n    WHERE taskKey != \'\' \n    AND taskKey IS NOT NULL\n    AND failuresNumber >= 3\n    GROUP BY taskKey\n    ORDER BY updateTime ASC\n    ", 0);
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
            String v6_33;
            int v15 = v5.getInt(7);
            if (!v5.isNull(8)) {
                v6_33 = Long.valueOf(v5.getLong(8));
            } else {
                v6_33 = 0;
            }
            String v17;
            java.util.Date v16 = this.__dataConverters.fromTimestamp(v6_33);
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
            String v34;
            int v30 = v5.getInt(22);
            int v31 = v5.getInt(23);
            int v32 = v5.getInt(24);
            int v33 = v5.getInt(25);
            if (!v5.isNull(26)) {
                v34 = v5.getString(26);
            } else {
                v34 = 0;
            }
            String v37;
            int v35 = v5.getInt(27);
            int v36 = v5.getInt(28);
            if (!v5.isNull(29)) {
                v37 = v5.getString(29);
            } else {
                v37 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v8, v9, v10_1, v11_1, v12_1, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageFromId(int p66)
    {
        int v3_12 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM xhs_video_comment_aggregate_chat_table WHERE chatId =?", 1);
        v3_12.bindLong(1, ((long) p66));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_12, 0, 0);
        try {
            boolean v0_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v2_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v3_12;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_1;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v3_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_46) {
                v6.close();
                v16.release();
                throw v0_46;
            }
            if (!v6.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_13);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_14;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_14 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_14 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_14);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v2_8)) {
                    v45 = v6.getString(v2_8);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_2)) {
                    v46 = v6.getString(v4_2);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_4)) {
                    v47 = v6.getString(v5_4);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_27 = v19;
                String v50;
                if (!v6.isNull(v0_27)) {
                    v50 = v6.getString(v0_27);
                } else {
                    v50 = 0;
                }
                boolean v0_29 = v20;
                String v51;
                if (!v6.isNull(v0_29)) {
                    v51 = v6.getString(v0_29);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_35 = v25;
                if (!v6.isNull(v0_35)) {
                    v56 = v6.getString(v0_35);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_41 = v30;
                if (!v6.isNull(v0_41)) {
                    v61 = v6.getString(v0_41);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v3_11)) {
                    v64 = v6.getString(v3_11);
                } else {
                    v64 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_1;
        } catch (boolean v0_46) {
            v16 = v3_12;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByAccount(String p64, Integer p65, String p66, String p67)
    {
        int v4_26 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND (? = \'\' OR thirdUserId = ?)\n    AND (? = \'\' OR thirdUserNickName = ?)\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 6);
        if (p64 != null) {
            v4_26.bindString(1, p64);
        } else {
            v4_26.bindNull(1);
        }
        if (p66 != 0) {
            v4_26.bindString(2, p66);
        } else {
            v4_26.bindNull(2);
        }
        if (p66 != 0) {
            v4_26.bindString(3, p66);
        } else {
            v4_26.bindNull(3);
        }
        if (p67 != 0) {
            v4_26.bindString(4, p67);
        } else {
            v4_26.bindNull(4);
        }
        if (p67 != 0) {
            v4_26.bindString(5, p67);
        } else {
            v4_26.bindNull(5);
        }
        if (p65 != null) {
            v4_26.bindLong(6, ((long) p65.intValue()));
        } else {
            v4_26.bindNull(6);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_26, 0, 0);
        try {
            boolean v0_52 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "videoName");
            boolean v2_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserId");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserNickName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v4_26;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_0;
                int v66_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendNickName");
                int v67_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "comment");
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
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "followFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "platform");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmEnabled");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmType");
                int v4_24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v5_0.close();
                v16.release();
                throw v0_48;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v34;
                int v33 = v5_0.getInt(v0_52);
                if (!v5_0.isNull(v7_3)) {
                    v34 = v5_0.getString(v7_3);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v5_0.isNull(v8_1)) {
                    v35 = v5_0.getString(v8_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v5_0.isNull(v9_1)) {
                    v36 = v5_0.getString(v9_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v5_0.isNull(v10_1)) {
                    v37 = v5_0.getString(v10_1);
                } else {
                    v37 = 0;
                }
                int v39;
                int v38 = v5_0.getInt(v11_1);
                if (v5_0.getInt(v12_1) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                boolean v0_13;
                int v40 = v5_0.getInt(v13_1);
                if (!v5_0.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v42;
                java.util.Date v41 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v5_0.isNull(v15_1)) {
                    v42 = v5_0.getString(v15_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v5_0.isNull(v2_10)) {
                    v43 = v5_0.getString(v2_10);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v5_0.isNull(v3_5)) {
                    v44 = v5_0.getString(v3_5);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v5_0.isNull(v6_1)) {
                    v45 = v5_0.getString(v6_1);
                } else {
                    v45 = 0;
                }
                boolean v0_23 = v66_1;
                String v46;
                if (!v5_0.isNull(v0_23)) {
                    v46 = v5_0.getString(v0_23);
                } else {
                    v46 = 0;
                }
                boolean v0_26 = v67_1;
                String v47;
                if (!v5_0.isNull(v0_26)) {
                    v47 = v5_0.getString(v0_26);
                } else {
                    v47 = 0;
                }
                boolean v0_28 = v17;
                String v48;
                if (!v5_0.isNull(v0_28)) {
                    v48 = v5_0.getString(v0_28);
                } else {
                    v48 = 0;
                }
                boolean v0_30 = v18;
                String v49;
                if (!v5_0.isNull(v0_30)) {
                    v49 = v5_0.getString(v0_30);
                } else {
                    v49 = 0;
                }
                String v54;
                int v50 = v5_0.getInt(v19);
                int v51 = v5_0.getInt(v20);
                int v52 = v5_0.getInt(v21);
                int v53 = v5_0.getInt(v22);
                boolean v0_36 = v23;
                if (!v5_0.isNull(v0_36)) {
                    v54 = v5_0.getString(v0_36);
                } else {
                    v54 = 0;
                }
                String v59;
                int v55 = v5_0.getInt(v24);
                int v56 = v5_0.getInt(v25);
                int v57 = v5_0.getInt(v26);
                int v58 = v5_0.getInt(v27);
                boolean v0_42 = v28;
                if (!v5_0.isNull(v0_42)) {
                    v59 = v5_0.getString(v0_42);
                } else {
                    v59 = 0;
                }
                String v62;
                int v60 = v5_0.getInt(v29);
                int v61 = v5_0.getInt(v30);
                if (!v5_0.isNull(v4_24)) {
                    v62 = v5_0.getString(v4_24);
                } else {
                    v62 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62);
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (boolean v0_48) {
            v16 = v4_26;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKey(String p63, Integer p64, String p65, String p66, String p67)
    {
        int v5_27 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND (? = \'\' OR thirdUserNickName = ?)\n    AND taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 6);
        if (p63 != null) {
            v5_27.bindString(1, p63);
        } else {
            v5_27.bindNull(1);
        }
        if (p65 != 0) {
            v5_27.bindString(2, p65);
        } else {
            v5_27.bindNull(2);
        }
        if (p66 != 0) {
            v5_27.bindString(3, p66);
        } else {
            v5_27.bindNull(3);
        }
        if (p66 != 0) {
            v5_27.bindString(4, p66);
        } else {
            v5_27.bindNull(4);
        }
        if (p67 != 0) {
            v5_27.bindString(5, p67);
        } else {
            v5_27.bindNull(5);
        }
        if (p64 != null) {
            v5_27.bindLong(6, ((long) p64.intValue()));
        } else {
            v5_27.bindNull(6);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v5_27, 0, 0);
        try {
            boolean v0_52 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "chatId");
            com.yunke.repository.db.DataConverters v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "userId");
            long v8_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "videoName");
            boolean v2_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "thirdUserId");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "thirdUserNickName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v5_27;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_0;
                int v65_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "thirdFriendNickName");
                int v66_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "comment");
                int v67_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "privateReply");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "commentReply");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "isLike");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "isFollow");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "oneClickLeadStatus");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "businessToolStatus");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "businessToolName");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "failuresNumber");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "likeFrequency");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "replyFrequency");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "followFrequency");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "platform");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "replyCommentPmEnabled");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "replyCommentPmType");
                int v5_25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v4_1.close();
                v16.release();
                throw v0_48;
            }
            if (!v4_1.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v33;
                int v32 = v4_1.getInt(v0_52);
                if (!v4_1.isNull(v6_2)) {
                    v33 = v4_1.getString(v6_2);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v4_1.isNull(v8_2)) {
                    v34 = v4_1.getString(v8_2);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v4_1.isNull(v9_1)) {
                    v35 = v4_1.getString(v9_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v4_1.isNull(v10_1)) {
                    v36 = v4_1.getString(v10_1);
                } else {
                    v36 = 0;
                }
                int v38;
                int v37 = v4_1.getInt(v11_1);
                if (v4_1.getInt(v12_1) == 0) {
                    v38 = 0;
                } else {
                    v38 = 1;
                }
                boolean v0_13;
                int v39 = v4_1.getInt(v13_1);
                if (!v4_1.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v4_1.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v41;
                java.util.Date v40 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v4_1.isNull(v15_1)) {
                    v41 = v4_1.getString(v15_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v4_1.isNull(v2_10)) {
                    v42 = v4_1.getString(v2_10);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v4_1.isNull(v3_5)) {
                    v43 = v4_1.getString(v3_5);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v4_1.isNull(v7_1)) {
                    v44 = v4_1.getString(v7_1);
                } else {
                    v44 = 0;
                }
                boolean v0_23 = v65_1;
                String v45;
                if (!v4_1.isNull(v0_23)) {
                    v45 = v4_1.getString(v0_23);
                } else {
                    v45 = 0;
                }
                boolean v0_25 = v66_1;
                String v46;
                if (!v4_1.isNull(v0_25)) {
                    v46 = v4_1.getString(v0_25);
                } else {
                    v46 = 0;
                }
                boolean v0_27 = v67_1;
                String v47;
                if (!v4_1.isNull(v0_27)) {
                    v47 = v4_1.getString(v0_27);
                } else {
                    v47 = 0;
                }
                boolean v0_30 = v17;
                String v48;
                if (!v4_1.isNull(v0_30)) {
                    v48 = v4_1.getString(v0_30);
                } else {
                    v48 = 0;
                }
                String v53;
                int v49 = v4_1.getInt(v18);
                int v50 = v4_1.getInt(v19);
                int v51 = v4_1.getInt(v20);
                int v52 = v4_1.getInt(v21);
                boolean v0_36 = v22;
                if (!v4_1.isNull(v0_36)) {
                    v53 = v4_1.getString(v0_36);
                } else {
                    v53 = 0;
                }
                String v58;
                int v54 = v4_1.getInt(v23);
                int v55 = v4_1.getInt(v24);
                int v56 = v4_1.getInt(v25);
                int v57 = v4_1.getInt(v26);
                boolean v0_42 = v27;
                if (!v4_1.isNull(v0_42)) {
                    v58 = v4_1.getString(v0_42);
                } else {
                    v58 = 0;
                }
                String v61;
                int v59 = v4_1.getInt(v28);
                int v60 = v4_1.getInt(v29);
                if (!v4_1.isNull(v5_25)) {
                    v61 = v4_1.getString(v5_25);
                } else {
                    v61 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61);
            }
            v4_1.close();
            v16.release();
            return v3_0;
        } catch (boolean v0_48) {
            v16 = v5_27;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKeyOne(Integer p66, String p67)
    {
        int v2_17 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE  taskKey =?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p67 != null) {
            v2_17.bindString(1, p67);
        } else {
            v2_17.bindNull(1);
        }
        if (p66 != null) {
            v2_17.bindLong(2, ((long) p66.intValue()));
        } else {
            v2_17.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_17, 0, 0);
        try {
            boolean v0_34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_17;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_1;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v6.close();
                v16.release();
                throw v0_48;
            }
            if (!v6.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_34);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_14;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_14 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_14 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_14);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v3_9)) {
                    v45 = v6.getString(v3_9);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_1)) {
                    v46 = v6.getString(v4_1);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_5)) {
                    v47 = v6.getString(v5_5);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_28 = v19;
                String v50;
                if (!v6.isNull(v0_28)) {
                    v50 = v6.getString(v0_28);
                } else {
                    v50 = 0;
                }
                boolean v0_30 = v20;
                String v51;
                if (!v6.isNull(v0_30)) {
                    v51 = v6.getString(v0_30);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_37 = v25;
                if (!v6.isNull(v0_37)) {
                    v56 = v6.getString(v0_37);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_43 = v30;
                if (!v6.isNull(v0_43)) {
                    v61 = v6.getString(v0_43);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v2_15)) {
                    v64 = v6.getString(v2_15);
                } else {
                    v64 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_1;
        } catch (boolean v0_48) {
            v16 = v2_17;
        }
    }

    public java.util.List selectPrivateSendMessageInteractionModel(String p68)
    {
        java.util.ArrayList v2_16 = androidx.room.RoomSQLiteQuery.acquire("select * from xhs_video_comment_aggregate_chat_table where userId=?", 1);
        if (p68 != null) {
            v2_16.bindString(1, p68);
        } else {
            v2_16.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_16, 0, 0);
        try {
            Throwable v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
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
            androidx.room.RoomSQLiteQuery v16 = v2_16;
            try {
                int v17_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendNickName");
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
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
                java.util.ArrayList v2_14 = new java.util.ArrayList(v6.getCount());
            } catch (Throwable v0_28) {
                v6.close();
                v16.release();
                throw v0_28;
            }
            while (v6.moveToNext()) {
                String v37;
                int v36 = v6.getInt(v0_3);
                if (!v6.isNull(v7_1)) {
                    v37 = v6.getString(v7_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v8_1)) {
                    v38 = v6.getString(v8_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v9_1)) {
                    v39 = v6.getString(v9_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v6.isNull(v10_1)) {
                    v40 = v6.getString(v10_1);
                } else {
                    v40 = 0;
                }
                int v42;
                int v41 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v42 = 0;
                } else {
                    v42 = 1;
                }
                int v5_13;
                int v43 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v5_13 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v5_13 = 0;
                }
                Throwable v66 = v0_3;
                String v45;
                java.util.Date v44_1 = this.__dataConverters.fromTimestamp(v5_13);
                if (!v6.isNull(v15_1)) {
                    v45 = v6.getString(v15_1);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v3_2)) {
                    v46 = v6.getString(v3_2);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v4_2)) {
                    v47 = v6.getString(v4_2);
                } else {
                    v47 = 0;
                }
                Throwable v0_11 = v34;
                String v48;
                if (!v6.isNull(v0_11)) {
                    v48 = v6.getString(v0_11);
                } else {
                    v48 = 0;
                }
                int v5_16 = v17_14;
                String v49;
                if (!v6.isNull(v5_16)) {
                    v49 = v6.getString(v5_16);
                } else {
                    v49 = 0;
                }
                v34 = v0_11;
                Throwable v0_12 = v18;
                String v50;
                if (!v6.isNull(v0_12)) {
                    v50 = v6.getString(v0_12);
                } else {
                    v50 = 0;
                }
                v18 = v0_12;
                Throwable v0_13 = v19;
                String v51;
                if (!v6.isNull(v0_13)) {
                    v51 = v6.getString(v0_13);
                } else {
                    v51 = 0;
                }
                v19 = v0_13;
                Throwable v0_14 = v20;
                String v52;
                if (!v6.isNull(v0_14)) {
                    v52 = v6.getString(v0_14);
                } else {
                    v52 = 0;
                }
                v20 = v0_14;
                Throwable v0_15 = v21;
                String v57;
                int v53 = v6.getInt(v0_15);
                v21 = v0_15;
                Throwable v0_16 = v22;
                int v54 = v6.getInt(v0_16);
                v22 = v0_16;
                Throwable v0_17 = v23;
                int v55 = v6.getInt(v0_17);
                v23 = v0_17;
                Throwable v0_18 = v24;
                int v56 = v6.getInt(v0_18);
                v24 = v0_18;
                Throwable v0_19 = v25;
                if (!v6.isNull(v0_19)) {
                    v57 = v6.getString(v0_19);
                } else {
                    v57 = 0;
                }
                v25 = v0_19;
                Throwable v0_20 = v26;
                String v62;
                int v58 = v6.getInt(v0_20);
                v26 = v0_20;
                Throwable v0_21 = v27;
                int v59 = v6.getInt(v0_21);
                v27 = v0_21;
                Throwable v0_22 = v28;
                int v60 = v6.getInt(v0_22);
                v28 = v0_22;
                Throwable v0_23 = v29;
                int v61 = v6.getInt(v0_23);
                v29 = v0_23;
                Throwable v0_24 = v30;
                if (!v6.isNull(v0_24)) {
                    v62 = v6.getString(v0_24);
                } else {
                    v62 = 0;
                }
                v30 = v0_24;
                Throwable v0_25 = v31;
                String v65;
                int v63 = v6.getInt(v0_25);
                v31 = v0_25;
                Throwable v0_26 = v32;
                int v64 = v6.getInt(v0_26);
                v32 = v0_26;
                Throwable v0_27 = v33;
                if (!v6.isNull(v0_27)) {
                    v65 = v6.getString(v0_27);
                } else {
                    v65 = 0;
                }
                v33 = v0_27;
                v2_14.add(new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v36, v37, v38, v39, v40, v41, v42, v43, v44_1, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64, v65));
                v17_14 = v5_16;
                v0_3 = v66;
            }
            v6.close();
            v16.release();
            return v2_14;
        } catch (Throwable v0_28) {
            v16 = v2_16;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p66, Integer p67)
    {
        int v2_17 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p66 != null) {
            v2_17.bindString(1, p66);
        } else {
            v2_17.bindNull(1);
        }
        if (p67 != null) {
            v2_17.bindLong(2, ((long) p67.intValue()));
        } else {
            v2_17.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_17, 0, 0);
        try {
            boolean v0_34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_17;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_1;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v6.close();
                v16.release();
                throw v0_48;
            }
            if (!v6.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_34);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_14;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_14 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_14 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_14);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v3_9)) {
                    v45 = v6.getString(v3_9);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_1)) {
                    v46 = v6.getString(v4_1);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_5)) {
                    v47 = v6.getString(v5_5);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_28 = v19;
                String v50;
                if (!v6.isNull(v0_28)) {
                    v50 = v6.getString(v0_28);
                } else {
                    v50 = 0;
                }
                boolean v0_30 = v20;
                String v51;
                if (!v6.isNull(v0_30)) {
                    v51 = v6.getString(v0_30);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_37 = v25;
                if (!v6.isNull(v0_37)) {
                    v56 = v6.getString(v0_37);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_43 = v30;
                if (!v6.isNull(v0_43)) {
                    v61 = v6.getString(v0_43);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v2_15)) {
                    v64 = v6.getString(v2_15);
                } else {
                    v64 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_1;
        } catch (boolean v0_48) {
            v16 = v2_17;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel(String p64, Integer p65, String p66, String p67)
    {
        int v4_24 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND thirdUserId =?\n    AND (? = \'\' OR thirdUserNickName = ?)\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 5);
        if (p64 != null) {
            v4_24.bindString(1, p64);
        } else {
            v4_24.bindNull(1);
        }
        if (p66 != 0) {
            v4_24.bindString(2, p66);
        } else {
            v4_24.bindNull(2);
        }
        if (p67 != 0) {
            v4_24.bindString(3, p67);
        } else {
            v4_24.bindNull(3);
        }
        if (p67 != 0) {
            v4_24.bindString(4, p67);
        } else {
            v4_24.bindNull(4);
        }
        if (p65 != null) {
            v4_24.bindLong(5, ((long) p65.intValue()));
        } else {
            v4_24.bindNull(5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_24, 0, 0);
        try {
            boolean v0_51 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "videoName");
            boolean v2_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserId");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdUserNickName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v4_24;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v3_0;
                int v66_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "thirdFriendNickName");
                int v67_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "comment");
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
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "followFrequency");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "platform");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmEnabled");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmType");
                int v4_22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v5_0.close();
                v16.release();
                throw v0_48;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                String v34;
                int v33 = v5_0.getInt(v0_51);
                if (!v5_0.isNull(v7_3)) {
                    v34 = v5_0.getString(v7_3);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v5_0.isNull(v8_1)) {
                    v35 = v5_0.getString(v8_1);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v5_0.isNull(v9_1)) {
                    v36 = v5_0.getString(v9_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v5_0.isNull(v10_1)) {
                    v37 = v5_0.getString(v10_1);
                } else {
                    v37 = 0;
                }
                int v39;
                int v38 = v5_0.getInt(v11_1);
                if (v5_0.getInt(v12_1) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                boolean v0_13;
                int v40 = v5_0.getInt(v13_1);
                if (!v5_0.isNull(v14_1)) {
                    v0_13 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_13 = 0;
                }
                String v42;
                java.util.Date v41 = this.__dataConverters.fromTimestamp(v0_13);
                if (!v5_0.isNull(v15_1)) {
                    v42 = v5_0.getString(v15_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v5_0.isNull(v2_10)) {
                    v43 = v5_0.getString(v2_10);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v5_0.isNull(v3_5)) {
                    v44 = v5_0.getString(v3_5);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v5_0.isNull(v6_1)) {
                    v45 = v5_0.getString(v6_1);
                } else {
                    v45 = 0;
                }
                boolean v0_23 = v66_1;
                String v46;
                if (!v5_0.isNull(v0_23)) {
                    v46 = v5_0.getString(v0_23);
                } else {
                    v46 = 0;
                }
                boolean v0_25 = v67_1;
                String v47;
                if (!v5_0.isNull(v0_25)) {
                    v47 = v5_0.getString(v0_25);
                } else {
                    v47 = 0;
                }
                boolean v0_27 = v17;
                String v48;
                if (!v5_0.isNull(v0_27)) {
                    v48 = v5_0.getString(v0_27);
                } else {
                    v48 = 0;
                }
                boolean v0_29 = v18;
                String v49;
                if (!v5_0.isNull(v0_29)) {
                    v49 = v5_0.getString(v0_29);
                } else {
                    v49 = 0;
                }
                String v54;
                int v50 = v5_0.getInt(v19);
                int v51 = v5_0.getInt(v20);
                int v52 = v5_0.getInt(v21);
                int v53 = v5_0.getInt(v22);
                boolean v0_36 = v23;
                if (!v5_0.isNull(v0_36)) {
                    v54 = v5_0.getString(v0_36);
                } else {
                    v54 = 0;
                }
                String v59;
                int v55 = v5_0.getInt(v24);
                int v56 = v5_0.getInt(v25);
                int v57 = v5_0.getInt(v26);
                int v58 = v5_0.getInt(v27);
                boolean v0_42 = v28;
                if (!v5_0.isNull(v0_42)) {
                    v59 = v5_0.getString(v0_42);
                } else {
                    v59 = 0;
                }
                String v62;
                int v60 = v5_0.getInt(v29);
                int v61 = v5_0.getInt(v30);
                if (!v5_0.isNull(v4_22)) {
                    v62 = v5_0.getString(v4_22);
                } else {
                    v62 = 0;
                }
                v3_0 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62);
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (boolean v0_48) {
            v16 = v4_24;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModelByToday(String p66, Integer p67)
    {
        int v2_17 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime DESC\n    LIMIT ?\n ", 2);
        if (p66 != null) {
            v2_17.bindString(1, p66);
        } else {
            v2_17.bindNull(1);
        }
        if (p67 != null) {
            v2_17.bindLong(2, ((long) p67.intValue()));
        } else {
            v2_17.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_17, 0, 0);
        try {
            boolean v0_34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_17;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_1;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v6.close();
                v16.release();
                throw v0_48;
            }
            if (!v6.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_34);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_14;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_14 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_14 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_14);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v3_9)) {
                    v45 = v6.getString(v3_9);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_1)) {
                    v46 = v6.getString(v4_1);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_5)) {
                    v47 = v6.getString(v5_5);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_28 = v19;
                String v50;
                if (!v6.isNull(v0_28)) {
                    v50 = v6.getString(v0_28);
                } else {
                    v50 = 0;
                }
                boolean v0_30 = v20;
                String v51;
                if (!v6.isNull(v0_30)) {
                    v51 = v6.getString(v0_30);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_37 = v25;
                if (!v6.isNull(v0_37)) {
                    v56 = v6.getString(v0_37);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_43 = v30;
                if (!v6.isNull(v0_43)) {
                    v61 = v6.getString(v0_43);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v2_15)) {
                    v64 = v6.getString(v2_15);
                } else {
                    v64 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_1;
        } catch (boolean v0_48) {
            v16 = v2_17;
        }
    }

    public com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyModel(String p66, Integer p67)
    {
        int v2_17 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM xhs_video_comment_aggregate_chat_table\n    WHERE userId = ?\n    AND failuresNumber < 3\n    ORDER BY\n        updateTime ASC\n    LIMIT ?\n ", 2);
        if (p66 != null) {
            v2_17.bindString(1, p66);
        } else {
            v2_17.bindNull(1);
        }
        if (p67 != null) {
            v2_17.bindLong(2, ((long) p67.intValue()));
        } else {
            v2_17.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_17, 0, 0);
        try {
            boolean v0_34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chatId");
            com.yunke.repository.db.DataConverters v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "msgId");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSend");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "videoName");
            boolean v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserId");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdUserNickName");
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "thirdFriendId");
            androidx.room.RoomSQLiteQuery v16 = v2_17;
            try {
                com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v5_1;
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
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "followFrequency");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "platform");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmEnabled");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmType");
                int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "replyCommentPmContent");
            } catch (boolean v0_48) {
                v6.close();
                v16.release();
                throw v0_48;
            }
            if (!v6.moveToFirst()) {
                v5_1 = 0;
            } else {
                String v36;
                int v35 = v6.getInt(v0_34);
                if (!v6.isNull(v7_3)) {
                    v36 = v6.getString(v7_3);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v6.isNull(v8_1)) {
                    v37 = v6.getString(v8_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v6.isNull(v9_1)) {
                    v38 = v6.getString(v9_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v6.isNull(v10_1)) {
                    v39 = v6.getString(v10_1);
                } else {
                    v39 = 0;
                }
                int v41;
                int v40 = v6.getInt(v11_1);
                if (v6.getInt(v12_1) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                boolean v0_14;
                int v42 = v6.getInt(v13_1);
                if (!v6.isNull(v14_1)) {
                    v0_14 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_14 = 0;
                }
                String v44;
                java.util.Date v43 = this.__dataConverters.fromTimestamp(v0_14);
                if (!v6.isNull(v15_1)) {
                    v44 = v6.getString(v15_1);
                } else {
                    v44 = 0;
                }
                String v45;
                if (!v6.isNull(v3_9)) {
                    v45 = v6.getString(v3_9);
                } else {
                    v45 = 0;
                }
                String v46;
                if (!v6.isNull(v4_1)) {
                    v46 = v6.getString(v4_1);
                } else {
                    v46 = 0;
                }
                String v47;
                if (!v6.isNull(v5_5)) {
                    v47 = v6.getString(v5_5);
                } else {
                    v47 = 0;
                }
                boolean v0_23 = v17;
                String v48;
                if (!v6.isNull(v0_23)) {
                    v48 = v6.getString(v0_23);
                } else {
                    v48 = 0;
                }
                boolean v0_25 = v18;
                String v49;
                if (!v6.isNull(v0_25)) {
                    v49 = v6.getString(v0_25);
                } else {
                    v49 = 0;
                }
                boolean v0_28 = v19;
                String v50;
                if (!v6.isNull(v0_28)) {
                    v50 = v6.getString(v0_28);
                } else {
                    v50 = 0;
                }
                boolean v0_30 = v20;
                String v51;
                if (!v6.isNull(v0_30)) {
                    v51 = v6.getString(v0_30);
                } else {
                    v51 = 0;
                }
                String v56;
                int v52 = v6.getInt(v21);
                int v53 = v6.getInt(v22);
                int v54 = v6.getInt(v23);
                int v55 = v6.getInt(v24);
                boolean v0_37 = v25;
                if (!v6.isNull(v0_37)) {
                    v56 = v6.getString(v0_37);
                } else {
                    v56 = 0;
                }
                String v61;
                int v57 = v6.getInt(v26);
                int v58 = v6.getInt(v27);
                int v59 = v6.getInt(v28);
                int v60 = v6.getInt(v29);
                boolean v0_43 = v30;
                if (!v6.isNull(v0_43)) {
                    v61 = v6.getString(v0_43);
                } else {
                    v61 = 0;
                }
                String v64;
                int v62 = v6.getInt(v31);
                int v63 = v6.getInt(v32);
                if (!v6.isNull(v2_15)) {
                    v64 = v6.getString(v2_15);
                } else {
                    v64 = 0;
                }
                v5_1 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, v59, v60, v61, v62, v63, v64);
            }
            v6.close();
            v16.release();
            return v5_1;
        } catch (boolean v0_48) {
            v16 = v2_17;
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

    public void updateModel(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfXHSVideoCommentAggregateChatModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
