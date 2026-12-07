package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$6 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;

    NotificationMessagePendingReplyDao_Impl$6(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE notification_message_pending_reply_table SET updateTime = ?, msgCount = msgCount + 1 WHERE userId = ? AND senderName = ? AND isCloneApp = ?";
    }
}
