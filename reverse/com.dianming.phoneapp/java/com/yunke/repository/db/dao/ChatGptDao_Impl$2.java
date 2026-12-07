package com.yunke.repository.db.dao;
 class ChatGptDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.ChatGptDao_Impl this$0;

    ChatGptDao_Impl$2(com.yunke.repository.db.dao.ChatGptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update chat_gpt_table set message=? where userId=? and `key`=?";
    }
}
