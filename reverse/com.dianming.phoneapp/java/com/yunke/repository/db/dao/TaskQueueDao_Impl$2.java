package com.yunke.repository.db.dao;
 class TaskQueueDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskQueueDao_Impl this$0;

    TaskQueueDao_Impl$2(com.yunke.repository.db.dao.TaskQueueDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from task_queue_table where userId=? and taskKey =?";
    }
}
