package com.yunke.repository.db.dao;
 class PendingTasksDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.PendingTasksDao_Impl this$0;

    PendingTasksDao_Impl$5(com.yunke.repository.db.dao.PendingTasksDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update pending_tasks_table set taskStatus=?,updateTime=? where  userId=? and taskKey=?";
    }
}
