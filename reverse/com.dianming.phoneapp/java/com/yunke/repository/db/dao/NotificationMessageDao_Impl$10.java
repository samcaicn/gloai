package com.yunke.repository.db.dao;
 class NotificationMessageDao_Impl$10 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.NotificationMessageDao_Impl this$0;

    NotificationMessageDao_Impl$10(com.yunke.repository.db.dao.NotificationMessageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE notification_message_table SET failCount = failCount + 1, updateTime = ? WHERE id = ?";
    }
}
