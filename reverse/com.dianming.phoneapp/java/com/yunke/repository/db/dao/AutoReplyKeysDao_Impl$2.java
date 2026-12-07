package com.yunke.repository.db.dao;
 class AutoReplyKeysDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AutoReplyKeysDao_Impl this$0;

    AutoReplyKeysDao_Impl$2(com.yunke.repository.db.dao.AutoReplyKeysDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from auto_reply_keys_table where groupId=? and userId=?";
    }
}
