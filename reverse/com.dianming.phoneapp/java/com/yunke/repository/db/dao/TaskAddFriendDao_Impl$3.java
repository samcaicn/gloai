package com.yunke.repository.db.dao;
 class TaskAddFriendDao_Impl$3 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.TaskAddFriendDao_Impl this$0;

    TaskAddFriendDao_Impl$3(com.yunke.repository.db.dao.TaskAddFriendDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.repository.db.table.TaskAddFriendModel p4)
    {
        p3.bindLong(1, ((long) p4.getAddFriendId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskAddFriendModel) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `task_add_friend_table` WHERE `addFriendId` = ?";
    }
}
