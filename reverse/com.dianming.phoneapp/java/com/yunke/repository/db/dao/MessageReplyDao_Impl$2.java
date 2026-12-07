package com.yunke.repository.db.dao;
 class MessageReplyDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.MessageReplyDao_Impl this$0;

    MessageReplyDao_Impl$2(com.yunke.repository.db.dao.MessageReplyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM message_reply_table where id=? AND userId=?";
    }
}
