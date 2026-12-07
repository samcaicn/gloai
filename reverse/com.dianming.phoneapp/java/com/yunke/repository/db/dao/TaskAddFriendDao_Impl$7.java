package com.yunke.repository.db.dao;
 class TaskAddFriendDao_Impl$7 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskAddFriendDao_Impl this$0;

    TaskAddFriendDao_Impl$7(com.yunke.repository.db.dao.TaskAddFriendDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE task_add_friend_table SET status=? , executeTime=? WHERE addFriendId=? ";
    }
}
