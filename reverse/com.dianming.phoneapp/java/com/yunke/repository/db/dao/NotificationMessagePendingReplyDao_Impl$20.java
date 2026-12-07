package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$20 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NotificationMessagePendingReplyDao_Impl$20(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public java.util.List call()
    {
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "senderName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isCloneApp");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isMatchKeyword");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "fuzzyKeywords");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "exactKeywords");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "replyId");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "defReplyId");
            java.util.ArrayList v3_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_2) {
            v2_2.close();
            this.val$_statement.release();
            throw v0_2;
        }
        while (v2_2.moveToNext()) {
            String v18;
            int v17 = v2_2.getInt(v0_1);
            if (!v2_2.isNull(v5_1)) {
                v18 = v2_2.getString(v5_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_2.isNull(v6_1)) {
                v19 = v2_2.getString(v6_1);
            } else {
                v19 = 0;
            }
            int v20;
            if (v2_2.getInt(v7_1) == 0) {
                v20 = 0;
            } else {
                v20 = 1;
            }
            int v21;
            if (v2_2.getInt(v8_1) == 0) {
                v21 = 0;
            } else {
                v21 = 1;
            }
            com.yunke.repository.db.table.NotificationMessagePendingReplyModel v4_15;
            if (!v2_2.isNull(v9_1)) {
                v4_15 = v2_2.getString(v9_1);
            } else {
                v4_15 = 0;
            }
            com.yunke.repository.db.table.NotificationMessagePendingReplyModel v4_17;
            java.util.Set v22 = com.yunke.repository.db.SetConverters.jsonToSet(v4_15);
            if (!v2_2.isNull(v10_1)) {
                v4_17 = v2_2.getString(v10_1);
            } else {
                v4_17 = 0;
            }
            String v29;
            java.util.Set v23 = com.yunke.repository.db.SetConverters.jsonToSet(v4_17);
            long v24 = v2_2.getLong(v11_1);
            long v26 = v2_2.getLong(v12_1);
            int v28 = v2_2.getInt(v13_1);
            if (!v2_2.isNull(v14_1)) {
                v29 = v2_2.getString(v14_1);
            } else {
                v29 = 0;
            }
            String v30;
            if (!v2_2.isNull(v15_1)) {
                v30 = v2_2.getString(v15_1);
            } else {
                v30 = 0;
            }
            v3_1.add(new com.yunke.repository.db.table.NotificationMessagePendingReplyModel(v17, v18, v19, v20, v21, v22, v23, v24, v26, v28, v29, v30));
        }
        v2_2.close();
        this.val$_statement.release();
        return v3_1;
    }
}
