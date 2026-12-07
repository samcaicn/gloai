package com.yunke.repository.db.dao;
 class TaskTiktokAddFriendsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl this$0;

    TaskTiktokAddFriendsDao_Impl$2(com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from task_tiktok_add_friends_table where customerPhone=?";
    }
}
