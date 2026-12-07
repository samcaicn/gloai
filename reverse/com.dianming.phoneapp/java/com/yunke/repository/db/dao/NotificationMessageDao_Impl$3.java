package com.yunke.repository.db.dao;
 class NotificationMessageDao_Impl$3 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.NotificationMessageDao_Impl this$0;

    NotificationMessageDao_Impl$3(com.yunke.repository.db.dao.NotificationMessageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.NotificationMessageModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getSenderName() != null) {
            p5.bindString(3, p6.getSenderName());
        } else {
            p5.bindNull(3);
        }
        if (p6.getMessageContent() != null) {
            p5.bindString(4, p6.getMessageContent());
        } else {
            p5.bindNull(4);
        }
        p5.bindLong(5, ((long) p6.getNotificationUserId()));
        p5.bindLong(6, ((long) p6.getWechatInstanceNumber()));
        if (p6.getCompositeKey() != null) {
            p5.bindString(7, p6.getCompositeKey());
        } else {
            p5.bindNull(7);
        }
        if (p6.getPackageName() != null) {
            p5.bindString(8, p6.getPackageName());
        } else {
            p5.bindNull(8);
        }
        if (p6.getOriginalNotificationKey() != null) {
            p5.bindString(9, p6.getOriginalNotificationKey());
        } else {
            p5.bindNull(9);
        }
        p5.bindLong(10, ((long) p6.getMessageType()));
        p5.bindLong(11, ((long) p6.getExceptionType()));
        if (p6.getGroupName() != null) {
            p5.bindString(12, p6.getGroupName());
        } else {
            p5.bindNull(12);
        }
        p5.bindLong(13, p6.getReceiveTime());
        p5.bindLong(14, p6.getNotificationPostTime());
        p5.bindLong(15, ((long) p6.isCloneApp()));
        if (p6.getUserHandle() != null) {
            p5.bindString(16, p6.getUserHandle());
        } else {
            p5.bindNull(16);
        }
        p5.bindLong(17, ((long) p6.getNotificationId()));
        if (p6.getRemark() != null) {
            p5.bindString(18, p6.getRemark());
        } else {
            p5.bindNull(18);
        }
        p5.bindLong(19, p6.getCreateTime());
        p5.bindLong(20, p6.getUpdateTime());
        p5.bindLong(21, ((long) p6.getFailCount()));
        p5.bindLong(22, ((long) p6.getSaveState()));
        p5.bindLong(23, ((long) p6.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.NotificationMessageModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `notification_message_table` SET `id` = ?,`userId` = ?,`senderName` = ?,`messageContent` = ?,`notificationUserId` = ?,`wechatInstanceNumber` = ?,`compositeKey` = ?,`packageName` = ?,`originalNotificationKey` = ?,`messageType` = ?,`exceptionType` = ?,`groupName` = ?,`receiveTime` = ?,`notificationPostTime` = ?,`isCloneApp` = ?,`userHandle` = ?,`notificationId` = ?,`remark` = ?,`createTime` = ?,`updateTime` = ?,`failCount` = ?,`saveState` = ? WHERE `id` = ?";
    }
}
