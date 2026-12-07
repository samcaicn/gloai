package com.yunke.repository.db.dao;
 class AutoReplyGroupDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AutoReplyGroupDao_Impl this$0;

    AutoReplyGroupDao_Impl$4(com.yunke.repository.db.dao.AutoReplyGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE auto_reply_group_table set messageSwitch=?,updateTime=? where id=? and userId=?";
    }
}
