package com.yunke.repository.db.dao;
 class WechatVideoCommentMessageReplyDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl this$0;

    WechatVideoCommentMessageReplyDao_Impl$4(com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE wechat_video_comment_message_reply_table SET status = ? WHERE id = ?";
    }
}
