package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$18 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NotificationMessagePendingReplyDao_Impl$18(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public com.yunke.repository.db.table.NotificationMessagePendingReplyModel call()
    {
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v4 = 0;
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            boolean v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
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
        } catch (boolean v0_4) {
            v2_2.close();
            this.val$_statement.release();
            throw v0_4;
        }
        if (v2_2.moveToFirst()) {
            String v19;
            int v18 = v2_2.getInt(v0_3);
            if (!v2_2.isNull(v5_1)) {
                v19 = v2_2.getString(v5_1);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v2_2.isNull(v6_1)) {
                v20 = v2_2.getString(v6_1);
            } else {
                v20 = 0;
            }
            int v21;
            if (v2_2.getInt(v7_1) == 0) {
                v21 = 0;
            } else {
                v21 = 1;
            }
            int v22;
            if (v2_2.getInt(v8_1) == 0) {
                v22 = 0;
            } else {
                v22 = 1;
            }
            boolean v0_14;
            if (!v2_2.isNull(v9_1)) {
                v0_14 = v2_2.getString(v9_1);
            } else {
                v0_14 = 0;
            }
            boolean v0_16;
            java.util.Set v23 = com.yunke.repository.db.SetConverters.jsonToSet(v0_14);
            if (!v2_2.isNull(v10_1)) {
                v0_16 = v2_2.getString(v10_1);
            } else {
                v0_16 = 0;
            }
            String v30;
            java.util.Set v24 = com.yunke.repository.db.SetConverters.jsonToSet(v0_16);
            long v25 = v2_2.getLong(v11_1);
            long v27 = v2_2.getLong(v12_1);
            int v29 = v2_2.getInt(v13_1);
            if (!v2_2.isNull(v14_1)) {
                v30 = v2_2.getString(v14_1);
            } else {
                v30 = 0;
            }
            if (!v2_2.isNull(v15_1)) {
                v4 = v2_2.getString(v15_1);
            }
            v4 = new com.yunke.repository.db.table.NotificationMessagePendingReplyModel(v18, v19, v20, v21, v22, v23, v24, v25, v27, v29, v30, v4);
        }
        v2_2.close();
        this.val$_statement.release();
        return v4;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
