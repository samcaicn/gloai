package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;

    NotificationMessagePendingReplyDao_Impl$1(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p6)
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
        p5.bindLong(4, ((long) p6.isCloneApp()));
        p5.bindLong(5, ((long) p6.isMatchKeyword()));
        String v0_8 = com.yunke.repository.db.SetConverters.setToJson(p6.getFuzzyKeywords());
        if (v0_8 != null) {
            p5.bindString(6, v0_8);
        } else {
            p5.bindNull(6);
        }
        String v0_10 = com.yunke.repository.db.SetConverters.setToJson(p6.getExactKeywords());
        if (v0_10 != null) {
            p5.bindString(7, v0_10);
        } else {
            p5.bindNull(7);
        }
        p5.bindLong(8, p6.getCreateTime());
        p5.bindLong(9, p6.getUpdateTime());
        p5.bindLong(10, ((long) p6.getMsgCount()));
        if (p6.getReplyId() != null) {
            p5.bindString(11, p6.getReplyId());
        } else {
            p5.bindNull(11);
        }
        if (p6.getDefReplyId() != null) {
            p5.bindString(12, p6.getDefReplyId());
            return;
        } else {
            p5.bindNull(12);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `notification_message_pending_reply_table` (`id`,`userId`,`senderName`,`isCloneApp`,`isMatchKeyword`,`fuzzyKeywords`,`exactKeywords`,`createTime`,`updateTime`,`msgCount`,`replyId`,`defReplyId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
    }
}
