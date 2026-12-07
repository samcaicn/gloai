package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$8 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;

    NotificationMessagePendingReplyDao_Impl$8(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "\n\t\tUPDATE notification_message_pending_reply_table\n\t\tSET updateTime = ?,\n\t\t    msgCount = msgCount + 1,\n\t\t    isMatchKeyword = (isMatchKeyword OR ?)\n\t\tWHERE userId = ? AND senderName = ? AND isCloneApp = ?\n\t\t";
    }
}
