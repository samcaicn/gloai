package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$8 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    TiktokVideoCommentMessageReplyDao_Impl$8(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "status");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            java.util.ArrayList v8_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_4) {
            v2_2.close();
            this.val$_statement.release();
            throw v0_4;
        }
        while (v2_2.moveToNext()) {
            String v11;
            if (!v2_2.isNull(v0_1)) {
                v11 = v2_2.getString(v0_1);
            } else {
                v11 = 0;
            }
            String v12;
            if (!v2_2.isNull(v3_1)) {
                v12 = v2_2.getString(v3_1);
            } else {
                v12 = 0;
            }
            v8_1.add(new com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel(v11, v12, v2_2.getInt(v5_1), v2_2.getLong(v6_1), v2_2.getLong(v7_1)));
        }
        v2_2.close();
        this.val$_statement.release();
        return v8_1;
    }
}
