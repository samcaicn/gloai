package com.yunke.repository.db.dao;
 class AutoSendFriendsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AutoSendFriendsDao_Impl this$0;

    AutoSendFriendsDao_Impl$2(com.yunke.repository.db.dao.AutoSendFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE auto_send_friends_table set sendDate=? where userId=? and friendName=?";
    }
}
