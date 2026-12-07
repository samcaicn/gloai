package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;

    TiktokVideoCommentMessageReplyDao_Impl$2(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM tiktok_video_comment_message_reply_table where id=? AND userId=?";
    }
}
