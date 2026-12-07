package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;

    TiktokVideoCommentMessageReplyDao_Impl$4(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE tiktok_video_comment_message_reply_table SET status = ? WHERE id = ?";
    }
}
