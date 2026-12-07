package com.yunke.repository.db.dao;
 class NotificationMessageDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.NotificationMessageDao_Impl this$0;

    NotificationMessageDao_Impl$2(com.yunke.repository.db.dao.NotificationMessageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.repository.db.table.NotificationMessageModel p4)
    {
        p3.bindLong(1, ((long) p4.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.NotificationMessageModel) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `notification_message_table` WHERE `id` = ?";
    }
}
