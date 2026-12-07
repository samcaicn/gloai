package com.yunke.repository.db.dao;
 class TiktokReplyCommentHistoryDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl this$0;

    TiktokReplyCommentHistoryDao_Impl$2(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM tiktok_reply_comment_history_table WHERE (strftime(\'%s\', \'now\') * 1000 - createTime) > ? * 24 * 60 * 60 * 1000";
    }
}
