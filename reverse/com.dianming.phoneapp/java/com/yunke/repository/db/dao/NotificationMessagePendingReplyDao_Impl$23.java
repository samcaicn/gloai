package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$23 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NotificationMessagePendingReplyDao_Impl$23(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public Integer call()
    {
        androidx.room.RoomSQLiteQuery v0_4 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        Integer v1_0;
        if (!v0_4.moveToFirst()) {
            v1_0 = Integer.valueOf(0);
        } else {
            v1_0 = Integer.valueOf(v0_4.getInt(0));
        }
        v0_4.close();
        this.val$_statement.release();
        return v1_0;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
