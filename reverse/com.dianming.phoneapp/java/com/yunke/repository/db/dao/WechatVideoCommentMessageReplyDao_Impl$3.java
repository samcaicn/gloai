package com.yunke.repository.db.dao;
 class WechatVideoCommentMessageReplyDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl this$0;

    WechatVideoCommentMessageReplyDao_Impl$3(com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM wechat_video_comment_message_reply_table WHERE (strftime(\'%s\', \'now\') * 1000 - createTime) > ? * 60 * 1000";
    }
}
