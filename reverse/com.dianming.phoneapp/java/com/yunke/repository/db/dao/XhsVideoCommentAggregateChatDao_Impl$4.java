package com.yunke.repository.db.dao;
 class XhsVideoCommentAggregateChatDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl this$0;

    XhsVideoCommentAggregateChatDao_Impl$4(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE xhs_video_comment_aggregate_chat_table SET isSend=?,sendStatus=? ,failuresNumber=? WHERE userId=? AND id=?";
    }
}
