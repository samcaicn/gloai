package com.yunke.repository.db.dao;
 class TiktokReplyCommentHistoryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl this$0;

    TiktokReplyCommentHistoryDao_Impl$1(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TiktokReplyCommentHistoryModel p5)
    {
        if (p5.getKey() != null) {
            p4.bindString(1, p5.getKey());
        } else {
            p4.bindNull(1);
        }
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getAuthorName() != null) {
            p4.bindString(3, p5.getAuthorName());
        } else {
            p4.bindNull(3);
        }
        if (p5.getVideoDesc() != null) {
            p4.bindString(4, p5.getVideoDesc());
        } else {
            p4.bindNull(4);
        }
        if (p5.getCommentNick() != null) {
            p4.bindString(5, p5.getCommentNick());
        } else {
            p4.bindNull(5);
        }
        if (p5.getCommentContent() != null) {
            p4.bindString(6, p5.getCommentContent());
        } else {
            p4.bindNull(6);
        }
        if (p5.getReplyContent() != null) {
            p4.bindString(7, p5.getReplyContent());
        } else {
            p4.bindNull(7);
        }
        p4.bindLong(8, p5.getCreateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `tiktok_reply_comment_history_table` (`key`,`userId`,`authorName`,`videoDesc`,`commentNick`,`commentContent`,`replyContent`,`createTime`) VALUES (?,?,?,?,?,?,?,?)";
    }
}
