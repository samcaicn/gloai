package com.yunke.repository.db.dao;
 class WechatVideoCommentAggregateChatDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl this$0;

    WechatVideoCommentAggregateChatDao_Impl$3(com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE wechat_video_comment_aggregate_chat_table SET isSend=?,sendStatus=? WHERE userId=? AND id=?";
    }
}
