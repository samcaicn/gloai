package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;

    TiktokVideoCommentMessageReplyDao_Impl$1(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel p5)
    {
        if (p5.getId() != null) {
            p4.bindString(1, p5.getId());
        } else {
            p4.bindNull(1);
        }
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        p4.bindLong(3, ((long) p5.getStatus()));
        p4.bindLong(4, p5.getCreateTime());
        p4.bindLong(5, p5.getUpdateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `tiktok_video_comment_message_reply_table` (`id`,`userId`,`status`,`createTime`,`updateTime`) VALUES (?,?,?,?,?)";
    }
}
