package com.yunke.repository.db.dao;
 class AggregateChatDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AggregateChatDao_Impl this$0;

    AggregateChatDao_Impl$4(com.yunke.repository.db.dao.AggregateChatDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE AGGREGATE_CHAT_TABLE SET isSend=?,sendStatus=? ,failuresNumber=? WHERE userId=? AND id=?";
    }
}
