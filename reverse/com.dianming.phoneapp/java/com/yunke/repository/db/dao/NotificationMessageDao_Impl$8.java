package com.yunke.repository.db.dao;
 class NotificationMessageDao_Impl$8 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.NotificationMessageDao_Impl this$0;

    NotificationMessageDao_Impl$8(com.yunke.repository.db.dao.NotificationMessageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM notification_message_table WHERE exceptionType = ? AND receiveTime BETWEEN ? AND ?";
    }
}
